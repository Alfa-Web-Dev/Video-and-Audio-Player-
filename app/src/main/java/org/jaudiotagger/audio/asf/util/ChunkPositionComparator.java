package org.jaudiotagger.audio.asf.util;

import java.io.Serializable;
import java.util.Comparator;
import org.jaudiotagger.audio.asf.data.Chunk;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkPositionComparator implements Comparator<Chunk>, Serializable {
    private static final long serialVersionUID = -6337108235272376289L;

    public ChunkPositionComparator() {
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Chunk r3, Chunk r4) {
        return compare2(r3, r4);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Chunk r3, Chunk r4) {
        return Long.valueOf(r3.getPosition()).compareTo(Long.valueOf(r4.getPosition()));
    }
}
