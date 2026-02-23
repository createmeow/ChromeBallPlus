package com.createmeow.chromeballplus.init;

import com.createmeow.chromeballplus.ChromeBallPlus;
import com.createmeow.chromeballplus.items.IEBallItem;
import com.createmeow.chromeballplus.items.OperaBallItem;
import com.createmeow.chromeballplus.items.FirefoxBallItem;
import com.createmeow.chromeballplus.items.SpeedBallItem;
import com.createmeow.chromeballplus.items.SecurityBallItem;
import com.createmeow.chromeballplus.items.EdgeBallItem;
import com.createmeow.chromeballplus.items.SmallOperaBallItem;
import com.createmeow.chromeballplus.items.IEModeEdgeBallItem;
import com.createmeow.chromeballplus.items.CreatemeowBallItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, ChromeBallPlus.MOD_ID);
    
    // 360类物品
    public static final RegistryObject<Item> CATEGORY_360_ICON = ITEMS.register("category_360_icon", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MOBILE_ASSISTANT = ITEMS.register("360_mobile_assistant", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SECURITY_GUARD = ITEMS.register("360_security_guard", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CLEAN_PRO = ITEMS.register("360_clean_pro", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ANTIVIRUS = ITEMS.register("360_antivirus", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> AI_OFFICE = ITEMS.register("360_ai_office", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> NANO_AI = ITEMS.register("360_nano_ai", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BIRD_WALLPAPER = ITEMS.register("360_bird_wallpaper", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BIRD_LIVE_WALLPAPER = ITEMS.register("360_bird_live_wallpaper", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> GAME_HALL = ITEMS.register("360_game_hall", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> COMPRESS = ITEMS.register("360_compress", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> HEALTH_ASSISTANT = ITEMS.register("360_health_assistant", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SOFTWARE_STORE = ITEMS.register("360_software_store", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DESKTOP_ASSISTANT = ITEMS.register("360_desktop_assistant", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> AI_XIAOBEI = ITEMS.register("360_ai_xiaobei", () -> new Item(new Item.Properties().stacksTo(1)));
    
    // 弹射物
    public static final RegistryObject<Item> SMALL_OPERA_BALL = ITEMS.register("small_opera_ball", () -> new SmallOperaBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> IE_BALL = ITEMS.register("ie_ball", () -> new IEBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> OPERA_BALL = ITEMS.register("opera_ball", () -> new OperaBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> FIREFOX_BALL = ITEMS.register("firefox_ball", () -> new FirefoxBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> C360_SPEED_BALL = ITEMS.register("360_speed_ball", () -> new SpeedBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> C360_SECURITY_BALL = ITEMS.register("360_security_ball", () -> new SecurityBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> IE_MODE_EDGE_BALL = ITEMS.register("ie_mode_edge_ball", () -> new IEModeEdgeBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> EDGE_BALL = ITEMS.register("edge_ball", () -> new EdgeBallItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> CREATEMEOW_BALL = ITEMS.register("createmeow_ball", () -> new CreatemeowBallItem(new Item.Properties().stacksTo(16)));
}
