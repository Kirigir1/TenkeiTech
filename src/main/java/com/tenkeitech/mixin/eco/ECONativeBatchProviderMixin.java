/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.mixin.eco;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

import com.tenkeitech.integration.quantum.QuantumBatchProvider;

import appeng.api.networking.crafting.ICraftingMedium;

@Pseudo
@Mixin(targets = "cn.dancingsnow.neoecoae.platform.ae2.crafting.NativeCraftingProvider", remap = false)
public abstract class ECONativeBatchProviderMixin implements QuantumBatchProvider {

    @Shadow
    public abstract ICraftingMedium nativeMedium();
}
