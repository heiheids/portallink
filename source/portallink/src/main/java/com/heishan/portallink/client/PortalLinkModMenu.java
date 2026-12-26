package com.heishan.portallink.client;

import com.heishan.portallink.client.gui.PortalLinkConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public final class PortalLinkModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return PortalLinkConfigScreen::new;
    }
}
