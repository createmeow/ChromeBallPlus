package com.createmeow.chromeballplus;

import com.createmeow.chromeballplus.init.ModEventBusSubscriber;
import net.minecraftforge.fml.common.Mod;

@Mod(ChromeBallPlus.MOD_ID)
public class ChromeBallPlus {
    public static final String MOD_ID = "chromeballplus";
    
    public ChromeBallPlus() {
        ModEventBusSubscriber.register();
    }
}
