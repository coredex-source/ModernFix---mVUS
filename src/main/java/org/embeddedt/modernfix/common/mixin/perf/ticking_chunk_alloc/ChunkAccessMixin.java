package org.embeddedt.modernfix.common.mixin.perf.ticking_chunk_alloc;

import net.minecraft.world.level.chunk.ChunkAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Collections;
import java.util.Map;

@Mixin(value = ChunkAccess.class, priority = 800)
public class ChunkAccessMixin {
    //? if <26.3 {
    @Shadow @Final private Map<?, ?> structuresRefences;
    //?} elif >=26.3 {
    /*@Shadow @Final private Map<?, ?> structureReferences;
    *///?}
    private Map<?, ?> mfix$structureRefsView;

    /**
     * @author embeddedt
     * @reason Cache returned map view to avoid allocations, return empty map when possible
     * so that iterator() calls don't allocate
     * <p></p>
     * Note: technically, this introduces an API change, as the return value may no longer be a live view
     * of the structure references of the chunk. It's unlikely this will affect anything in practice.
     */
    @Overwrite
    public Map<?, ?> getAllReferences() {
        //? if <26.3 {
        if(this.structuresRefences.isEmpty()) {
        //?} elif >=26.3 {
        /*if(this.structureReferences.isEmpty()) {
        *///?}
            return Collections.emptyMap();
        }
        Map<?, ?> view = this.mfix$structureRefsView;
        if(view == null) {
            //? if <26.3 {
            this.mfix$structureRefsView = view = Collections.unmodifiableMap(this.structuresRefences);
            //?} elif >=26.3 {
            /*this.mfix$structureRefsView = view = Collections.unmodifiableMap(this.structureReferences);
            *///?}
        }
        return view;
    }
}
