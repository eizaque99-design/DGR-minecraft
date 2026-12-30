package com.dgr;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;

public class EntityBartender extends EntityLiving {
    public EntityBartender(World world) {
        super(world);
        setSize(0.6F, 1.8F);
        enablePersistence();
    }

    @Override
    protected void initEntityAI() {
        tasks.addTask(0, new EntityAISwimming(this));
        tasks.addTask(1, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
    }

    @Override
    protected boolean processInteract(EntityPlayer player, EnumHand hand) {
        if (hand != EnumHand.MAIN_HAND) return false;
        if (!world.isRemote) {
            int fala = 1 + rand.nextInt(3);
            player.sendMessage(new TextComponentTranslation("dgr.vesna.fala" + fala));
        }
        return true;
    }

    /** So morre com /kill ou no void; no criativo da pra remover batendo. */
    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        boolean criativo = source.getTrueSource() instanceof EntityPlayer
                && ((EntityPlayer) source.getTrueSource()).isCreative();
        if (source == DamageSource.OUT_OF_WORLD || criativo) {
            return super.attackEntityFrom(source, Float.MAX_VALUE);
        }
        return false;
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }
}
