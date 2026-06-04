
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedeepvoid.init;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.GameRules;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class TheDeepVoidModGameRules {
	public static GameRules.Key<GameRules.BooleanValue> SPAWN_HOLE_STRUCTURE;
	public static GameRules.Key<GameRules.BooleanValue> GIVE_WIKI_BOOK;

	@SubscribeEvent
	public static void registerGameRules(FMLCommonSetupEvent event) {
		SPAWN_HOLE_STRUCTURE = GameRules.register("spawnHoleStructure", GameRules.Category.MISC, GameRules.BooleanValue.create(true));
		GIVE_WIKI_BOOK = GameRules.register("giveWikiBook", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true));
	}
}
