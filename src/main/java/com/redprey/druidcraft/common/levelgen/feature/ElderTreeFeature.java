package com.redprey.druidcraft.common.levelgen.feature;

import com.mojang.serialization.Codec;
import com.redprey.druidcraft.core.registry.DruidBlocks;
import com.teamabnormals.blueprint.common.block.wood.LogBlock;
import com.teamabnormals.blueprint.common.levelgen.feature.BlueprintTreeFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;

public class ElderTreeFeature extends BlueprintTreeFeature {

    public ElderTreeFeature(Codec<TreeConfiguration> config) {
        super(config);
    }

    @Override
    public BlockState getSapling() {
        return DruidBlocks.ELDER_SAPLING.get().defaultBlockState();
    }

    @Override
    public void doPlace(FeaturePlaceContext<TreeConfiguration> featurePlaceContext) {
        RandomSource random = featurePlaceContext.random();
        BlockPos origin = featurePlaceContext.origin();
        TreeConfiguration config = featurePlaceContext.config();
        int trunkHeight = config.trunkPlacer.getTreeHeight(random);


        // el siguente ciclo "for" es para generar el tronco del arbol "linea vertical"
        for (int y = 0; y < trunkHeight; y++) {
            this.addLog(origin.above(y));
        } // es importante tener siempre esta parte

        // agregamos troncos de forma horizontal desde el suelo
        Direction.Plane.HORIZONTAL.stream().forEach(direction -> {
            BlockPos stumpPos = origin.relative(direction);
            if (random.nextInt(2) != 0 && isGrassOrDirt(featurePlaceContext.level(), stumpPos.below())) {// agrega troncos desde el suelo
                this.addLog(stumpPos); // agrega el tronco
                //this.addAxisLog(stumpPos, Direction.Axis.Z, config, random); // agrega troncos con axis z
                //this.addSpecialLog(stumpPos, config.trunkProvider.getState(random, stumpPos).setValue(LogBlock.AXIS, direction.getAxis())); // agrega troncos con direcciones cardinales

                /*if (random.nextInt(2) == 0) {
                    this.addLog(stumpPos.above()); // agrega tronco arriba
                }*/
            }
        });

        Direction.Plane.HORIZONTAL.stream().forEach(direction -> {
            BlockPos newPos = this.createElderBranch(origin.above(trunkHeight - random.nextInt(2)), direction, random);
            for (int i = 0; i < 5; ++i) {
                this.createElderLeaves(newPos.above().below(i));
            }
        });
    }

    private void createElderLeaves(BlockPos pos) {
        int leafSize = 1;
        for (int i = -leafSize; i <= leafSize; i++) {
            for (int j = -leafSize; j <= leafSize; j++) {
                for (int k = -leafSize; k <= leafSize; k++) {
                    this.addFoliage(pos.offset(i, j, k));
                }
            }
        }

        for (Direction direction : Direction.values()) {
            BlockPos offsetPos = pos.relative(direction, 2);
            this.addFoliage(offsetPos);
            for (Direction sideDirection : Direction.values()) {
                if (sideDirection.getAxis() != direction.getAxis()) {
                    this.addFoliage(offsetPos.relative(sideDirection));
                }
            }
        }
    }

    private BlockPos createElderBranch(BlockPos pos, Direction direction, RandomSource random) {
        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos(pos.getX(), pos.getY(), pos.getZ());

        int length = 1 + random.nextInt(2);
        for (int i = 0; i < length; i++) {
            this.addLog(mutablePos.relative(direction));
            if (random.nextInt(2) != 0) {
                mutablePos.set(mutablePos.above());
            }

            mutablePos.set(mutablePos.relative(direction, random.nextInt(2)));
        }

        for (int i = 0; i < 2; i++) {
            this.addLog(mutablePos.relative(direction));
            mutablePos.set(mutablePos.above());
        }

        return mutablePos.relative(direction);
    }

}
