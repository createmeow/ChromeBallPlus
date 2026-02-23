package com.createmeow.chromeballplus.init;

import com.createmeow.chromeballplus.ChromeBallPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.DeferredRegister;

public class ModProjectiles {
    public static final DeferredRegister<EntityType<?>> PROJECTILES = 
            DeferredRegister.create(Registries.ENTITY_TYPE, ChromeBallPlus.MOD_ID);
    
    // 使用 Minecraft 内置的 Snowball 实体作为基础，不需要额外注册
}

