package de.xyndra.mixin;

import eu.pb4.trinkets.api.TrinketSlotAccess;
import io.github.apace100.cosmetic_armor.CosmeticArmor;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CosmeticArmor.class)
public class CosmeticArmorMixin {
	@Final
    @Shadow
	public static TagKey<Item> BLACKLIST;

	@Inject(at = @At("HEAD"), method = "lambda$onInitialize$0", cancellable = true)
	private static void onInitialize(EquipmentSlot slot, ItemStack stack,
									 TrinketSlotAccess slotReference, LivingEntity entity,
									 CallbackInfoReturnable<Boolean> cir) {
		if (slot == EquipmentSlot.HEAD && !stack.is(BLACKLIST)) {
			cir.setReturnValue(TriState.TRUE.get());
		}
	}

	@Inject(at = @At("HEAD"), method = "lambda$getCosmeticArmor$0", cancellable = true)
	private static void getCosmeticArmor(LivingEntity entity, EquipmentSlot slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if (slot == EquipmentSlot.HEAD) {
			cir.setReturnValue(true);
		}
	}
}