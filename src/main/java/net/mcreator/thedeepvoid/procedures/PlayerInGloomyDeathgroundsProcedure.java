package net.mcreator.thedeepvoid.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.thedeepvoid.network.TheDeepVoidModVariables;
import net.mcreator.thedeepvoid.TheDeepVoidMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class PlayerInGloomyDeathgroundsProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("the_deep_void:gathering_grounds"))) {
			if (entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).gatheringAmbience >= 400) {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.gatheringAmbience = 0;
					_vars.syncPlayerVariables(entity);
				}
				if (Math.random() < 0.4) {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "playsound the_deep_void:soul_passing_by ambient @s ~ ~ ~ 10 1 0.5");
						}
					}
				}
			} else {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.gatheringAmbience = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).gatheringAmbience + 1;
					_vars.syncPlayerVariables(entity);
				}
			}
		} else if (world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("the_deep_void:misted_remnants"))) {
			if (entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).mistedRemnantAmbience >= 2000) {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.mistedRemnantAmbience = 0;
					_vars.syncPlayerVariables(entity);
				}
				if (Math.random() < 0.1) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x + 10, y, z), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
						} else {
							_level.playLocalSound((x + 10), y, z, BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
						}
					}
					TheDeepVoidMod.queueServerWork(20, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x + 8, y, z), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound((x + 8), y, z, BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
					TheDeepVoidMod.queueServerWork(40, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x + 6, y, z), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound((x + 6), y, z, BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
					TheDeepVoidMod.queueServerWork(60, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x + 4, y, z), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound((x + 4), y, z, BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
				} else if (Math.random() < 0.1) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z + 14), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
						} else {
							_level.playLocalSound(x, y, (z + 14), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
						}
					}
					TheDeepVoidMod.queueServerWork(8, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z + 12), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound(x, y, (z + 12), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
					TheDeepVoidMod.queueServerWork(18, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z + 10), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound(x, y, (z + 10), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
					TheDeepVoidMod.queueServerWork(28, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z + 8), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound(x, y, (z + 8), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
					TheDeepVoidMod.queueServerWork(38, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z + 6), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound(x, y, (z + 6), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
					TheDeepVoidMod.queueServerWork(48, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z + 4), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1);
							} else {
								_level.playLocalSound(x, y, (z + 4), BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation("block.bone_block.step")), SoundSource.BLOCKS, 1, 1, false);
							}
						}
					});
				}
			} else {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.mistedRemnantAmbience = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).mistedRemnantAmbience + 1;
					_vars.syncPlayerVariables(entity);
				}
			}
		} else if (world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("the_deep_void:drifting_monoliths"))) {
			if (entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).monolithAmbience >= 700) {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.monolithAmbience = 0;
					_vars.syncPlayerVariables(entity);
				}
				if (Math.random() < 0.5) {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "playsound the_deep_void:stone_dragging ambient @s ~ ~ ~ 2 1 0.5");
						}
					}
				} else if (Math.random() < 0.5) {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "playsound the_deep_void:stone_impact ambient @s ~ ~ ~ 2 1 0.5");
						}
					}
				}
			} else {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.monolithAmbience = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).monolithAmbience + 1;
					_vars.syncPlayerVariables(entity);
				}
			}
		} else if (world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("the_deep_void:crawler_nest"))) {
			if (entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).nestAmbience >= 300) {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.nestAmbience = 0;
					_vars.syncPlayerVariables(entity);
				}
				if (Math.random() < 0.5) {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "playsound the_deep_void:crawler_nest_additions ambient @s ~ ~ ~ 2 1 0.5");
						}
					}
				} else if (Math.random() < 0.5) {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "playsound entity.silverfish.ambient ambient @s ~ ~ ~ 2 1 0.5");
						}
					}
				}
			} else {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.nestAmbience = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).nestAmbience + 1;
					_vars.syncPlayerVariables(entity);
				}
			}
		} else if (world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("the_deep_void:gaol_of_heretics")) || world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("the_deep_void:the_gaol"))) {
			if (entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).gaol_ambience >= 500) {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.gaol_ambience = 0;
					_vars.syncPlayerVariables(entity);
				}
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "playsound the_deep_void:swinging_cage ambient @s ~ ~ ~ 4 1 0.5");
					}
				}
			} else {
				{
					TheDeepVoidModVariables.PlayerVariables _vars = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES);
					_vars.gaol_ambience = entity.getData(TheDeepVoidModVariables.PLAYER_VARIABLES).gaol_ambience + 1;
					_vars.syncPlayerVariables(entity);
				}
			}
		}
	}
}
