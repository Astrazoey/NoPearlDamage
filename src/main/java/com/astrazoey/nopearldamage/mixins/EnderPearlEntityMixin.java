package com.astrazoey.nopearldamage.mixins;

import com.astrazoey.nopearldamage.Config;
import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ThrownEnderpearl.class)
public class EnderPearlEntityMixin extends ThrowableItemProjectile {

	public EnderPearlEntityMixin(EntityType<? extends ThrowableItemProjectile> entityType, Level world) {
		super(entityType, world);
	}

	@Redirect(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
	private boolean removePearlDamage(ServerPlayer instance, ServerLevel world, DamageSource source, float amount) {
		if(this instanceof ThrowableItemProjectile) {
			ItemStack pearltype = this.getItem();
			if(pearltype.getItem() == NoPearlDamageItems.CRACKED_PEARL) {
                instance.hurtServer((ServerLevel) instance.level(), this.damageSources().fall(), Config.crackedPearlDamage);
				return true;
			} else {
				return true;
			}

		}

		return true;
	}

	@ModifyConstant(method = "onHit", constant = @Constant(floatValue = 0.05F, ordinal = 0))
	private float modifyEndermiteChance(float endermiteChance) {
		if (this instanceof ThrowableItemProjectile) {
			ItemStack pearltype = this.getItem();
			if (pearltype.getItem() == NoPearlDamageItems.CRACKED_PEARL) {
				return Config.crackedPearlEndermiteChance;
			} else {
				return Config.enderPearlEndermiteChance;
			}
		} else {
			return 0.05F;
		}
	}

	@Override
	public Item getDefaultItem()  {
		return Items.ENDER_PEARL;
	}
}
