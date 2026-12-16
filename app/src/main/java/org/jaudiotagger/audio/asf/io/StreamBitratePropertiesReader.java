package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.StreamBitratePropertiesChunk;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class StreamBitratePropertiesReader implements ChunkReader {
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_STREAM_BITRATE_PROPERTIES};
    }

    protected StreamBitratePropertiesReader() {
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
    public Chunk read(GUID r7, InputStream r8, long r9) throws IOException {
        StreamBitratePropertiesChunk r3 = new StreamBitratePropertiesChunk(Utils.readBig64(r8));
        long r4 = Utils.readUINT16(r8);
        int r10 = 0;
    L4:
        if (r10 >= r4) goto L6;
        r3.addBitrateRecord(Utils.readUINT16(r8) & 255, Utils.readUINT32(r8));
        r10 = r10 + 1;
        goto L4
    L6:
        r3.setPosition(r9);
        return r3;
    }
}
