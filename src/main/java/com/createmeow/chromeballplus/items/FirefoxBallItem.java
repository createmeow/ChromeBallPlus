package com.createmeow.chromeballplus.items;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;

public class FirefoxBallItem extends Item {
    public FirefoxBallItem(Properties pProperties) {
        super(pProperties);
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        if (!pLevel.isClientSide) {
            Snowball snowball = new Snowball(pLevel, pPlayer) {
                @Override
                protected Item getDefaultItem() {
                    return FirefoxBallItem.this;
                }
                
                @Override
                protected void onHit(net.minecraft.world.phys.HitResult result) {
                    super.onHit(result);
                    Level level = this.level();
                    if (!level.isClientSide) {
                        ServerLevel serverLevel = (ServerLevel) level;
                        Vec3 pos = result.getLocation();
                        
                        serverLevel.addParticle(ParticleTypes.CLOUD, pos.x, pos.y, pos.z, 0, 0, 0);
                        
                        Fox fox = new Fox(EntityType.FOX, serverLevel);
                        fox.setPos(pos.x, pos.y, pos.z);
                        fox.setCustomName(Component.literal("firefox"));
                        fox.setPersistenceRequired();
                        serverLevel.addFreshEntity(fox);
                        
                        this.discard();
                    }
                }
            };
            snowball.setItem(itemstack.copy());
            snowball.shootFromRotation(pPlayer, pPlayer.getXRot(), pPlayer.getYRot(), 0.0F, 1.5F, 1.0F);
            pLevel.addFreshEntity(snowball);
            if (!pPlayer.getAbilities().instabuild) {
                itemstack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }
}
