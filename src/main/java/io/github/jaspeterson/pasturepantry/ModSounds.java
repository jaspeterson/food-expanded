package io.github.jaspeterson.pasturepantry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

/**
 * Every sound the mod makes. This only says when each one plays. What it sounds like, how loud it is, and its pitch are
 * all up to {@code assets/pasture_pantry/sounds.json}, which Astra looks after.
 */
public final class ModSounds {
	public static final SoundEvent PUT = register("kitchen.put");
	public static final SoundEvent TAKE = register("kitchen.take");
	public static final SoundEvent PERFECT = register("kitchen.perfect");
	public static final SoundEvent TABLE_SHARED = register("table.shared");
	public static final SoundEvent TABLE_FEAST = register("table.feast");
	public static final SoundEvent DIET_WHOLESOME = register("diet.wholesome");
	public static final SoundEvent COOKBOOK_OPEN = register("cookbook.open");
	public static final SoundEvent COUNTER_CUT = register("kitchen_counter.cut");
	public static final SoundEvent COUNTER_KNEAD = register("kitchen_counter.knead");
	public static final SoundEvent STOCKPOT_ADD = register("stockpot.add");
	public static final SoundEvent STOCKPOT_SIMMER = register("stockpot.simmer");
	public static final SoundEvent STOCKPOT_BOIL = register("stockpot.boil");
	public static final SoundEvent STOCKPOT_STIR = register("stockpot.stir");
	public static final SoundEvent STOCKPOT_DONE = register("stockpot.done");
	public static final SoundEvent STOCKPOT_SERVE = register("stockpot.serve");
	public static final SoundEvent SKILLET_POUR_OIL = register("skillet.pour_oil");
	public static final SoundEvent SKILLET_BUTTER = register("skillet.butter");
	public static final SoundEvent SKILLET_SIZZLE = register("skillet.sizzle");
	public static final SoundEvent SKILLET_SPIT = register("skillet.spit");
	public static final SoundEvent SKILLET_FLIP = register("skillet.flip");
	public static final SoundEvent SKILLET_DONE = register("skillet.done");
	public static final SoundEvent GRILL_SIZZLE = register("grill.sizzle");
	public static final SoundEvent GRILL_FLARE = register("grill.flare");
	public static final SoundEvent GRILL_FLIP = register("grill.flip");
	public static final SoundEvent OVEN_ADD_WOOD = register("brick_oven.add_wood");
	public static final SoundEvent OVEN_LIGHT = register("brick_oven.light");
	public static final SoundEvent OVEN_CRACKLE = register("brick_oven.crackle");
	public static final SoundEvent OVEN_DONE = register("brick_oven.done");
	public static final SoundEvent OVEN_GO_OUT = register("brick_oven.go_out");
	public static final SoundEvent MILLSTONE_TURN = register("millstone.turn");
	public static final SoundEvent CHURN_STROKE = register("butter_churn.stroke");
	public static final SoundEvent PRESS_TURN = register("cheese_press.turn");
	public static final SoundEvent HOOK_HANG = register("hanging_hook.hang");
	public static final SoundEvent HOOK_SKIN = register("hanging_hook.skin");
	public static final SoundEvent BUTCHER_CHOP = register("butchers_block.chop");
	public static final SoundEvent DRYING_DONE = register("drying_rack.done");
	public static final SoundEvent CROCK_PACK = register("fermenting_crock.pack");
	public static final SoundEvent CROCK_CLOSE = register("fermenting_crock.close");
	public static final SoundEvent CROCK_DONE = register("fermenting_crock.done");
	public static final SoundEvent CROCK_TAKE = register("fermenting_crock.take");
	public static final SoundEvent CROP_PICK = register("crop.pick");
	public static final SoundEvent TRELLIS_PLANT = register("trellis.plant");
	public static final SoundEvent TREE_CUT = register("tree.cut");
	public static final SoundEvent TREE_GRAFT = register("tree.graft");
	public static final SoundEvent SPRINKLER_SPRAY = register("sprinkler.spray");

