package com.axialeaa.deepslate_dungeons;

import com.axialeaa.deepslate_dungeons.registry.ModBlocks;
import com.axialeaa.deepslate_dungeons.registry.ModGameRules;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import survivalblock.atmosphere.registrar.Registrant;

import java.util.function.Function;

import static com.axialeaa.deepslate_dungeons.registry.ModBlocks.*;

public class DeepslateDungeons implements ModInitializer {

	public static final String MOD_ID = "deepslate-dungeons";

	@Override
	public void onInitialize() {
		ModBlocks.init();
		ModGameRules.init();

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> entries.insertAfter(
            Items.INFESTED_DEEPSLATE,
            INFESTED_COBBLED_DEEPSLATE,
            INFESTED_DEEPSLATE_BRICKS,
            INFESTED_CRACKED_DEEPSLATE_BRICKS,
            INFESTED_CHISELED_DEEPSLATE
        ));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static <R extends Registrant<?>> R createRegistrant(Function<String, R> registrant) {
		return registrant.apply(MOD_ID);
	}

}