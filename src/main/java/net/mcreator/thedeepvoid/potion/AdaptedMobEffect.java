
package net.mcreator.thedeepvoid.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.thedeepvoid.procedures.AdaptedEffectStartedappliedProcedure;

public class AdaptedMobEffect extends MobEffect {
	public AdaptedMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16748642);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		AdaptedEffectStartedappliedProcedure.execute(entity);
	}
}
