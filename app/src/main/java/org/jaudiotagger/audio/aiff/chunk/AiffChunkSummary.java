package org.jaudiotagger.audio.aiff.chunk;

import java.util.Iterator;
import org.jaudiotagger.audio.iff.ChunkSummary;
import org.jaudiotagger.tag.aiff.AiffTag;

/* JADX INFO: loaded from: classes7.dex */
public class AiffChunkSummary {
    public AiffChunkSummary() {
    }

    public static ChunkSummary getChunkBeforeStartingMetadataTag(AiffTag r5) {
        int r3 = 0;
    L4:
        if (r3 >= r5.getChunkSummaryList().size()) goto L10;
        if (r5.getChunkSummaryList().get(r3).getFileStartLocation() == r5.getStartLocationInFileOfId3Chunk()) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r5.getChunkSummaryList().get(r3 - 1);
    L10:
        return null;
    }

    public static boolean isOnlyMetadataTagsAfterStartingMetadataTag(AiffTag r9) {
        Iterator<ChunkSummary> r3 = r9.getChunkSummaryList().iterator();
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L13;
        ChunkSummary r5 = r3.next();
        if (r4 == true) goto L8;
        if (r5.getFileStartLocation() != r9.getStartLocationInFileOfId3Chunk()) goto L4;
        r4 = true;
        goto L4
    L8:
        if (r5.getChunkId().equals(AiffChunkType.TAG.getCode()) == true) goto L4;
        return false;
    L13:
        if (r4 != true) goto L15;
        return true;
    L15:
        return false;
    }
}
