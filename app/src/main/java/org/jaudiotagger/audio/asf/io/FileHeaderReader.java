package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.FileHeader;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class FileHeaderReader implements ChunkReader {
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_FILE};
    }

    protected FileHeaderReader() {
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
    public Chunk read(GUID r17, InputStream r18, long r19) throws IOException {
        BigInteger r3 = Utils.readBig64(r18);
        r18.skip(16);
        BigInteger r4 = Utils.readBig64(r18);
        BigInteger r5 = Utils.readBig64(r18);
        BigInteger r6 = Utils.readBig64(r18);
        BigInteger r7 = Utils.readBig64(r18);
        FileHeader r8 = new FileHeader(r3, r4, r5, r6, Utils.readBig64(r18), Utils.readBig64(r18), r7, Utils.readUINT32(r18), Utils.readUINT32(r18), Utils.readUINT32(r18), Utils.readUINT32(r18));
        r8.setPosition(r19);
        return r8;
    }
}
