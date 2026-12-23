package de.legoshi.parkourcalc.fabric.mixin;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(BlockItem.class)
public interface BlockItemAccessor {

    @Invoker("getPlacementState")
    @Nullable BlockState pkc$getPlacementState(BlockPlaceContext context);

    @Invoker("canPlace")
    boolean pkc$canPlace(BlockPlaceContext context, BlockState state);
}
