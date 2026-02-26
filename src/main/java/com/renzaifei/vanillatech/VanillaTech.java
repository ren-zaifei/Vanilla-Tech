package com.renzaifei.vanillatech;

import net.fabricmc.api.ModInitializer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VanillaTech implements ModInitializer {
	public static final String MOD_ID = "vanilla-tech";

	public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		LOGGER.info("Be Fabric Great!");
	}
}