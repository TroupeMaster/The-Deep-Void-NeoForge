
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedeepvoid.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.thedeepvoid.procedures.VanishEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.RottenHeartEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.RootBlindEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.ParasitizedEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.LacerationEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.HexedEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.DebilitatedEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.CallOfTheVoidEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.BrokenArmorEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.BloodBoilEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.AmbrosiaWithdrawalEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.AdaptedEffectExpiresProcedure;
import net.mcreator.thedeepvoid.procedures.AbyssalMarkEffectExpiresProcedure;
import net.mcreator.thedeepvoid.potion.WeaverCurseMobEffect;
import net.mcreator.thedeepvoid.potion.VoidriumMarkMobEffect;
import net.mcreator.thedeepvoid.potion.VoidBlessingMobEffect;
import net.mcreator.thedeepvoid.potion.VanishMobEffect;
import net.mcreator.thedeepvoid.potion.TributeToTheVoidMobEffect;
import net.mcreator.thedeepvoid.potion.TrembleMobEffect;
import net.mcreator.thedeepvoid.potion.TerrorMobEffect;
import net.mcreator.thedeepvoid.potion.StickyMobEffect;
import net.mcreator.thedeepvoid.potion.StareMobEffect;
import net.mcreator.thedeepvoid.potion.RottenHeartMobEffect;
import net.mcreator.thedeepvoid.potion.RotMobEffect;
import net.mcreator.thedeepvoid.potion.RootBlindMobEffect;
import net.mcreator.thedeepvoid.potion.PowerfulShotMobEffect;
import net.mcreator.thedeepvoid.potion.PlagueMobEffect;
import net.mcreator.thedeepvoid.potion.ParasitizedMobEffect;
import net.mcreator.thedeepvoid.potion.ParanoiaMobEffect;
import net.mcreator.thedeepvoid.potion.PainfulMobEffect;
import net.mcreator.thedeepvoid.potion.PainKillerMobEffect;
import net.mcreator.thedeepvoid.potion.MotherlyCallMobEffect;
import net.mcreator.thedeepvoid.potion.MadnessMobEffect;
import net.mcreator.thedeepvoid.potion.LurkerHeadNearMobEffect;
import net.mcreator.thedeepvoid.potion.LookingMobEffect;
import net.mcreator.thedeepvoid.potion.LacerationMobEffect;
import net.mcreator.thedeepvoid.potion.IchorBurnMobEffect;
import net.mcreator.thedeepvoid.potion.HexedMobEffect;
import net.mcreator.thedeepvoid.potion.HeavyMobEffect;
import net.mcreator.thedeepvoid.potion.HandsOfTheAberrationMobEffect;
import net.mcreator.thedeepvoid.potion.HallucinateMobEffect;
import net.mcreator.thedeepvoid.potion.GoldenBloodMobEffect;
import net.mcreator.thedeepvoid.potion.GluttonyMobEffect;
import net.mcreator.thedeepvoid.potion.FixationMobEffect;
import net.mcreator.thedeepvoid.potion.ExperiencedMobEffect;
import net.mcreator.thedeepvoid.potion.DoomMobEffect;
import net.mcreator.thedeepvoid.potion.DominateMobEffect;
import net.mcreator.thedeepvoid.potion.DistractedMobEffect;
import net.mcreator.thedeepvoid.potion.DecompositionMobEffect;
import net.mcreator.thedeepvoid.potion.DebilitatedMobEffect;
import net.mcreator.thedeepvoid.potion.DeadInsideMobEffect;
import net.mcreator.thedeepvoid.potion.CreatureRepellentMobEffect;
import net.mcreator.thedeepvoid.potion.CrateMagnetMobEffect;
import net.mcreator.thedeepvoid.potion.ComboMobEffect;
import net.mcreator.thedeepvoid.potion.ChainedMobEffect;
import net.mcreator.thedeepvoid.potion.CallOfTheVoidMobEffect;
import net.mcreator.thedeepvoid.potion.BullseyeMobEffect;
import net.mcreator.thedeepvoid.potion.BrokenArmorMobEffect;
import net.mcreator.thedeepvoid.potion.BrainFogMobEffect;
import net.mcreator.thedeepvoid.potion.BlossomMobEffect;
import net.mcreator.thedeepvoid.potion.BloodBoilMobEffect;
import net.mcreator.thedeepvoid.potion.AmbrosiaWithdrawalMobEffect;
import net.mcreator.thedeepvoid.potion.AdaptiveMobEffect;
import net.mcreator.thedeepvoid.potion.AdaptedMobEffect;
import net.mcreator.thedeepvoid.potion.AbyssalMarkMobEffect;
import net.mcreator.thedeepvoid.TheDeepVoidMod;

