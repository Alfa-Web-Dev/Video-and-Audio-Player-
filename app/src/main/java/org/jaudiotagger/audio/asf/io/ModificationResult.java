package org.jaudiotagger.audio.asf.io;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.data.GUID;

/* JADX INFO: loaded from: classes7.dex */
final class ModificationResult {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long byteDifference;
    private final int chunkDifference;
    private final Set<GUID> occuredGUIDs;

    static {
    }

    public ModificationResult(int r3, long r4, GUID... r5) {
        HashSet r6 = new HashSet();
        this.occuredGUIDs = r6;
        this.chunkDifference = r3;
        this.byteDifference = r4;
        r6.addAll(Arrays.asList(r5));
    }

    public long getByteDifference() {
        return this.byteDifference;
    }

    public int getChunkCountDifference() {
        return this.chunkDifference;
    }

    public Set<GUID> getOccuredGUIDs() {
        return new HashSet(this.occuredGUIDs);
    }

    public ModificationResult(int r3, long r4, Set<GUID> r5) {
        HashSet r6 = new HashSet();
        this.occuredGUIDs = r6;
        this.chunkDifference = r3;
        this.byteDifference = r4;
        r6.addAll(r5);
    }
}
