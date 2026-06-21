package net.nator.dragondropsegg.loot;

import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.Mod;
import net.nator.dragondropsegg.DragonDropsEgg;

@Mod.EventBusSubscriber(modid = DragonDropsEgg.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Drops {

    public static void onDragonDeath(LivingDropsEvent event) {
            if (event.getEntity() instanceof EnderDragon dragon) {
                ItemStack dragonEgg = new ItemStack(Items.DRAGON_EGG, 1);
                ItemEntity eggEntity = new ItemEntity(
                        dragon.level(),
                        dragon.getX(),
                        dragon.getY(),
                        dragon.getZ(),
                        dragonEgg
                );
                event.getDrops().add(eggEntity);
            }
    }
}

