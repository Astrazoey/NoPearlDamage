package com.astrazoey.nopearldamage.mixins;

import com.astrazoey.nopearldamage.Config;
import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EnderPearlEntity.class)
public class EnderPearlEntityMixin extends ThrownItemEntity {

	public EnderPearlEntityMixin(EntityType<? extends ThrownItemEntity> entityType, World world) {
		super(entityType, world);
	}

	@Redirect(method = "onCollision", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayerEntity;damage(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;F)Z"))
	private boolean removePearlDamage(ServerPlayerEntity instance, ServerWorld world, DamageSource source, float amount) {
		if(this instanceof ThrownItemEntity) {
			ItemStack pearltype = this.getStack();
			if(pearltype.getItem() == NoPearlDamageItems.CRACKED_PEARL) {
                instance.damage((ServerWorld) instance.getEntityWorld(), this.getDamageSources().fall(), Config.crackedPearlDamage);
				return true;
			} else {
				return true;
			}

		}

		return true;
	}

	@ModifyConstant(method = "onCollision", constant = @Constant(floatValue = 0.05F, ordinal = 0))
	private float modifyEndermiteChance(float endermiteChance) {
		if (this instanceof ThrownItemEntity) {
			ItemStack pearltype = this.getStack();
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
