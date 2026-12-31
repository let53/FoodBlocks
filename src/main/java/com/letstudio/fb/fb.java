package com.letstudio.fb;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(fb.MODID)
public class fb
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "fb";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "examplemod" namespace
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "examplemod" namespace
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
        DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> ADD_ITEM =
        LOOT_MODIFIER_SERIALIZERS.register("add_item", () -> AddItemModifier.CODEC);
    
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "examplemod" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Carrot block
    public static final RegistryObject<Block> CARROT_BLOCK = BLOCKS.register("carrot_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> CARROT_BLOCK_ITEM = ITEMS.register("carrot_block", () -> new BlockItem(CARROT_BLOCK.get(), new Item.Properties()));
    // Potato block
    public static final RegistryObject<Block> POTATO_BLOCK = BLOCKS.register("potato_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> POTATO_BLOCK_ITEM = ITEMS.register("potato_block", () -> new BlockItem(POTATO_BLOCK.get(), new Item.Properties()));
    // Apple block
    public static final RegistryObject<Block> APPLE_BLOCK = BLOCKS.register("apple_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> APPLE_BLOCK_ITEM = ITEMS.register("apple_block", () -> new BlockItem(APPLE_BLOCK.get(), new Item.Properties()));
    // Bread block
    public static final RegistryObject<Block> BREAD_BLOCK = BLOCKS.register("bread_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> BREAD_BLOCK_ITEM = ITEMS.register("bread_block", () -> new BlockItem(BREAD_BLOCK.get(), new Item.Properties()));
    // Golden apple block
    public static final RegistryObject<Block> GOLDEN_APPLE_BLOCK = BLOCKS.register("golden_apple_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> GOLDEN_APPLE_BLOCK_ITEM = ITEMS.register("golden_apple_block", () -> new BlockItem(GOLDEN_APPLE_BLOCK.get(), new Item.Properties()));
    // Sweet berries block
    public static final RegistryObject<Block> SWEET_BERRIES_BLOCK = BLOCKS.register("sweet_berries_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> SWEET_BERRIES_BLOCK_ITEM = ITEMS.register("sweet_berries_block", () -> new BlockItem(SWEET_BERRIES_BLOCK.get(), new Item.Properties()));
    // Glow berries block
    public static final RegistryObject<Block> GLOW_BERRIES_BLOCK = BLOCKS.register("glow_berries_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> GLOW_BERRIES_BLOCK_ITEM = ITEMS.register("glow_berries_block", () -> new BlockItem(GLOW_BERRIES_BLOCK.get(), new Item.Properties()));
    // Chorus fruit block
    public static final RegistryObject<Block> CHORUS_FRUIT_BLOCK = BLOCKS.register("chorus_fruit_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> CHORUS_FRUIT_BLOCK_ITEM = ITEMS.register("chorus_fruit_block", () -> new BlockItem(CHORUS_FRUIT_BLOCK.get(), new Item.Properties()));
    // Golden carrot block
    public static final RegistryObject<Block> GOLDEN_CARROT_BLOCK = BLOCKS.register("golden_carrot_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> GOLDEN_CARROT_BLOCK_ITEM = ITEMS.register("golden_carrot_block", () -> new BlockItem(GOLDEN_CARROT_BLOCK.get(), new Item.Properties()));
    // Baked potato block
    public static final RegistryObject<Block> BAKED_POTATO_BLOCK = BLOCKS.register("baked_potato_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> BAKED_POTATO_BLOCK_ITEM = ITEMS.register("baked_potato_block", () -> new BlockItem(BAKED_POTATO_BLOCK.get(), new Item.Properties()));
    // Poisonous potato block
    public static final RegistryObject<Block> POISONOUS_POTATO_BLOCK = BLOCKS.register("poisonous_potato_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> POISONOUS_POTATO_BLOCK_ITEM = ITEMS.register("poisonous_potato_block", () -> new BlockItem(POISONOUS_POTATO_BLOCK.get(), new Item.Properties()));
    // Beetroot block
    public static final RegistryObject<Block> BEETROOT_BLOCK = BLOCKS.register("beetroot_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> BEETROOT_BLOCK_ITEM = ITEMS.register("beetroot_block", () -> new BlockItem(BEETROOT_BLOCK.get(), new Item.Properties()));
    // Beef block
    public static final RegistryObject<Block> BEEF_BLOCK = BLOCKS.register("beef_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> BEEF_BLOCK_ITEM = ITEMS.register("beef_block", () -> new BlockItem(BEEF_BLOCK.get(), new Item.Properties()));
    // Cooked beef block
    public static final RegistryObject<Block> COOKED_BEEF_BLOCK = BLOCKS.register("cooked_beef_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_BEEF_BLOCK_ITEM = ITEMS.register("cooked_beef_block", () -> new BlockItem(COOKED_BEEF_BLOCK.get(), new Item.Properties()));
    // Porkchop block
    public static final RegistryObject<Block> PORKCHOP_BLOCK = BLOCKS.register("porkchop_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> PORKCHOP_BLOCK_ITEM = ITEMS.register("porkchop_block", () -> new BlockItem(PORKCHOP_BLOCK.get(), new Item.Properties()));
    // Cooked porkchop block
    public static final RegistryObject<Block> COOKED_PORKCHOP_BLOCK = BLOCKS.register("cooked_porkchop_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_PORKCHOP_BLOCK_ITEM = ITEMS.register("cooked_porkchop_block", () -> new BlockItem(COOKED_PORKCHOP_BLOCK.get(), new Item.Properties()));
    // Chicken block
    public static final RegistryObject<Block> CHICKEN_BLOCK = BLOCKS.register("chicken_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> CHICKEN_BLOCK_ITEM = ITEMS.register("chicken_block", () -> new BlockItem(CHICKEN_BLOCK.get(), new Item.Properties()));
    // Cooked chicken block
    public static final RegistryObject<Block> COOKED_CHICKEN_BLOCK = BLOCKS.register("cooked_chicken_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_CHICKEN_BLOCK_ITEM = ITEMS.register("cooked_chicken_block", () -> new BlockItem(COOKED_CHICKEN_BLOCK.get(), new Item.Properties()));
    // Mutton block
    public static final RegistryObject<Block> MUTTON_BLOCK = BLOCKS.register("mutton_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> MUTTON_BLOCK_ITEM = ITEMS.register("mutton_block", () -> new BlockItem(MUTTON_BLOCK.get(), new Item.Properties()));
    // Cooked mutton block
    public static final RegistryObject<Block> COOKED_MUTTON_BLOCK = BLOCKS.register("cooked_mutton_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_MUTTON_BLOCK_ITEM = ITEMS.register("cooked_mutton_block", () -> new BlockItem(COOKED_MUTTON_BLOCK.get(), new Item.Properties()));
    // Rabbit block
    public static final RegistryObject<Block> RABBIT_BLOCK = BLOCKS.register("rabbit_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> RABBIT_BLOCK_ITEM = ITEMS.register("rabbit_block", () -> new BlockItem(RABBIT_BLOCK.get(), new Item.Properties()));
    // Cooked rabbit block
    public static final RegistryObject<Block> COOKED_RABBIT_BLOCK = BLOCKS.register("cooked_rabbit_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_RABBIT_BLOCK_ITEM = ITEMS.register("cooked_rabbit_block", () -> new BlockItem(COOKED_RABBIT_BLOCK.get(), new Item.Properties()));
    // Cod block
    public static final RegistryObject<Block> COD_BLOCK = BLOCKS.register("cod_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COD_BLOCK_ITEM = ITEMS.register("cod_block", () -> new BlockItem(COD_BLOCK.get(), new Item.Properties()));
    // Cooked cod block
    public static final RegistryObject<Block> COOKED_COD_BLOCK = BLOCKS.register("cooked_cod_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_COD_BLOCK_ITEM = ITEMS.register("cooked_cod_block", () -> new BlockItem(COOKED_COD_BLOCK.get(), new Item.Properties()));
    // Salmon block
    public static final RegistryObject<Block> SALMON_BLOCK = BLOCKS.register("salmon_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> SALMON_BLOCK_ITEM = ITEMS.register("salmon_block", () -> new BlockItem(SALMON_BLOCK.get(), new Item.Properties()));
    // Cooked salmon block
    public static final RegistryObject<Block> COOKED_SALMON_BLOCK = BLOCKS.register("cooked_salmon_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKED_SALMON_BLOCK_ITEM = ITEMS.register("cooked_salmon_block", () -> new BlockItem(COOKED_SALMON_BLOCK.get(), new Item.Properties()));
    // Tropical fish block
    public static final RegistryObject<Block> TROPICAL_FISH_BLOCK = BLOCKS.register("tropical_fish_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> TROPICAL_FISH_BLOCK_ITEM = ITEMS.register("tropical_fish_block", () -> new BlockItem(TROPICAL_FISH_BLOCK.get(), new Item.Properties()));
    // Puffer fish block
    public static final RegistryObject<Block> PUFFERFISH_BLOCK = BLOCKS.register("pufferfish_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> PUFFERFISH_BLOCK_ITEM = ITEMS.register("pufferfish_block", () -> new BlockItem(PUFFERFISH_BLOCK.get(), new Item.Properties()));
    // Cookie block
    public static final RegistryObject<Block> COOKIE_BLOCK = BLOCKS.register("cookie_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> COOKIE_BLOCK_ITEM = ITEMS.register("cookie_block", () -> new BlockItem(COOKIE_BLOCK.get(), new Item.Properties()));
    // Cake block
    public static final RegistryObject<Block> CAKE_BLOCK = BLOCKS.register("cake_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> CAKE_BLOCK_ITEM = ITEMS.register("cake_block", () -> new BlockItem(CAKE_BLOCK.get(), new Item.Properties()));
    // Pumpkin pie block
    public static final RegistryObject<Block> PUMPKIN_PIE_BLOCK = BLOCKS.register("pumpkin_pie_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> PUMPKIN_PIE_BLOCK_ITEM = ITEMS.register("pumpkin_pie_block", () -> new BlockItem(PUMPKIN_PIE_BLOCK.get(), new Item.Properties()));
    // Rotten flesh block
    public static final RegistryObject<Block> ROTTEN_FLESH_BLOCK = BLOCKS.register("rotten_flesh_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> ROTTEN_FLESH_BLOCK_ITEM = ITEMS.register("rotten_flesh_block", () -> new BlockItem(ROTTEN_FLESH_BLOCK.get(), new Item.Properties()));
    // Spider eye block
    public static final RegistryObject<Block> SPIDER_EYE_BLOCK = BLOCKS.register("spider_eye_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> SPIDER_EYE_BLOCK_ITEM = ITEMS.register("spider_eye_block", () -> new BlockItem(SPIDER_EYE_BLOCK.get(), new Item.Properties()));
    // Mandarin
    public static final RegistryObject<Item> MANDARIN_ITEM = ITEMS.register("mandarin", () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
            .alwaysEat().nutrition(4).saturationMod(2f).build())));
    // Mandarin block
    public static final RegistryObject<Block> MANDARIN_BLOCK = BLOCKS.register("mandarin_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> MANDARIN_BLOCK_ITEM = ITEMS.register("mandarin_block", () -> new BlockItem(MANDARIN_BLOCK.get(), new Item.Properties()));
    // Ice cream
    public static final RegistryObject<Item> ICE_CREAM_ITEM = ITEMS.register("ice_cream", () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
            .alwaysEat().nutrition(4).saturationMod(2f).build())));
    // Ice cream block
    public static final RegistryObject<Block> ICE_CREAM_BLOCK = BLOCKS.register("ice_cream_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5f, 0.5f)));
    public static final RegistryObject<Item> ICE_CREAM_BLOCK_ITEM = ITEMS.register("ice_cream_block", () -> new BlockItem(ICE_CREAM_BLOCK.get(), new Item.Properties()));
    

    

    // Creates a creative tab with the id "examplemod:example_tab" for the example item, that is placed after the combat tab
    public static final RegistryObject<CreativeModeTab> FOOD_BLOCKS_TAB = CREATIVE_MODE_TABS.register("foodblocks", () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> CARROT_BLOCK_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(CARROT_BLOCK_ITEM.get()); 
                output.accept(POTATO_BLOCK_ITEM.get()); 
                output.accept(APPLE_BLOCK_ITEM.get());
                output.accept(BREAD_BLOCK_ITEM.get());
                output.accept(GOLDEN_APPLE_BLOCK_ITEM.get());
                output.accept(SWEET_BERRIES_BLOCK_ITEM.get());
                output.accept(GLOW_BERRIES_BLOCK_ITEM.get());
                output.accept(CHORUS_FRUIT_BLOCK_ITEM.get());
                output.accept(GOLDEN_CARROT_BLOCK_ITEM.get());
                output.accept(BAKED_POTATO_BLOCK_ITEM.get());
                output.accept(POISONOUS_POTATO_BLOCK_ITEM.get());
                output.accept(BEETROOT_BLOCK_ITEM.get());
                output.accept(BEEF_BLOCK_ITEM.get());
                output.accept(COOKED_BEEF_BLOCK_ITEM.get());
                output.accept(PORKCHOP_BLOCK_ITEM.get());
                output.accept(COOKED_PORKCHOP_BLOCK_ITEM.get());
                output.accept(CHICKEN_BLOCK_ITEM.get());
                output.accept(COOKED_CHICKEN_BLOCK_ITEM.get());
                output.accept(MUTTON_BLOCK_ITEM.get());
                output.accept(COOKED_MUTTON_BLOCK_ITEM.get());
                output.accept(RABBIT_BLOCK_ITEM.get());
                output.accept(COOKED_RABBIT_BLOCK_ITEM.get());
                output.accept(COD_BLOCK_ITEM.get());
                output.accept(COOKED_COD_BLOCK_ITEM.get());
                output.accept(SALMON_BLOCK_ITEM.get());
                output.accept(COOKED_SALMON_BLOCK_ITEM.get());
                output.accept(TROPICAL_FISH_BLOCK_ITEM.get());
                output.accept(PUFFERFISH_BLOCK_ITEM.get());
                output.accept(COOKIE_BLOCK_ITEM.get());
                output.accept(CAKE_BLOCK_ITEM.get());
                output.accept(PUMPKIN_PIE_BLOCK_ITEM.get());
                output.accept(ROTTEN_FLESH_BLOCK_ITEM.get());
                output.accept(SPIDER_EYE_BLOCK_ITEM.get());
                output.accept(MANDARIN_ITEM.get());
                output.accept(MANDARIN_BLOCK_ITEM.get());
                output.accept(ICE_CREAM_ITEM.get());
                output.accept(ICE_CREAM_BLOCK_ITEM.get());
            }).build());

    public fb(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CREATIVE_MODE_TABS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        LOOT_MODIFIER_SERIALIZERS.register(modEventBus);
        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
        }
    }
}
