/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.integration.quantum;

import appeng.api.networking.crafting.ICraftingMedium;

/** Optional provider access using only AE's public types. */
public interface QuantumBatchProvider {

    ICraftingMedium nativeMedium();
}
