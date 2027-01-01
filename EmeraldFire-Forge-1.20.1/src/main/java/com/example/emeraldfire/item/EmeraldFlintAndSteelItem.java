package com.example.emeraldfire.item;

import com.example.emeraldfire.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class EmeraldFlintAndSteelItem extends FlintAndSteelItem {
    public EmeraldFlintAndSteelItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos target = context.getClickedPos().relative(context.getClickedFace());
        BlockState targetState = level.getBlockState(target);

        if (targetState.is(Blocks.BEDROCK)) {
            return InteractionResult.FAIL;
        }

        if (targetState.isAir() || targetState.canBeReplaced()) {
            if (!level.isClientSide) {
                level.setBlock(target, ModBlocks.EMERALD_FIRE.get().defaultBlockState(), 3);
                level.playSound(null, target, SoundEvents.FLINTANDSTEEL_USE,
                        SoundSource.BLOCKS, 1.0F, 0.8F);
                if (context.getPlayer() != null) {
                    context.getItemInHand().hurtAndBreak(1, context.getPlayer(),
                            player -> player.broadcastBreakEvent(context.getHand()));
                }
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return InteractionResult.FAIL;
    }
}
