package com.createmeow.chromeballplus.items;

import com.createmeow.chromeballplus.init.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import java.util.Random;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;

public class OperaBallItem extends Item {
    public OperaBallItem(Properties pProperties) {
        super(pProperties);
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        if (!pLevel.isClientSide) {
            Snowball snowball = new Snowball(pLevel, pPlayer) {
                @Override
                protected Item getDefaultItem() {
                    return OperaBallItem.this;
                }
                
                @Override
                protected void onHit(net.minecraft.world.phys.HitResult result) {
                    super.onHit(result);
                    Level level = this.level();
                    if (!level.isClientSide) {
                        ServerLevel serverLevel = (ServerLevel) level;
                        Vec3 pos = result.getLocation();
                        Random random = new Random();
                        int count = random.nextInt(3) + 3; // 3-5个
                        
                        for (int i = 0; i < count; i++) {
                            double offsetX = random.nextGaussian() * 0.5;
                            double offsetZ = random.nextGaussian() * 0.5;
                            Vec3 spawnPos = pos.add(offsetX, 0.5, offsetZ);
                            
                            serverLevel.addParticle(ParticleTypes.CLOUD, spawnPos.x, spawnPos.y, spawnPos.z, 0, 0, 0);
                            serverLevel.addFreshEntity(new net.minecraft.world.entity.item.ItemEntity(serverLevel, spawnPos.x, spawnPos.y, spawnPos.z, new ItemStack(ModItems.SMALL_OPERA_BALL.get())));
                        }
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
