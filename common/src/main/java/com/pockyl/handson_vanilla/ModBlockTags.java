package com.pockyl.handson_vanilla;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModBlockTags {
    public static final TagKey<Block> BOOKSHELVES = create("bookshelves");
    public static final TagKey<Block> COMPOSTERS = create("composters");
    public static final TagKey<Block> JUKEBOX_NOTEBLOCKS = create("jukeboxnoteblocks");
    public static final TagKey<Block> LECTERNS = create("lecterns");
    public static final TagKey<Block> BEEHIVES = create("beehives");
    public static final TagKey<Block> CHESTS = create("chests");
    public static final TagKey<Block> CRAFTING_TABLES = create("crafting_tables");
    public static final TagKey<Block> CARTOGRAPHY_TABLES = create("cartography_tables");
    public static final TagKey<Block> FLETCHING_TABLES = create("fletching_tables");
    public static final TagKey<Block> SMITHING_TABLES = create("smithing_tables");
    public static final TagKey<Block> GRINDSTONES = create("grindstones");
    public static final TagKey<Block> LOOMS = create("looms");

    private ModBlockTags() {
    }

    private static TagKey<Block> create(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
