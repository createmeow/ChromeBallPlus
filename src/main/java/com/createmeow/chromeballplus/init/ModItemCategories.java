package com.createmeow.chromeballplus.init;

import com.createmeow.chromeballplus.ChromeBallPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModItemCategories {
    public static final DeferredRegister<CreativeModeTab> ITEM_CATEGORIES = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChromeBallPlus.MOD_ID);
    
    public static final RegistryObject<CreativeModeTab> CATEGORY_360 = ITEM_CATEGORIES.register("category_360", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.360类"))
            .icon(() -> ModItems.CATEGORY_360_ICON.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.CATEGORY_360_ICON.get());
                output.accept(ModItems.MOBILE_ASSISTANT.get());
                output.accept(ModItems.SECURITY_GUARD.get());
                output.accept(ModItems.CLEAN_PRO.get());
                output.accept(ModItems.ANTIVIRUS.get());
                output.accept(ModItems.AI_OFFICE.get());
                output.accept(ModItems.NANO_AI.get());
                output.accept(ModItems.BIRD_WALLPAPER.get());
                output.accept(ModItems.BIRD_LIVE_WALLPAPER.get());
                output.accept(ModItems.GAME_HALL.get());
                output.accept(ModItems.COMPRESS.get());
                output.accept(ModItems.HEALTH_ASSISTANT.get());
                output.accept(ModItems.SOFTWARE_STORE.get());
                output.accept(ModItems.DESKTOP_ASSISTANT.get());
                output.accept(ModItems.AI_XIAOBEI.get());
                
                output.accept(ModItems.SMALL_OPERA_BALL.get());
                output.accept(ModItems.IE_BALL.get());
                output.accept(ModItems.OPERA_BALL.get());
                output.accept(ModItems.FIREFOX_BALL.get());
                output.accept(ModItems.C360_SPEED_BALL.get());
                output.accept(ModItems.C360_SECURITY_BALL.get());
                output.accept(ModItems.IE_MODE_EDGE_BALL.get());
                output.accept(ModItems.EDGE_BALL.get());
            })
            .build());
}
