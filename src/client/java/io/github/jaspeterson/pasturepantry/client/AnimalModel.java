package io.github.jaspeterson.pasturepantry.client;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;

import org.joml.Vector3f;

/**
 * An animal's shape and movements, read from the files that Blockbench's Bedrock Entity format exports. This way the
 * whole look of an animal is an asset, like any other model. Only what docs/art/STYLE.md allows is supported.
 */
public record AnimalModel(ModelPart root, Map<String, AnimationDefinition> animations) {
	/** Where the ground is in the game's upside-down model space. */
	private static final float GROUND = 24;

	/** Reads {@code animals/<name>.geo.json} and {@code animals/<name>.animation.json}. */
	public static AnimalModel load(ResourceManager resources, Identifier name) {
		return new AnimalModel(read(resources, name, ".geo.json", AnimalModel::shape), read(resources, name, ".animation.json", AnimalModel::animations));
	}

	public KeyframeAnimation animation(String name) {
		AnimationDefinition animation = animations.get(name);
		if (animation == null) {
			throw new IllegalArgumentException("There is no animation called " + name + ", only " + animations.keySet());
		}
		return animation.bake(root);
	}

	private static <T> T read(ResourceManager resources, Identifier name, String ending, Function<JsonObject, T> parser) {
		Identifier file = name.withPath(path -> "animals/" + path + ending);
		try (Reader reader = resources.openAsReader(file)) {
			return parser.apply(JsonParser.parseReader(reader).getAsJsonObject());
		} catch (IOException | RuntimeException e) {
			throw new IllegalStateException("Can't read the animal model " + file, e);
		}
	}

	private static ModelPart shape(JsonObject json) {
		JsonObject geometry = GsonHelper.getAsJsonArray(json, "minecraft:geometry").get(0).getAsJsonObject();
		JsonObject description = GsonHelper.getAsJsonObject(geometry, "description");
		Map<String, JsonObject> bones = new LinkedHashMap<>();
		for (JsonElement bone : GsonHelper.getAsJsonArray(geometry, "bones")) {
			bones.put(GsonHelper.getAsString(bone.getAsJsonObject(), "name"), bone.getAsJsonObject());
		}
		MeshDefinition mesh = new MeshDefinition();
		Map<String, PartDefinition> parts = new HashMap<>();
		bones.keySet().forEach(name -> addBone(name, bones, parts, mesh.getRoot()));
		return LayerDefinition.create(mesh, GsonHelper.getAsInt(description, "texture_width"), GsonHelper.getAsInt(description, "texture_height")).bakeRoot();
	}

	private static PartDefinition addBone(String name, Map<String, JsonObject> bones, Map<String, PartDefinition> parts, PartDefinition root) {
		if (parts.containsKey(name)) {
			return parts.get(name);
		}
		JsonObject bone = bones.get(name);
		if (bone == null) {
			throw new JsonParseException("There is no bone called " + name);
		}
		String parentName = GsonHelper.getAsString(bone, "parent", null);
		PartDefinition parent = parentName == null ? root : addBone(parentName, bones, parts, root);
		Vector3f parentPivot = parentName == null ? new Vector3f(0, GROUND, 0) : vector(bones.get(parentName), "pivot");
		Vector3f pivot = vector(bone, "pivot");

		CubeListBuilder straight = CubeListBuilder.create();
		List<JsonObject> turned = new ArrayList<>();
		for (JsonElement element : GsonHelper.getAsJsonArray(bone, "cubes", new JsonArray())) {
			JsonObject cube = element.getAsJsonObject();
			if (cube.has("rotation")) {
				turned.add(cube);
			} else {
				addCube(straight, bone, cube, pivot);
			}
		}
		PartDefinition part = parent.addOrReplaceChild(partName(name), straight, pose(pivot, parentPivot, vector(bone, "rotation")));
		parts.put(name, part);
		for (int i = 0; i < turned.size(); i++) {
			// Only whole parts can be turned, so a turned cube becomes a part of its own.
			JsonObject cube = turned.get(i);
			Vector3f cubePivot = vector(cube, "pivot");
			CubeListBuilder alone = CubeListBuilder.create();
			addCube(alone, bone, cube, cubePivot);
			part.addOrReplaceChild(name + "/cube" + i, alone, pose(cubePivot, pivot, vector(cube, "rotation")));
		}
		return part;
	}

	/** The game calls the whole model "root", so a bone with that name needs another one, or animations would move the wrong part. */
	private static String partName(String bone) {
		return bone.equals("root") ? "root_bone" : bone;
	}

	private static PartPose pose(Vector3f pivot, Vector3f parentPivot, Vector3f degrees) {
		return PartPose.offsetAndRotation(pivot.x - parentPivot.x, parentPivot.y - pivot.y, pivot.z - parentPivot.z,
				degrees.x * Mth.DEG_TO_RAD, degrees.y * Mth.DEG_TO_RAD, degrees.z * Mth.DEG_TO_RAD);
	}

