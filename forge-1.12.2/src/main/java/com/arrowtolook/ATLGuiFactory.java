package com.arrowtolook;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.client.IModGuiFactory;
import net.minecraftforge.fml.client.config.GuiConfig;

import java.util.Set;

public class ATLGuiFactory implements IModGuiFactory {
    @Override public void initialize(Minecraft mc) {}
    @Override public boolean hasConfigGui() { return true; }
    @Override public GuiScreen createConfigGui(GuiScreen parent) {
        return new GuiConfig(parent,
                new ConfigElement(ArrowToLook.config.getCategory(Configuration.CATEGORY_GENERAL)).getChildElements(),
                ArrowToLook.MODID, false, false, ArrowToLook.NAME);
    }
    @Override public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() { return null; }
}
