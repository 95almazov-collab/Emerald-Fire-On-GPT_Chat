package com.example.emeraldfire.world;

import com.example.emeraldfire.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class EmeraldFireBlock extends Block {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_15;
    private static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 14, 14);

    public EmeraldFireBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moving) {
        if (!level.isClientSide && !oldState.is(this)) {
            level.scheduleTick(pos, this, 8);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = state.getValue(AGE);
        if (age >= 11) {
            level.removeBlock(pos, false);
            return;
        }

        level.setBlock(pos, state.setValue(AGE, age + 1), 2);

        for (Direction direction : Direction.values()) {
            BlockPos next = pos.relative(direction);
            BlockState nextState = level.getBlockState(next);

            // Bedrock is indestructible and also cannot be replaced by emerald fire.
            if (nextState.is(Blocks.BEDROCK) || nextState.is(ModBlocks.EMERALD_FIRE.get())) {
                continue;
            }

            if (nextState.isAir() || nextState.canBeReplaced()) {
                if (random.nextInt(100) < 24) {
                    level.setBlock(next, defaultBlockState(), 3);
                }
            } else if (random.nextInt(100) < 38) {
                // Destroy any ordinary block (including obsidian), without drops, then ignite its space.
                if (level.destroyBlock(next, false)) {
                    level.setBlock(next, defaultBlockState(), 3);
                }
            }
        }

        level.scheduleTick(pos, this, 8 + random.nextInt(7));
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        double x = pos.getX() + 0.2 + random.nextDouble() * 0.6;
        double y = pos.getY() + 0.2 + random.nextDouble() * 0.6;
        double z = pos.getZ() + 0.2 + random.nextDouble() * 0.6;
        level.addParticle(ParticleTypes.WITCH, x, y, z, 0.0, 0.025, 0.0);
        if (random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.HAPPY_VILLAGER, x, y, z, 0.0, 0.01, 0.0);
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level,
                               BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, net.minecraft.world.level.BlockGetter level,
                                          BlockPos pos) {
        return true;
    }
}
