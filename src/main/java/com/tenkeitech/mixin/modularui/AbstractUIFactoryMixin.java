/*
 * SPDX-FileCopyrightText: 2026 TenkeiTech
 * SPDX-License-Identifier: GPL-3.0-only
 */
package com.tenkeitech.mixin.modularui;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.cleanroommc.modularui.api.IGuiHolder;
import com.cleanroommc.modularui.factory.AbstractUIFactory;
import com.cleanroommc.modularui.factory.GuiData;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.screen.UISettings;
import com.cleanroommc.modularui.value.sync.PanelSyncManager;
import com.tenkeitech.gui.WirelessMeHatchGuiSupport;

/** Adds TenkeiTech's side dock to MUI2 screens which bypass the GT5U hatch GUI base class. */
@Mixin(value = AbstractUIFactory.class, remap = false)
public abstract class AbstractUIFactoryMixin {

    @Inject(method = "createPanel", at = @At("RETURN"))
    @SuppressWarnings("unchecked")
    private void tenkeitech$attachWirelessMeSideDock(GuiData data, PanelSyncManager syncManager, UISettings settings,
        CallbackInfoReturnable<ModularPanel> callback) {
        AbstractUIFactory<GuiData> factory = (AbstractUIFactory<GuiData>) (Object) this;
        IGuiHolder<?> holder = factory.getGuiHolder(data);
        WirelessMeHatchGuiSupport.attachDefaultSideDock(holder, callback.getReturnValue(), syncManager);
    }
}
