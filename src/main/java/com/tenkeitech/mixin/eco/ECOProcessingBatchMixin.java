/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.mixin.eco;

import java.util.function.Consumer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.Coerce;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.tenkeitech.integration.quantum.QuantumBatchDispatch;
import com.tenkeitech.integration.quantum.QuantumBatchProvider;

import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.energy.IEnergyGrid;

@Pseudo
@Mixin(targets = "cn.dancingsnow.neoecoae.crafting.execution.ECOProcessingPatternDispatcher", remap = false)
public abstract class ECOProcessingBatchMixin {

    @Coerce
    @WrapMethod(method = "tryScaledDispatch")
    private Object tenkeitech$directBuffer(@Coerce Object request, @Coerce Object provider, @Coerce Object planning,
        long limit, @Coerce Object state, @Coerce Object budget, double onePower, IEnergyGrid energy, Consumer<?> mark,
        @Coerce Object normalPush, Operation<Object> original) {
        ICraftingMedium medium = provider instanceof QuantumBatchProvider nativeProvider ? nativeProvider.nativeMedium()
            : null;
        ICraftingMedium previous = QuantumBatchDispatch.enter(medium);
        try {
            return original.call(request, provider, planning, limit, state, budget, onePower, energy, mark, normalPush);
        } finally {
            QuantumBatchDispatch.enter(previous);
        }
    }
}
