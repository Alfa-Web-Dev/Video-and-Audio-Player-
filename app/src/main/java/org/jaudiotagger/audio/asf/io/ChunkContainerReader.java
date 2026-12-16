package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ChunkContainer;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
abstract class ChunkContainerReader<ChunkType extends ChunkContainer> implements ChunkReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected static final Logger LOGGER = null;
    public static final int READ_LIMIT = 8192;
    protected final boolean eachChunkOnce;
    protected boolean hasFailingReaders;
    protected final Map<GUID, ChunkReader> readerMap;

    static {
        LOGGER = Logger.getLogger("org.jaudiotabgger.audio");
    }

    protected ChunkContainerReader(List<Class<? extends ChunkReader>> r3, boolean r4) {
        this.hasFailingReaders = false;
        this.readerMap = new HashMap();
        this.eachChunkOnce = r4;
        Iterator<Class<? extends ChunkReader>> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        register((Class) r5.next());
        goto L4
    }

    private <T extends ChunkReader> void register(Class<T> r6) {
        T r7 = r6.newInstance();     // Catch: IllegalAccessException -> L6 InstantiationException -> L8
        GUID[] r3 = r7.getApplyingIds();     // Catch: IllegalAccessException -> L6 InstantiationException -> L8
        int r4 = r3.length;     // Catch: IllegalAccessException -> L6 InstantiationException -> L8
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L17;
        GUID r8 = r3[r5];     // Catch: IllegalAccessException -> L6 InstantiationException -> L8
        this.readerMap.put(r8, r7);     // Catch: IllegalAccessException -> L6 InstantiationException -> L8
        r5 = r5 + 1;
        goto L3
    L17:
        return;
    L6:
        e = move-exception;
        LOGGER.severe(e.getMessage());
        return;
    L8:
        e = move-exception;
        LOGGER.severe(e.getMessage());
    }

    protected void checkStream(InputStream r3) throws IllegalArgumentException {
        if (this.hasFailingReaders == true) goto L5;
        return;
    L5:
        if (r3.markSupported() == false) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Stream has to support mark/reset.");
    }

    protected abstract ChunkType createContainer(long r3, BigInteger r4, InputStream r5) throws IOException;

    protected ChunkReader getReader(GUID r3) {
        return this.readerMap.get(r3);
    }

    protected boolean isReaderAvailable(GUID r3) {
        return this.readerMap.containsKey(r3);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public /* bridge */ /* synthetic */ Chunk read(GUID r3, InputStream r4, long r5) throws IOException {
        return read(r3, r4, r5);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public ChunkType read(GUID r5, InputStream r6, long r7) throws IOException, IllegalArgumentException {
        checkStream(r6);
        CountingInputStream r3 = new CountingInputStream(r6);
        if (Arrays.asList(getApplyingIds()).contains(r5) == false) goto L30;
        ChunkType r8 = (ChunkType) createContainer(r7, Utils.readBig64(r3), r3);
        long r9 = (r7 + r3.getReadCount()) + 16;
        HashSet r10 = new HashSet();
    L6:
        if (r9 >= r8.getChunkEnd()) goto L28;
        GUID r4 = Utils.readGUID(r3);
        if (this.eachChunkOnce == true) goto L10;
    L14:
        boolean r11 = false;
    L15:
        if (r11 == false) goto L17;
    L22:
        Chunk r12 = ChunkHeaderReader.getInstance().read(r4, r3, r9);
    L23:
        if (r12 == null) goto L24;
        if (r11 == true) goto L27;
        r8.addChunk(r12);
    L27:
        r9 = r12.getChunkEnd();
        goto L6
    L24:
        r3.reset();
        goto L6
    L17:
        if (isReaderAvailable(r4) == false) goto L22;
        if (getReader(r4).canFail() == false) goto L21;
        r3.mark(8192);
    L21:
        r12 = getReader(r4).read(r4, r3, r9);
        goto L23
    L10:
        if (isReaderAvailable(r4) == true) goto L12;
    L13:
        r11 = true;
        goto L15
    L12:
        if (r10.add(r4) == true) goto L14;
    L28:
        return r8;
    L30:
        throw new IllegalArgumentException("provided GUID is not supported by this reader.");
    }
}
