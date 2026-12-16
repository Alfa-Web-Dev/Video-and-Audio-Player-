package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jaudiotagger.audio.asf.util.ChunkPositionComparator;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkContainer extends Chunk {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Set<GUID> MULTI_CHUNKS = null;
    private final Map<GUID, List<Chunk>> chunkTable;

    static {
        HashSet r3 = new HashSet();
        MULTI_CHUNKS = r3;
        r3.add(GUID.GUID_STREAM);
    }

    public ChunkContainer(GUID r3, long r4, BigInteger r5) {
        super(r3, r4, r5);
        this.chunkTable = new Hashtable();
    }

    protected static boolean chunkstartsUnique(ChunkContainer r4) {
        HashSet r3 = new HashSet();
        Iterator<Chunk> r5 = r4.getChunks().iterator();
        boolean r6 = true;
    L4:
        if (r5.hasNext() == false) goto L6;
        r6 = r6 & r3.add(Long.valueOf(r5.next().getPosition()));
        goto L4
    L6:
        return r6;
    }

    public void addChunk(Chunk r4) {
        List<Chunk> r3 = assertChunkList(r4.getGuid());
        if (r3.isEmpty() == false) goto L5;
    L9:
        r3.add(r4);
        return;
    L5:
        if (MULTI_CHUNKS.contains(r4.getGuid()) == true) goto L9;
        throw new IllegalArgumentException("The GUID of the given chunk indicates, that there is no more instance allowed.");
    }

    protected List<Chunk> assertChunkList(GUID r3) {
        List<Chunk> r4 = this.chunkTable.get(r3);
        if (r4 != null) goto L6;
        ArrayList r5 = new ArrayList();
        this.chunkTable.put(r3, r5);
        return r5;
    L6:
        return r4;
    }

    public Collection<Chunk> getChunks() {
        ArrayList r3 = new ArrayList();
        Iterator<List<Chunk>> r4 = this.chunkTable.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.addAll(r4.next());
        goto L4
    L6:
        return r3;
    }

    protected Chunk getFirst(GUID r3, Class<? extends Chunk> r4) {
        List<Chunk> r5 = this.chunkTable.get(r3);
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r5.isEmpty() == true) goto L11;
        Chunk r6 = r5.get(0);
        if (r4.isAssignableFrom(r6.getClass()) == false) goto L12;
        return r6;
    L12:
        return null;
    L11:
        return null;
    }

    public boolean hasChunkByGUID(GUID r3) {
        return this.chunkTable.containsKey(r3);
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r3) {
        return prettyPrint(r3, "");
    }

    public String prettyPrint(String r5, String r6) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r5));
        r3.append(r6);
        r3.append(r5);
        r3.append("  |");
        r3.append(Utils.LINE_SEPARATOR);
        ArrayList r4 = new ArrayList(getChunks());
        Collections.sort(r4, new ChunkPositionComparator());
        Iterator r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        r3.append(((Chunk) r7.next()).prettyPrint(r5 + "  |"));
        r3.append(r5);
        r3.append("  |");
        r3.append(Utils.LINE_SEPARATOR);
        goto L4
    L7:
        return r3.toString();
    }
}
