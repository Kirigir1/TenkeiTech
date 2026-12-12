/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.integration.quantum;

import com.tenkeitech.machine.MTEHatchAutoTemplateInputME;
import com.tenkeitech.machine.MTESuperCraftingInputME;

import appeng.api.networking.crafting.ICraftingMedium;

/** A dispatch-local capability, restored in finally even when another provider is called recursively. */
public final class QuantumBatchDispatch {

    private static final ThreadLocal<ICraftingMedium> MEDIUM = new ThreadLocal<>();

    private QuantumBatchDispatch() {}

    public static ICraftingMedium enter(ICraftingMedium medium) {
        ICraftingMedium previous = MEDIUM.get();
        if (medium == null) MEDIUM.remove();
        else MEDIUM.set(medium);
        return previous;
    }

    public static boolean isDirectBuffer() {
        ICraftingMedium medium = MEDIUM.get();
        return medium instanceof MTESuperCraftingInputME || medium instanceof MTEHatchAutoTemplateInputME;
    }

    public static long copyLimit(long original) {
        // Keep ECO's per-resource int bounds; only replace its generic 16K transport ceiling.
        return isDirectBuffer() ? Integer.MAX_VALUE : original;
    }
}
