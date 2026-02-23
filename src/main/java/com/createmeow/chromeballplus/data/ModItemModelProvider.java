package com.createmeow.chromeballplus.data;

import com.createmeow.chromeballplus.ChromeBallPlus;
import com.createmeow.chromeballplus.init.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ChromeBallPlus.MOD_ID, existingFileHelper);
    }
    
    @Override
    protected void registerModels() {
        // 注册360类物品模型
        registerItemModel(ModItems.MOBILE_ASSISTANT.get());
        registerItemModel(ModItems.SECURITY_GUARD.get());
        registerItemModel(ModItems.CLEAN_PRO.get());
        registerItemModel(ModItems.ANTIVIRUS.get());
        registerItemModel(ModItems.AI_OFFICE.get());
        registerItemModel(ModItems.NANO_AI.get());
        registerItemModel(ModItems.BIRD_WALLPAPER.get());
        registerItemModel(ModItems.BIRD_LIVE_WALLPAPER.get());
        registerItemModel(ModItems.GAME_HALL.get());
        registerItemModel(ModItems.COMPRESS.get());
        registerItemModel(ModItems.HEALTH_ASSISTANT.get());
        registerItemModel(ModItems.SOFTWARE_STORE.get());
        registerItemModel(ModItems.DESKTOP_ASSISTANT.get());
        registerItemModel(ModItems.AI_XIAOBEI.get());
        
        // 注册弹射物物品模型
        registerItemModel(ModItems.SMALL_OPERA_BALL.get());
        registerItemModel(ModItems.IE_BALL.get());
        registerItemModel(ModItems.OPERA_BALL.get());
        registerItemModel(ModItems.FIREFOX_BALL.get());
        registerItemModel(ModItems.C360_SPEED_BALL.get());
        registerItemModel(ModItems.C360_SECURITY_BALL.get());
        registerItemModel(ModItems.IE_MODE_EDGE_BALL.get());
        registerItemModel(ModItems.EDGE_BALL.get());
        registerItemModel(ModItems.CREATEMEOW_BALL.get());
    }
    
    private void registerItemModel(Item item) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
        if (itemId != null) {
            String path = itemId.getPath();
            ItemModelBuilder builder = withExistingParent(path, mcLoc("item/generated"))
                .texture("layer0", modLoc("items/" + path));
        }
    }
}