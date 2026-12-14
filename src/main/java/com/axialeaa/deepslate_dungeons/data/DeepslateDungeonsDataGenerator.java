package com.axialeaa.deepslate_dungeons.data;

import com.axialeaa.deepslate_dungeons.data.provider.ModBlockLootSubProvider;
import com.axialeaa.deepslate_dungeons.data.provider.ModBlockTagsProvider;
import com.axialeaa.deepslate_dungeons.data.provider.ModDynamicRegistryProvider;
import com.axialeaa.deepslate_dungeons.data.provider.ModModelProvider;
import com.axialeaa.deepslate_dungeons.registry.ModLootTables;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class DeepslateDungeonsDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(ModBlockLootSubProvider::new);
        pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModDynamicRegistryProvider::new);
        pack.addProvider(ModModelProvider::new);
    }

	@Override
	public void buildReloadableRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.LOOT_TABLE, ModLootTables::bootstrap);
	}

}
