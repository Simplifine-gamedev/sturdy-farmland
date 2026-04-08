package com.orca.sturdyfarmland;

import com.orca.sturdyfarmland.block.ReinforcedFarmlandBlock;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SturdyFarmland implements ModInitializer {
    public static final String MOD_ID = "sturdy-farmland";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Identifier REINFORCED_FARMLAND_ID = Identifier.of(MOD_ID, "reinforced_farmland");

    public static final Block REINFORCED_FARMLAND = new ReinforcedFarmlandBlock(
            AbstractBlock.Settings.create()
                    .strength(2.0f, 1200.0f)
                    .sounds(BlockSoundGroup.GRAVEL)
                    .ticksRandomly()
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, REINFORCED_FARMLAND_ID, REINFORCED_FARMLAND);

        Registry.register(Registries.ITEM, REINFORCED_FARMLAND_ID,
                new BlockItem(REINFORCED_FARMLAND, new Item.Settings()));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(REINFORCED_FARMLAND);
        });

        LOGGER.info("Sturdy Farmland initialized! Farmland can no longer be trampled.");
    }
}
