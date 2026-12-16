package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
final class ChunkHeaderReader implements ChunkReader {
    private static final GUID[] APPLYING = null;
    private static final ChunkHeaderReader INSTANCE = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_UNSPECIFIED};
        INSTANCE = new ChunkHeaderReader();
    }

    private ChunkHeaderReader() {
    }

    public static ChunkHeaderReader getInstance() {
        return INSTANCE;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public boolean canFail() {
        return false;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public GUID[] getApplyingIds() {
        return (GUID[]) APPLYING.clone();
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public Chunk read(GUID r6, InputStream r7, long r8) throws IOException {
        BigInteger r3 = Utils.readBig64(r7);
        r7.skip(r3.longValue() - 24);
        return new Chunk(r6, r8, r3);
    }
}
