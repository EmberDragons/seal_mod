package ember.seal;

import ember.seal.entity.ModEnties;
import ember.seal.entity.ModWorldGeneration;
import ember.seal.entity.custom.SealEntity;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SealMob implements ModInitializer {
	public static final String MOD_ID = "sealmob";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModWorldGeneration.generateModWorldGeneration();

		LOGGER.info("Hello Fabric world!");

		FabricDefaultAttributeRegistry.register(ModEnties.SEAL, SealEntity.createSealAttributes());
	}
}