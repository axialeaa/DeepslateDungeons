package com.axialeaa.deepslate_dungeons.registry;

import com.axialeaa.deepslate_dungeons.DeepslateDungeons;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.entity.ChiseledBookShelfBlockEntity;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public final class ModLootTables {

	public static final ResourceKey<LootTable> STRONGHOLD_LIBRARY_BOOKSHELF = create("chests/stronghold_library_bookshelf");

	private ModLootTables() {}

	private static ResourceKey<LootTable> create(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, DeepslateDungeons.id(path));
    }

	public static void bootstrap(BootstrapContext<LootTable> context) {
		HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);

		context.register(STRONGHOLD_LIBRARY_BOOKSHELF, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.setRolls(ContextIntProviders.exactly(ChiseledBookShelfBlockEntity.MAX_BOOKS_IN_STORAGE))
				.add(EmptyLootItem.emptyItem().setWeight(70))
				.add(LootItem.lootTableItem(Items.BOOK).setWeight(69))
				.add(LootItem.lootTableItem(Items.BOOK)
					.setWeight(1)
					.apply(EnchantWithLevelsFunction.enchantWithLevels(
						enchantments,
						ContextIntProviders.exactly(30)
					))
				)
			)
			.build()
		);
	}

}
