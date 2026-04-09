package de.xyndra.mixin;

import eu.pb4.trinkets.api.SlotType;
import eu.pb4.trinkets.api.TrinketDropRule;
import eu.pb4.trinkets.impl.SlotTypeImpl;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Optional;

@Mixin(targets = "eu.pb4.trinkets.impl.data.SlotLoader$SlotData")
public class SlotDataMixin {
    @Final @Shadow private static Identifier DEFAULT_VALIDATOR_PREDICATES;
    @Shadow private int order;
    @Shadow private int amount;
    @Shadow private String icon;
    @Shadow private SlotTypeImpl.Condition quickMovePredicates;
    @Shadow private SlotTypeImpl.Condition validatorPredicates;
    @Shadow private SlotTypeImpl.Condition tooltipPredicates;
    @Shadow private String dropRule;

    /**
     * @author Xyndra
     * @reason Bug in original implementation
     */
    @Overwrite
    SlotType create(String group, String name) {
        Identifier finalIcon = icon == null || icon.isEmpty() ? null : Identifier.parse(icon);
        SlotTypeImpl.Condition finalValidatorPredicates = validatorPredicates;
        SlotTypeImpl.Condition finalQuickMovePredicates = quickMovePredicates;
        SlotTypeImpl.Condition finalTooltipPredicates = tooltipPredicates;

        if (finalValidatorPredicates == null) {
            finalValidatorPredicates = new SlotTypeImpl.DirectCondition(DEFAULT_VALIDATOR_PREDICATES);
        }
        if (finalQuickMovePredicates  == null) {
            finalQuickMovePredicates = new SlotTypeImpl.ConstantCondition(true);
        }
        if (finalTooltipPredicates  == null) {
            finalTooltipPredicates = new SlotTypeImpl.ConstantCondition(true);
        }

        if (amount == -1) {
            amount = 1;
        }
        return new SlotTypeImpl(group, name, order, amount, Optional.ofNullable(finalIcon), finalQuickMovePredicates, finalValidatorPredicates,
            finalTooltipPredicates, TrinketDropRule.valueOf(dropRule));
    }
}
