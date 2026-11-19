package io.github.flemmli97.improvedmobs.mixinhelper;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public interface NodeEvaluatorExtension {

    boolean improvedMobs$canBreakBlocks();

    @Nullable
    default ResourceLocation improvedMobs$pathTypeOf(BlockPos pos, ResourceLocation... only) {
        return null;
    }
}
