package com.provismet.extendedenchanting.datagen;

import com.provismet.combatplus.api.tag.CombatPlusEnchantmentTags;
import com.provismet.extendedenchanting.registries.EEEnchantments;
import com.provismet.extendedenchanting.utility.tags.EEEnchantmentTags;
import com.provismet.lilylib.datagen.tag.LilyTagProviders;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalEnchantmentTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantments;

import java.util.concurrent.CompletableFuture;

public class EnchantmentTagGenerator extends LilyTagProviders.LilyEnchantmentTagProvider {
    public EnchantmentTagGenerator(FabricPackOutput output, CompletableFuture<Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags (Provider arg) {
        this.builder(EEEnchantmentTags.HEART)
            .add(EEEnchantments.SUN_HEART)
            .add(EEEnchantments.MOON_HEART)
            .add(EEEnchantments.BRIMSTONE_HEART)
            .add(EEEnchantments.VOID_HEART);

        this.builder(EEEnchantmentTags.HEART_EXCLUSIVE)
            .addOptionalTag(EEEnchantmentTags.HEART);

        this.builder(EEEnchantmentTags.LAUNCH_EXCLUSIVE)
            .add(Enchantments.KNOCKBACK);

        this.builder(CombatPlusEnchantmentTags.ADDITIONAL_DAMAGE)
            .add(EEEnchantments.GLASS)
            .add(EEEnchantments.INITIATIVE)
            .add(EEEnchantments.SOLITUDE);

        this.builder(CombatPlusEnchantmentTags.ASPECT)
            .add(EEEnchantments.LEECHING_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT)
            .add(EEEnchantments.FROST_ASPECT);
        
        this.builder(CombatPlusEnchantmentTags.WEAPON_UTILITY)
            .add(EEEnchantments.FEINT)
            .add(EEEnchantments.DUAL_STRIKE)
            .add(EEEnchantments.RAMPAGE);

        this.builder(ConventionalEnchantmentTags.ENTITY_DEFENSE_ENHANCEMENTS)
            .add(EEEnchantments.COMBUSTION_PROTECTION)
            .add(EEEnchantments.WEAPON_PROTECTION);

        this.builder(EnchantmentTags.ARMOR_EXCLUSIVE)
            .add(EEEnchantments.COMBUSTION_PROTECTION)
            .add(EEEnchantments.WEAPON_PROTECTION);

        this.builder(EnchantmentTags.BOOTS_EXCLUSIVE)
            .add(EEEnchantments.SOIL_WALKER);

        this.builder(EnchantmentTags.TREASURE)
            .add(EEEnchantments.SOLITUDE)
            .add(EEEnchantments.CHORUS_CURSE)
            .addOptionalTag(EEEnchantmentTags.HEART);

        this.builder(EnchantmentTags.NON_TREASURE)
            .add(EEEnchantments.LEECHING_ASPECT)
            .add(EEEnchantments.FROST_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT)
            .add(EEEnchantments.INITIATIVE)
            .add(EEEnchantments.GLASS)
            .add(EEEnchantments.DUAL_STRIKE)
            .add(EEEnchantments.FEINT)
            .add(EEEnchantments.RAMPAGE)
            .add(EEEnchantments.LAUNCH)
            .add(EEEnchantments.WEAPON_PROTECTION)
            .add(EEEnchantments.COMBUSTION_PROTECTION)
            .add(EEEnchantments.REPLANT)
            .add(EEEnchantments.SOIL_WALKER);

        this.builder(EnchantmentTags.IN_ENCHANTING_TABLE)
            .add(EEEnchantments.LEECHING_ASPECT)
            .add(EEEnchantments.FROST_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT)
            .add(EEEnchantments.INITIATIVE)
            .add(EEEnchantments.GLASS)
            .add(EEEnchantments.DUAL_STRIKE)
            .add(EEEnchantments.FEINT)
            .add(EEEnchantments.RAMPAGE)
            .add(EEEnchantments.LAUNCH)
            .add(EEEnchantments.WEAPON_PROTECTION)
            .add(EEEnchantments.COMBUSTION_PROTECTION)
            .add(EEEnchantments.REPLANT)
            .add(EEEnchantments.SOIL_WALKER);

        this.builder(EnchantmentTags.CURSE)
            .add(EEEnchantments.CHORUS_CURSE);

        this.builder(EnchantmentTags.ON_MOB_SPAWN_EQUIPMENT)
            .add(EEEnchantments.SOLITUDE)
            .add(EEEnchantments.RAMPAGE)
            .add(EEEnchantments.LAUNCH)
            .add(EEEnchantments.WEAPON_PROTECTION)
            .add(EEEnchantments.FROST_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT);

        this.builder(EnchantmentTags.ON_TRADED_EQUIPMENT)
            .add(EEEnchantments.LEECHING_ASPECT)
            .add(EEEnchantments.FROST_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT)
            .add(EEEnchantments.INITIATIVE)
            .add(EEEnchantments.GLASS)
            .add(EEEnchantments.DUAL_STRIKE)
            .add(EEEnchantments.FEINT)
            .add(EEEnchantments.RAMPAGE)
            .add(EEEnchantments.LAUNCH);

        this.builder(EnchantmentTags.ON_RANDOM_LOOT)
            .add(EEEnchantments.LEECHING_ASPECT)
            .add(EEEnchantments.FROST_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT)
            .add(EEEnchantments.INITIATIVE)
            .add(EEEnchantments.GLASS)
            .add(EEEnchantments.DUAL_STRIKE)
            .add(EEEnchantments.FEINT)
            .add(EEEnchantments.RAMPAGE)
            .add(EEEnchantments.LAUNCH)
            .add(EEEnchantments.WEAPON_PROTECTION)
            .add(EEEnchantments.COMBUSTION_PROTECTION)
            .add(EEEnchantments.REPLANT)
            .add(EEEnchantments.SOIL_WALKER)
            .add(EEEnchantments.CHORUS_CURSE);

        this.builder(EnchantmentTags.TRADEABLE)
            .add(EEEnchantments.LEECHING_ASPECT)
            .add(EEEnchantments.FROST_ASPECT)
            .add(EEEnchantments.LIGHTNING_ASPECT)
            .add(EEEnchantments.INITIATIVE)
            .add(EEEnchantments.GLASS)
            .add(EEEnchantments.DUAL_STRIKE)
            .add(EEEnchantments.FEINT)
            .add(EEEnchantments.RAMPAGE)
            .add(EEEnchantments.LAUNCH)
            .add(EEEnchantments.WEAPON_PROTECTION)
            .add(EEEnchantments.COMBUSTION_PROTECTION)
            .add(EEEnchantments.REPLANT)
            .add(EEEnchantments.SOIL_WALKER)
            .add(EEEnchantments.CHORUS_CURSE);
    }
}
