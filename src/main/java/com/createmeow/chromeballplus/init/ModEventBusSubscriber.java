package com.createmeow.chromeballplus.init;

import com.createmeow.chromeballplus.ChromeBallPlus;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.data.event.GatherDataEvent;

@Mod.EventBusSubscriber(modid = ChromeBallPlus.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusSubscriber {
    public static void register() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItemCategories.ITEM_CATEGORIES.register(eventBus);
        ModItems.ITEMS.register(eventBus);
        ModProjectiles.PROJECTILES.register(eventBus);
    }
    @Mod.EventBusSubscriber(modid = ChromeBallPlus.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class DataGenerators {
        @SubscribeEvent
        public static void onGatherData(GatherDataEvent event) {
            if (event.includeClient()) {
                var generator = event.getGenerator();
                var existingFileHelper = event.getExistingFileHelper();
                
                generator.addProvider(true, new com.createmeow.chromeballplus.data.ModItemModelProvider(generator.getPackOutput(), existingFileHelper));
            }
        }
    }
}
