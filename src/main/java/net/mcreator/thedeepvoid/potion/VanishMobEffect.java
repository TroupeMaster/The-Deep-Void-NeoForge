
package net.mcreator.thedeepvoid.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.thedeepvoid.procedures.VanishEffectStartedappliedProcedure;

public class VanishMobEffect extends MobEffect {
	public VanishMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -15132391);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		VanishEffectStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}
}
