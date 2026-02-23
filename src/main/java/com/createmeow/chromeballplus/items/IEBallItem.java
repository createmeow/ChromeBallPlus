package com.createmeow.chromeballplus.items;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;

public class IEBallItem extends Item {
    public IEBallItem(Properties pProperties) {
        super(pProperties);
    }
    
    @Override
    public int getUseDuration(ItemStack pStack) {
        return 200; // 10秒 = 200 tick
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        pPlayer.startUsingItem(pHand);
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }
    
    @Override
    public void onUseTick(Level pLevel, LivingEntity pLivingEntity, ItemStack pStack, int pRemainingUseDuration) {
        super.onUseTick(pLevel, pLivingEntity, pStack, pRemainingUseDuration);
    }
    
    @Override
    public void releaseUsing(ItemStack pStack, Level pLevel, LivingEntity pLivingEntity, int pTimeCharged) {
        if (pLivingEntity instanceof Player player) {
            int i = this.getUseDuration(pStack) - pTimeCharged;
            if (i >= 200) { // 确保蓄力满10秒
                if (!pLevel.isClientSide) {
                    Snowball snowball = new Snowball(pLevel, player) {
                        @Override
                        protected Item getDefaultItem() {
                            return IEBallItem.this;
                        }
                        
                        @Override
                        protected void onHit(net.minecraft.world.phys.HitResult result) {
                            super.onHit(result);
                            this.discard();
                        }
                    };
                    snowball.setItem(pStack.copy());
                    snowball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
                    pLevel.addFreshEntity(snowball);
                    if (!player.getAbilities().instabuild) {
                        pStack.shrink(1);
                    }
                }
            }
        }
    }
}