	public static final SoundEvent DUCK_AMBIENT = register("duck.ambient");
	public static final SoundEvent DUCK_HURT = register("duck.hurt");
	public static final SoundEvent DUCK_DEATH = register("duck.death");
	public static final SoundEvent DUCK_STEP = register("duck.step");
	public static final SoundEvent DUCK_LAY_EGG = register("duck.lay_egg");
	public static final SoundEvent DUCK_DABBLE = register("duck.dabble");
	public static final SoundEvent DUCKLING_AMBIENT = register("duckling.ambient");
	public static final SoundEvent DUCKLING_HURT = register("duckling.hurt");
	public static final SoundEvent DUCKLING_DEATH = register("duckling.death");

	public static final SoundEvent TURKEY_AMBIENT = register("turkey.ambient");
	public static final SoundEvent TURKEY_GOBBLE = register("turkey.gobble");
	public static final SoundEvent TURKEY_HURT = register("turkey.hurt");
	public static final SoundEvent TURKEY_DEATH = register("turkey.death");
	public static final SoundEvent TURKEY_STEP = register("turkey.step");
	public static final SoundEvent POULT_AMBIENT = register("poult.ambient");
	public static final SoundEvent POULT_HURT = register("poult.hurt");
	public static final SoundEvent POULT_DEATH = register("poult.death");

	public static final SoundEvent QUAIL_AMBIENT = register("quail.ambient");
	public static final SoundEvent QUAIL_FLUSH = register("quail.flush");
	public static final SoundEvent QUAIL_HURT = register("quail.hurt");
	public static final SoundEvent QUAIL_DEATH = register("quail.death");
	public static final SoundEvent QUAIL_STEP = register("quail.step");
	public static final SoundEvent QUAIL_LAY_EGG = register("quail.lay_egg");
	public static final SoundEvent QUAIL_CHICK_AMBIENT = register("quail_chick.ambient");
	public static final SoundEvent QUAIL_CHICK_HURT = register("quail_chick.hurt");
	public static final SoundEvent QUAIL_CHICK_DEATH = register("quail_chick.death");

	public static final SoundEvent DEER_AMBIENT = register("deer.ambient");
	public static final SoundEvent DEER_ALARM = register("deer.alarm");
	public static final SoundEvent DEER_GRAZE = register("deer.graze");
	public static final SoundEvent DEER_HURT = register("deer.hurt");
	public static final SoundEvent DEER_DEATH = register("deer.death");
	public static final SoundEvent DEER_STEP = register("deer.step");
	public static final SoundEvent FAWN_AMBIENT = register("fawn.ambient");
	public static final SoundEvent FAWN_HURT = register("fawn.hurt");
	public static final SoundEvent FAWN_DEATH = register("fawn.death");

	public static final SoundEvent CRAB_AMBIENT = register("crab.ambient");
	public static final SoundEvent CRAB_SNAP = register("crab.snap");
	public static final SoundEvent CRAB_HURT = register("crab.hurt");
	public static final SoundEvent CRAB_DEATH = register("crab.death");
	public static final SoundEvent CRAB_STEP = register("crab.step");

	public static final SoundEvent CRAB_TRAP_BAIT = register("crab_trap.bait");
	public static final SoundEvent CRAB_TRAP_CATCH = register("crab_trap.catch");
	public static final SoundEvent CRAB_TRAP_TAKE = register("crab_trap.take");

	public static final SoundEvent TROUGH_FILL = register("trough.fill");
	public static final SoundEvent TROUGH_EAT = register("trough.eat");
	public static final SoundEvent NEST_BOX_LAY = register("nest_box.lay");
	public static final SoundEvent NEST_BOX_TAKE = register("nest_box.take");
	public static final SoundEvent GROOMING_BRUSH_USE = register("grooming_brush.use");

	/** How much the pitch varies, so that repeated sounds don't get tiring. */
	private static final float PITCH_VARIATION = 0.05F;

	private ModSounds() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}

	/** Plays a sound for everyone near a block. Does nothing on the client, since the server tells everyone. */
	public static void play(Level level, BlockPos pos, SoundEvent sound) {
		if (!level.isClientSide()) {
			level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, pitch(level.getRandom()));
		}
	}

	/** A slightly different pitch each time. */
	public static float pitch(RandomSource random) {
		return 1 + (random.nextFloat() * 2 - 1) * PITCH_VARIATION;
	}

	private static SoundEvent register(String name) {
		Identifier id = PasturePantry.id(name);
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
	}
}
