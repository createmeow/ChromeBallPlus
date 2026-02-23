package com.createmeow.chromeballplus.projectiles;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public abstract class AbstractBallProjectile extends ThrowableItemProjectile {
    
    public AbstractBallProjectile(EntityType<? extends AbstractBallProjectile> type, Level level) {
        super(type, level);
    }
    
    public AbstractBallProjectile(EntityType<? extends AbstractBallProjectile> type, LivingEntity shooter, Level level) {
        super(type, shooter, level);
    }
    
    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        // 子类实现具体的命中逻辑
    }
    
    @Override
    protected abstract net.minecraft.world.item.Item getDefaultItem();
}
