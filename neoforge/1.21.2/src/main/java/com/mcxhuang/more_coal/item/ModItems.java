package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;



public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoreCoal.MOD_ID);

    public static final Map<CoalType, DeferredItem<Item>> COAL_ITEMS = new LinkedHashMap<>();

    static {
        for (CoalType type : CoalType.values()) {
            DeferredItem<Item> item = ITEMS.registerItem(type.getName(),
                    properties -> new Item(properties));
            COAL_ITEMS.put(type, item);
        }
    }

    public static final Map<CoalType, DeferredItem<BlockItem>> COAL_BLOCK_ITEMS = new LinkedHashMap<>();

    static {
        for (CoalType type : CoalType.values()) {
            DeferredBlock<Block> block = ModBlocks.getCoalBlock(type);
            String blockItemName = type.getName().replace("_coal", "_coal_block");
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, blockItemName);

            Item.Properties props = new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, id))
                    .useBlockDescriptionPrefix();

            DeferredItem<BlockItem> blockItem = ITEMS.register(blockItemName,
                    () -> new BlockItem(block.get(), props));
            COAL_BLOCK_ITEMS.put(type, blockItem);
        }
    }

    public static final DeferredItem<BlockItem> FLINT_BLOCK_ITEM = ITEMS.register(
            "flint_block",
            () -> new BlockItem(
                    ModBlocks.FLINT_BLOCK.get(),
                    new Item.Properties()
                            .setId(ResourceKey.create(Registries.ITEM,
                                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "flint_block")))
                            .useBlockDescriptionPrefix()
            )
    );

    public static final DeferredItem<BlockItem> NETHER_STAR_BLOCK_ITEM = ITEMS.register(
            "nether_star_block",
            () -> new BlockItem(
                    ModBlocks.NETHER_STAR_BLOCK.get(),
                    new Item.Properties()
                            .setId(ResourceKey.create(Registries.ITEM,
                                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "nether_star_block")))
                            .useBlockDescriptionPrefix()
            )
    );



    public static final DeferredItem<Item> BIG_TORCH = ITEMS.registerItem(
            "big_torch",
            props -> new TorchItem(
                    // The item properties.
                    swordProperties(ModToolMaterial.BIG_TORCH, props, 3, -2.4f),
                    4
            )
    );

    public static final DeferredItem<Item> SUPER_TORCH = ITEMS.registerItem(
            "super_torch",
            props -> new TorchItem(
                    // The item properties.
                    swordProperties(ModToolMaterial.SUPER_TORCH, props, 3, -2.4f),
                    8
            )
    );

    private static Item.Properties swordProperties(ToolMaterial material, Item.Properties properties,
                                                  float attackDamage, float attackSpeed) {
        HolderGetter<Block> blocks = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
        ItemAttributeModifiers attributes = ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                                attackDamage + material.attackDamageBonus(),
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                attackSpeed,
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
        return properties
                .durability(material.durability())
                // direct torch repair component: 21.2.1-beta datagen rejects tag-based
                // repair components on modded items
                .repairable(Items.TORCH)
                .enchantable(material.enchantmentValue())
                .component(DataComponents.TOOL, new Tool(List.of(
                        Tool.Rule.minesAndDrops(HolderSet.direct(Blocks.COBWEB.builtInRegistryHolder()), 15.0F),
                        Tool.Rule.overrideSpeed(blocks.getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)
                ), 1.0F, 2))
                .attributes(attributes);
    }


    public static DeferredItem<Item> getCoal(CoalType type) {
        return COAL_ITEMS.get(type);
    }


    private ModItems() {}
}
