package com.createmeow.chromeballplus.items;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;

public class IEModeEdgeBallItem extends Item {
    public IEModeEdgeBallItem(Properties pProperties) {
        super(pProperties);
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        // 检查是否在Windows平台上
        if (!System.getProperty("os.name").toLowerCase().contains("win")) {
            return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
        }
        if (!pLevel.isClientSide) {
            Snowball snowball = new Snowball(pLevel, pPlayer) {
                @Override
                protected Item getDefaultItem() {
                    return IEModeEdgeBallItem.this;
                }
                
                @Override
                protected void onHit(net.minecraft.world.phys.HitResult result) {
                    super.onHit(result);
                    this.discard();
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