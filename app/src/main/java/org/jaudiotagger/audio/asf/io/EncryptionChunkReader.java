package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.EncryptionChunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
class EncryptionChunkReader implements ChunkReader {
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_CONTENT_ENCRYPTION};
    }

    protected EncryptionChunkReader() {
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
    public Chunk read(GUID r8, InputStream r9, long r10) throws IOException {
        EncryptionChunk r3 = new EncryptionChunk(Utils.readBig64(r9));
        int r11 = (int) Utils.readUINT32(r9);
        byte[] r4 = new byte[r11 + 1];
        r9.read(r4, 0, r11);
        r4[r11] = 0;
        int r12 = (int) Utils.readUINT32(r9);
        byte[] r5 = new byte[r12 + 1];
        r9.read(r5, 0, r12);
        r5[r12] = 0;
        int r13 = (int) Utils.readUINT32(r9);
        byte[] r6 = new byte[r13 + 1];
        r9.read(r6, 0, r13);
        r6[r13] = 0;
        int r14 = (int) Utils.readUINT32(r9);
        byte[] r7 = new byte[r14 + 1];
        r9.read(r7, 0, r14);
        r7[r14] = 0;
        r3.setSecretData(new String(r4));
        r3.setProtectionType(new String(r5));
        r3.setKeyID(new String(r6));
        r3.setLicenseURL(new String(r7));
        r3.setPosition(r10);
        return r3;
    }
}