@EventBusSubscriber
public class TheDeepVoidModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, TheDeepVoidMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> DECOMPOSITION = REGISTRY.register("decomposition", () -> new DecompositionMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DEAD_INSIDE = REGISTRY.register("dead_inside", () -> new DeadInsideMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CALL_OF_THE_VOID = REGISTRY.register("call_of_the_void", () -> new CallOfTheVoidMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ROTTEN_HEART = REGISTRY.register("rotten_heart", () -> new RottenHeartMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> HALLUCINATE = REGISTRY.register("hallucinate", () -> new HallucinateMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> COMBO = REGISTRY.register("combo", () -> new ComboMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MADNESS = REGISTRY.register("madness", () -> new MadnessMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> FIXATION = REGISTRY.register("fixation", () -> new FixationMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> VOID_BLESSING = REGISTRY.register("void_blessing", () -> new VoidBlessingMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ROT = REGISTRY.register("rot", () -> new RotMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PAIN_KILLER = REGISTRY.register("pain_killer", () -> new PainKillerMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> STARE = REGISTRY.register("stare", () -> new StareMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> TREMBLE = REGISTRY.register("tremble", () -> new TrembleMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PARANOIA = REGISTRY.register("paranoia", () -> new ParanoiaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GOLDEN_BLOOD = REGISTRY.register("golden_blood", () -> new GoldenBloodMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> LOOKING = REGISTRY.register("looking", () -> new LookingMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PAINFUL = REGISTRY.register("painful", () -> new PainfulMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ROOT_BLIND = REGISTRY.register("root_blind", () -> new RootBlindMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> LURKER_HEAD_NEAR = REGISTRY.register("lurker_head_near", () -> new LurkerHeadNearMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> VOIDRIUM_MARK = REGISTRY.register("voidrium_mark", () -> new VoidriumMarkMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MOTHERLY_CALL = REGISTRY.register("motherly_call", () -> new MotherlyCallMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DISTRACTED = REGISTRY.register("distracted", () -> new DistractedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> WEAVER_CURSE = REGISTRY.register("weaver_curse", () -> new WeaverCurseMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> HEXED = REGISTRY.register("hexed", () -> new HexedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DOOM = REGISTRY.register("doom", () -> new DoomMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> LACERATION = REGISTRY.register("laceration", () -> new LacerationMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BLOOD_BOIL = REGISTRY.register("blood_boil", () -> new BloodBoilMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> VANISH = REGISTRY.register("vanish", () -> new VanishMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BLOSSOM = REGISTRY.register("blossom", () -> new BlossomMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DEBILITATED = REGISTRY.register("debilitated", () -> new DebilitatedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BROKEN_ARMOR = REGISTRY.register("broken_armor", () -> new BrokenArmorMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> HEAVY = REGISTRY.register("heavy", () -> new HeavyMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> AMBROSIA_WITHDRAWAL = REGISTRY.register("ambrosia_withdrawal", () -> new AmbrosiaWithdrawalMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PLAGUE = REGISTRY.register("plague", () -> new PlagueMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ICHOR_BURN = REGISTRY.register("ichor_burn", () -> new IchorBurnMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> POWERFUL_SHOT = REGISTRY.register("powerful_shot", () -> new PowerfulShotMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CRATE_MAGNET = REGISTRY.register("crate_magnet", () -> new CrateMagnetMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PARASITIZED = REGISTRY.register("parasitized", () -> new ParasitizedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CREATURE_REPELLENT = REGISTRY.register("creature_repellent", () -> new CreatureRepellentMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ABYSSAL_MARK = REGISTRY.register("abyssal_mark", () -> new AbyssalMarkMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> EXPERIENCED = REGISTRY.register("experienced", () -> new ExperiencedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CHAINED = REGISTRY.register("chained", () -> new ChainedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BULLSEYE = REGISTRY.register("bullseye", () -> new BullseyeMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BRAIN_FOG = REGISTRY.register("brain_fog", () -> new BrainFogMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> TRIBUTE_TO_THE_VOID = REGISTRY.register("tribute_to_the_void", () -> new TributeToTheVoidMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> STICKY = REGISTRY.register("sticky", () -> new StickyMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GLUTTONY = REGISTRY.register("gluttony", () -> new GluttonyMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DOMINATE = REGISTRY.register("dominate", () -> new DominateMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ADAPTIVE = REGISTRY.register("adaptive", () -> new AdaptiveMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> TERROR = REGISTRY.register("terror", () -> new TerrorMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> HANDS_OF_THE_ABERRATION = REGISTRY.register("hands_of_the_aberration", () -> new HandsOfTheAberrationMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ADAPTED = REGISTRY.register("adapted", () -> new AdaptedMobEffect());

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.getEffect().is(CALL_OF_THE_VOID)) {
			CallOfTheVoidEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(ROTTEN_HEART)) {
			RottenHeartEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(ROOT_BLIND)) {
			RootBlindEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(HEXED)) {
			HexedEffectExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.getEffect().is(LACERATION)) {
			LacerationEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(BLOOD_BOIL)) {
			BloodBoilEffectExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.getEffect().is(VANISH)) {
			VanishEffectExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.getEffect().is(DEBILITATED)) {
			DebilitatedEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(BROKEN_ARMOR)) {
			BrokenArmorEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(AMBROSIA_WITHDRAWAL)) {
			AmbrosiaWithdrawalEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(PARASITIZED)) {
			ParasitizedEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(ABYSSAL_MARK)) {
			AbyssalMarkEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(ADAPTED)) {
			AdaptedEffectExpiresProcedure.execute(entity);
		}
	}
}
