package com.thefokysnik.bronzecrafting;

import com.hypixel.hytale.builtin.crafting.component.BenchBlock;
import com.hypixel.hytale.builtin.crafting.component.ProcessingBenchBlock;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.server.core.modules.block.BlockModule;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import javax.annotation.Nonnull;

public class AutoIgnitionSystem extends EntityTickingSystem<ChunkStore> {
    
    private final ComponentType<ChunkStore, ProcessingBenchBlock> benchComponentType;
    private final ComponentType<ChunkStore, BenchBlock> benchBlockType;
    private final ComponentType<ChunkStore, BlockModule.BlockStateInfo> stateInfoType;

    public AutoIgnitionSystem(
            ComponentType<ChunkStore, ProcessingBenchBlock> benchComponentType,
            ComponentType<ChunkStore, BenchBlock> benchBlockType,
            ComponentType<ChunkStore, BlockModule.BlockStateInfo> stateInfoType) {
        this.benchComponentType = benchComponentType;
        this.benchBlockType = benchBlockType;
        this.stateInfoType = stateInfoType;
    }

    @Override
    public void tick(float dt, int entityIndex, ArchetypeChunk<ChunkStore> archetypeChunk, 
                     @Nonnull Store<ChunkStore> store, @Nonnull CommandBuffer<ChunkStore> commandBuffer) {
        
        ProcessingBenchBlock bench = archetypeChunk.getComponent(entityIndex, this.benchComponentType);
        
        if (bench == null || bench.isActive()) {
            return;
        }
        
        if (bench.getRecipe() != null) {
            BenchBlock benchBlock = archetypeChunk.getComponent(entityIndex, this.benchBlockType);
            BlockModule.BlockStateInfo stateInfo = archetypeChunk.getComponent(entityIndex, this.stateInfoType);
            if (benchBlock != null && stateInfo != null) {
                bench.setActive(true, benchBlock, stateInfo);
            }
        }
    }

    @Override
    public Query<ChunkStore> getQuery() {
        return this.benchComponentType;
    }

    @Override
    public boolean isParallel(int archetypeChunkSize, int taskCount) {
        return false;
    }
}
