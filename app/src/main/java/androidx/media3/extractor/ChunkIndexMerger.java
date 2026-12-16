package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ChunkIndexMerger {
    private final Map<Long, ChunkIndex> chunkMap;

    public ChunkIndexMerger() {
        this.chunkMap = new LinkedHashMap();
    }

    public void add(ChunkIndex r6) {
        long[] r3 = r6.timesUs;
        if (r3.length > 0) goto L5;
        return;
    L5:
        if (this.chunkMap.containsKey(Long.valueOf(r3[0])) == true) goto L9;
        this.chunkMap.put(Long.valueOf(r6.timesUs[0]), r6);
        return;
    }

    public void clear() {
        this.chunkMap.clear();
    }

    public ChunkIndex merge() {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        Iterator<ChunkIndex> r7 = this.chunkMap.values().iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        ChunkIndex r8 = r7.next();
        r3.add(r8.sizes);
        r4.add(r8.offsets);
        r5.add(r8.durationsUs);
        r6.add(r8.timesUs);
        goto L4
    L7:
        return new ChunkIndex(Ints.f((int[][]) r3.toArray(new int[r3.size()][])), Longs.e((long[][]) r4.toArray(new long[r4.size()][])), Longs.e((long[][]) r5.toArray(new long[r5.size()][])), Longs.e((long[][]) r6.toArray(new long[r6.size()][])));
    }

    public int size() {
        return this.chunkMap.size();
    }
}
