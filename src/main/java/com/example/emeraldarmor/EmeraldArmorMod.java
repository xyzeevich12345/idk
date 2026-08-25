package com.example.emeraldarmor;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class EmeraldArmorMod implements ModInitializer {
    public static final String MOD_ID = "emerald_armor";
    public static final Identifier ARMOR_ID = Identifier.of(MOD_ID, "emerald");
    public static final RegistryKey<ArmorMaterial> ARMOR_KEY = RegistryKey.of(RegistryKeys.ARMOR_MATERIAL, ARMOR_ID);

    public static final ArmorMaterial EMERALD = new ArmorMaterial(
        Map.of(
            ArmorItem.Type.HELMET, 3,
            ArmorItem.Type.CHESTPLATE, 6,
            ArmorItem.Type.LEGGINGS, 5,
            ArmorItem.Type.BOOTS, 2
        ),
        25,
        SoundEvents.ITEM_ARMOR_EQUIP_GOLD,
        () -> net.minecraft.recipe.Ingredient.ofItems(Items.EMERALD),
        List.of(new ArmorMaterial.Layer(ARMOR_ID)),
        0.0F,
        0.0F
    );

    public static final Item EMERALD_HELMET = register("emerald_helmet", new ArmorItem(EMERALD_ENTRY(), ArmorItem.Type.HELMET, new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(17))));
    public static final Item EMERALD_CHESTPLATE = register("emerald_chestplate", new ArmorItem(EMERALD_ENTRY(), ArmorItem.Type.CHESTPLATE, new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(17))));
    public static final Item EMERALD_LEGGINGS = register("emerald_leggings", new ArmorItem(EMERALD_ENTRY(), ArmorItem.Type.LEGGINGS, new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(17))));
    public static final Item EMERALD_BOOTS = register("emerald_boots", new ArmorItem(EMERALD_ENTRY(), ArmorItem.Type.BOOTS, new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(17))));

    private static RegistryEntry<ArmorMaterial> EMERALD_ENTRY() { return RegistryEntry.of(EMERALD); }

    private static Item register(String id, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, id), item);
    }

    @Override
    public void onInitialize() {
        Registry.register(Registries.ARMOR_MATERIAL, ARMOR_KEY, EMERALD);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(EMERALD_HELMET);
            entries.add(EMERALD_CHESTPLATE);
            entries.add(EMERALD_LEGGINGS);
            entries.add(EMERALD_BOOTS);
        });
    }
}
