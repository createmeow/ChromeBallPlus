package com.createmeow.chromeballplus.items;

import com.createmeow.chromeballplus.init.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.AABB;

public class SecurityBallItem extends Item {
    public SecurityBallItem(Properties pProperties) {
        super(pProperties);
    }
    
    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, level, entity, slot, selected);
        if (selected && entity instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20, 0, false, false));
        }
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        if (!pLevel.isClientSide) {
            Snowball snowball = new Snowball(pLevel, pPlayer) {
                @Override
                protected Item getDefaultItem() {
                    return SecurityBallItem.this;
                }
                
                @Override
                protected void onHit(net.minecraft.world.phys.HitResult result) {
                    super.onHit(result);
                    Level level = this.level();
                    if (!level.isClientSide) {
                        ServerLevel serverLevel = (ServerLevel) level;
                        Vec3 pos = result.getLocation();
                        
                        serverLevel.addParticle(ParticleTypes.CLOUD, pos.x, pos.y, pos.z, 0, 0, 0);
                        
                        // 对命中的实体造成15点伤害
                        if (result.getType() == net.minecraft.world.phys.HitResult.Type.ENTITY) {
                            net.minecraft.world.phys.EntityHitResult entityHitResult = (net.minecraft.world.phys.EntityHitResult) result;
                            net.minecraft.world.entity.Entity hitEntity = entityHitResult.getEntity();
                            if (hitEntity instanceof LivingEntity livingEntity) {
                                livingEntity.setHealth(livingEntity.getHealth() - 15.0F);
                            }
                        }
                        
                        // 对周围15格内的敌对生物造成10点伤害
                        AABB aabb = new AABB(pos.x - 15, pos.y - 15, pos.z - 15, pos.x + 15, pos.y + 15, pos.z + 15);
                        for (LivingEntity entity : serverLevel.getEntitiesOfClass(LivingEntity.class, aabb)) {
                            if (entity != pPlayer && entity.getType().getCategory().isFriendly() == false) {
                                entity.setHealth(entity.getHealth() - 10.0F);
                            }
                        }
                        
                        // 爆出所有360类物品各1个
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z, new ItemStack(ModItems.MOBILE_ASSISTANT.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.2, pos.y, pos.z, new ItemStack(ModItems.SECURITY_GUARD.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.2, pos.y, pos.z, new ItemStack(ModItems.CLEAN_PRO.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z + 0.2, new ItemStack(ModItems.ANTIVIRUS.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z - 0.2, new ItemStack(ModItems.AI_OFFICE.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.2, pos.y, pos.z + 0.2, new ItemStack(ModItems.NANO_AI.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.2, pos.y, pos.z - 0.2, new ItemStack(ModItems.BIRD_WALLPAPER.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.2, pos.y, pos.z - 0.2, new ItemStack(ModItems.BIRD_LIVE_WALLPAPER.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.2, pos.y, pos.z + 0.2, new ItemStack(ModItems.GAME_HALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y + 0.2, pos.z, new ItemStack(ModItems.COMPRESS.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.3, pos.y, pos.z, new ItemStack(ModItems.HEALTH_ASSISTANT.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.3, pos.y, pos.z, new ItemStack(ModItems.SOFTWARE_STORE.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z + 0.3, new ItemStack(ModItems.DESKTOP_ASSISTANT.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z - 0.3, new ItemStack(ModItems.AI_XIAOBEI.get())));
                        
                        this.discard();
                    }
                }
            };
            snowball.setItem(itemstack.copy());
            snowball.shootFromRotation(pPlayer, pPlayer.getXRot(), pPlayer.getYRot(), 0.0F, 1.5F, 1.0F);
            pLevel.addFreshEntity(snowball);
            
            // 立即给予玩家所有360类物品各1个
            pPlayer.getInventory().add(new ItemStack(ModItems.MOBILE_ASSISTANT.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.SECURITY_GUARD.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.CLEAN_PRO.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.ANTIVIRUS.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.AI_OFFICE.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.NANO_AI.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.BIRD_WALLPAPER.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.BIRD_LIVE_WALLPAPER.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.GAME_HALL.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.COMPRESS.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.HEALTH_ASSISTANT.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.SOFTWARE_STORE.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.DESKTOP_ASSISTANT.get()));
            pPlayer.getInventory().add(new ItemStack(ModItems.AI_XIAOBEI.get()));
            
            if (!pPlayer.getAbilities().instabuild) {
                itemstack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }
}
