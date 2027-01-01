package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.function.Supplier;

import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Turns one thing into another by working it with empty hands, such as churning milk into butter. Holding the button
 * keeps going.
 */
public class MachineBlock extends CookwareBlock {
	/** Whether something finished is waiting inside, for the model. */
	public static final BooleanProperty FULL = BooleanProperty.create("full");

	private final PrepRecipe.Tool tool;
	private final SoundEvent sound;
	private final Supplier<BlockEntityType<? extends MachineBlockEntity>> type;

	/** @param sound played for each stroke */
	public MachineBlock(Properties properties, PrepRecipe.Tool tool, VoxelShape shape, SoundEvent sound,
			Supplier<BlockEntityType<? extends MachineBlockEntity>> type) {
		super(properties, tool.getSerializedName(), shape);
		this.tool = tool;
		this.sound = sound;
		this.type = type;
		this.registerDefaultState(this.defaultBlockState().setValue(FULL, false));
	}

	public PrepRecipe.Tool tool() {
		return this.tool;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return this.type.get().create(pos, state);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof MachineBlockEntity machine)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		if (PrepRecipe.find(level, stack, this.tool).isEmpty()) {
			return InteractionResult.PASS;
		}
		int room = machine.roomFor(stack);
		if (room == 0) {
			tell(level, player, "no_room");
			return InteractionResult.CONSUME;
		}
		if (!level.isClientSide()) {
			machine.add(stack, room);
			stack.consume(room, player);
			ModSounds.play(level, pos, ModSounds.PUT);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof MachineBlockEntity machine)) {
			return InteractionResult.PASS;
		}
		if (!(level instanceof ServerLevel server)) {
			return InteractionResult.SUCCESS;
		}

		boolean canWork = machine.canWork();
		if (canWork && !player.isSecondaryUseActive()) {
			this.showWork(server, pos, machine.input());
			machine.work();
			Discoveries.made(player, machine.output());
		} else if (!machine.output().isEmpty() || !machine.isEmpty() && player.isSecondaryUseActive()) {
			Discoveries.made(player, machine.output());
			ServingBlock.giveTo(player, machine.takeOut());
			ModSounds.play(level, pos, ModSounds.TAKE);
		} else {
			tell(level, player, machine.isEmpty() ? "empty" : "needs_more");
		}
		return InteractionResult.SUCCESS;
	}

	/** Shows and sounds like one stroke. */
	void showWork(ServerLevel level, BlockPos pos, ItemStack food) {
		level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromStack(food)),
				pos.getX() + 0.5, pos.getY() + 0.9, pos.getZ() + 0.5, 3, 0.2, 0.05, 0.2, 0.03);
		ModSounds.play(level, pos, this.sound);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FULL);
	}

	/** How much finished food is waiting. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		if (!(level.getBlockEntity(pos) instanceof MachineBlockEntity machine) || machine.output().isEmpty()) {
			return 0;
		}
		return 1 + machine.output().getCount() * 14 / machine.output().getMaxStackSize();
	}
}
