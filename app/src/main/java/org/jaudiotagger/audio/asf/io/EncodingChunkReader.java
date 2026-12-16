package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.EncodingChunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
class EncodingChunkReader implements ChunkReader {
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_ENCODING};
    }

    protected EncodingChunkReader() {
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
        BigInteger r9 = Utils.readBig64(r7);
        EncodingChunk r3 = new EncodingChunk(r9);
        r7.skip(20);
        int r4 = Utils.readUINT16(r7);
        int r5 = 46;
        int r10 = 0;
    L3:
        if (r10 >= r4) goto L5;
        String r11 = Utils.readCharacterSizedString(r7);
        r3.addString(r11);
        r5 = r5 + ((r11.length() * 2) + 4);
        r10 = r10 + 1;
        goto L3
    L5:
        r7.skip(r9.longValue() - ((long) r5));
        r3.setPosition(r8);
        return r3;
    }
}
