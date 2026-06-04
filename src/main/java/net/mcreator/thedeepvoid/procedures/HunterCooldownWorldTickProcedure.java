package net.mcreator.thedeepvoid.procedures;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.thedeepvoid.network.TheDeepVoidModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class HunterCooldownWorldTickProcedure {
	@SubscribeEvent
	public static void onWorldTick(LevelTickEvent.Post event) {
		execute(event, event.getLevel());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (TheDeepVoidModVariables.MapVariables.get(world).hunterSpawnCooldown > 0) {
			TheDeepVoidModVariables.MapVariables.get(world).hunterSpawnCooldown = TheDeepVoidModVariables.MapVariables.get(world).hunterSpawnCooldown - 1;
			TheDeepVoidModVariables.MapVariables.get(world).syncData(world);
		}
	}
}
