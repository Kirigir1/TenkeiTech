/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.mixin.eco;

import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.Coerce;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.tenkeitech.integration.quantum.QuantumBatchDispatch;

import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.me.cache.CraftingGridCache;

@Pseudo
@Mixin(targets = "cn.dancingsnow.neoecoae.crafting.execution.ECOVanillaCraftingExecutor", remap = false)
public abstract class ECOVanillaBatchMixin {

    @WrapMethod(method = "tryBatchPush")
    private long tenkeitech$directBuffer(@Coerce Object job, @Coerce Object pattern, ICraftingMedium medium,
        @Coerce Object ramp, long tick, long crafts, IEnergyGrid energy, CraftingGridCache cache, World world,
        Operation<Long> original) {
        ICraftingMedium previous = QuantumBatchDispatch.enter(medium);
        try {
            return original.call(job, pattern, medium, ramp, tick, crafts, energy, cache, world);
        } finally {
            QuantumBatchDispatch.enter(previous);
        }
    }
}
