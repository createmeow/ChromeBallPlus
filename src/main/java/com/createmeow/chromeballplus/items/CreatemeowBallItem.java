package com.createmeow.chromeballplus.items;

import com.createmeow.chromeballplus.init.ModItems;
import net.minecraft.core.particles.ParticleTypes;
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

public class CreatemeowBallItem extends Item {
    public CreatemeowBallItem(Properties pProperties) {
        super(pProperties);
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        if (!pLevel.isClientSide) {
            Snowball snowball = new Snowball(pLevel, pPlayer) {
                @Override
                protected Item getDefaultItem() {
                    return CreatemeowBallItem.this;
                }
                
                @Override
                protected void onHit(net.minecraft.world.phys.HitResult result) {
                    super.onHit(result);
                    Level level = this.level();
                    if (!level.isClientSide) {
                        ServerLevel serverLevel = (ServerLevel) level;
                        Vec3 pos = result.getLocation();
                        
                        serverLevel.addParticle(ParticleTypes.CLOUD, pos.x, pos.y, pos.z, 0, 0, 0);
                        
                        // 生成本mod注册的所有弹射物物品
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z, new ItemStack(ModItems.SMALL_OPERA_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.2, pos.y, pos.z, new ItemStack(ModItems.IE_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.2, pos.y, pos.z, new ItemStack(ModItems.OPERA_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z + 0.2, new ItemStack(ModItems.FIREFOX_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x, pos.y, pos.z - 0.2, new ItemStack(ModItems.C360_SPEED_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.2, pos.y, pos.z + 0.2, new ItemStack(ModItems.C360_SECURITY_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.2, pos.y, pos.z - 0.2, new ItemStack(ModItems.IE_MODE_EDGE_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x + 0.2, pos.y, pos.z - 0.2, new ItemStack(ModItems.EDGE_BALL.get())));
                        serverLevel.addFreshEntity(new ItemEntity(serverLevel, pos.x - 0.2, pos.y, pos.z + 0.2, new ItemStack(ModItems.CREATEMEOW_BALL.get())));
                        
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