/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.mixin.eco;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.tenkeitech.integration.quantum.QuantumBatchDispatch;

@Pseudo
@Mixin(targets = "cn.dancingsnow.neoecoae.platform.ae2.crafting.ECONativeBatchDispatch$Ramp", remap = false)
public abstract class ECONativeBatchRampMixin {

    @Shadow
    private boolean limited;

    @Shadow
    private long nextGrowTick;

    @Inject(method = "begin(JZ)J", at = @At("HEAD"))
    private void tenkeitech$retryWholeBuffer(long tick, boolean declared, CallbackInfoReturnable<Long> callback) {
        if (!QuantumBatchDispatch.isDirectBuffer()) return;
        // Missing catalysts or a mode conflict do not teach the capacity of this atomic long buffer.
        limited = false;
        nextGrowTick = Long.MIN_VALUE;
    }

    @ModifyVariable(method = "begin(JZ)J", at = @At("HEAD"), argsOnly = true, require = 1)
    private boolean tenkeitech$preferDirectBuffer(boolean declared) {
        return declared || QuantumBatchDispatch.isDirectBuffer();
    }

    @ModifyConstant(method = "begin(JZ)J", constant = @Constant(longValue = 16_384L), require = 2, allow = 2)
    private long tenkeitech$directInitialLimit(long original) {
        return QuantumBatchDispatch.copyLimit(original);
    }

    @ModifyConstant(method = "offer", constant = @Constant(longValue = 16_384L), require = 1, allow = 1)
    private long tenkeitech$directOfferLimit(long original) {
        return QuantumBatchDispatch.copyLimit(original);
    }

    @ModifyConstant(method = "record", constant = @Constant(longValue = 16_384L), require = 2, allow = 2)
    private long tenkeitech$directGrowthLimit(long original) {
        return QuantumBatchDispatch.copyLimit(original);
    }
}