	private static void addCube(CubeListBuilder cubes, JsonObject bone, JsonObject cube, Vector3f pivot) {
		if (!GsonHelper.isArrayNode(cube, "uv")) {
			throw new JsonParseException("Only box UV is supported");
		}
		JsonArray uv = cube.getAsJsonArray("uv");
		Vector3f origin = vector(cube, "origin");
		Vector3f size = vector(cube, "size");
		cubes.texOffs(uv.get(0).getAsInt(), uv.get(1).getAsInt())
				.mirror(GsonHelper.getAsBoolean(cube, "mirror", GsonHelper.getAsBoolean(bone, "mirror", false)))
				.addBox(origin.x - pivot.x, pivot.y - origin.y - size.y, origin.z - pivot.z, size.x, size.y, size.z,
						new CubeDeformation(GsonHelper.getAsFloat(cube, "inflate", 0)));
	}

	private static Map<String, AnimationDefinition> animations(JsonObject json) {
		Map<String, AnimationDefinition> animations = new HashMap<>();
		GsonHelper.getAsJsonObject(json, "animations").entrySet().forEach(entry ->
				animations.put(entry.getKey(), animation(entry.getValue().getAsJsonObject())));
		return animations;
	}

	private static AnimationDefinition animation(JsonObject json) {
		AnimationDefinition.Builder animation = AnimationDefinition.Builder.withLength(GsonHelper.getAsFloat(json, "animation_length"));
		// "hold_on_last_frame" is what the game does anyway when an animation doesn't loop.
		if (json.has("loop") && json.get("loop").getAsString().equals("true")) {
			animation.looping();
		}
		GsonHelper.getAsJsonObject(json, "bones", new JsonObject()).entrySet().forEach(entry -> {
			JsonObject channels = entry.getValue().getAsJsonObject();
			addChannel(animation, entry.getKey(), channels, "rotation", AnimationChannel.Targets.ROTATION, KeyframeAnimations::degreeVec);
			addChannel(animation, entry.getKey(), channels, "position", AnimationChannel.Targets.POSITION, KeyframeAnimations::posVec);
			addChannel(animation, entry.getKey(), channels, "scale", AnimationChannel.Targets.SCALE, KeyframeAnimations::scaleVec);
		});
		return animation.build();
	}

	private interface Convert {
		Vector3f apply(float x, float y, float z);
	}

	private record Frame(float time, Vector3f before, Vector3f after, boolean smooth) {
	}

	private static void addChannel(AnimationDefinition.Builder animation, String bone, JsonObject channels, String name,
			AnimationChannel.Target target, Convert convert) {
		if (!channels.has(name)) {
			return;
		}
		JsonElement values = channels.get(name);
		List<Frame> frames = new ArrayList<>();
		if (values.isJsonObject() && !values.getAsJsonObject().has("vector")) {
			values.getAsJsonObject().entrySet().forEach(entry -> frames.add(frame(Float.parseFloat(entry.getKey()), entry.getValue(), convert)));
			frames.sort(Comparator.comparingDouble(Frame::time));
		} else {
			frames.add(frame(0, values, convert));
		}
		Keyframe[] keyframes = new Keyframe[frames.size()];
		for (int i = 0; i < keyframes.length; i++) {
			Frame frame = frames.get(i);
			// The game keeps the curve on the frame that it leads to.
			boolean smooth = frame.smooth || i > 0 && frames.get(i - 1).smooth;
			keyframes[i] = new Keyframe(frame.time, frame.before, frame.after,
					smooth ? AnimationChannel.Interpolations.CATMULLROM : AnimationChannel.Interpolations.LINEAR);
		}
		animation.addAnimation(partName(bone), new AnimationChannel(target, keyframes));
	}

	private static Frame frame(float time, JsonElement value, Convert convert) {
		JsonObject details = value.isJsonObject() ? value.getAsJsonObject() : new JsonObject();
		JsonElement after = details.has("post") ? details.get("post") : value;
		JsonElement before = details.has("pre") ? details.get("pre") : after;
		return new Frame(time, animated(before, convert), animated(after, convert),
				GsonHelper.getAsString(details, "lerp_mode", "linear").equals("catmullrom"));
	}

	private static Vector3f animated(JsonElement value, Convert convert) {
		JsonElement numbers = value.isJsonObject() ? value.getAsJsonObject().get("vector") : value;
		// A single number stands for all three.
		Vector3f vector = numbers.isJsonArray() ? vector(numbers.getAsJsonArray()) : new Vector3f(numbers.getAsFloat());
		return convert.apply(vector.x, vector.y, vector.z);
	}

	private static Vector3f vector(JsonObject json, String name) {
		return json.has(name) ? vector(json.getAsJsonArray(name)) : new Vector3f();
	}

	private static Vector3f vector(JsonArray numbers) {
		return new Vector3f(numbers.get(0).getAsFloat(), numbers.get(1).getAsFloat(), numbers.get(2).getAsFloat());
	}
}
