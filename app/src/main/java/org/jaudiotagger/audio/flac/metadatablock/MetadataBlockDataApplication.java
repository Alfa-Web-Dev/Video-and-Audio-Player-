package org.jaudiotagger.audio.flac.metadatablock;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBlockDataApplication implements MetadataBlockData {
    private ByteBuffer data;

    public MetadataBlockDataApplication(MetadataBlockHeader r3, FileChannel r4) throws IOException {
        ByteBuffer r5 = ByteBuffer.allocate(r3.getDataLength());
        this.data = r5;
        r4.read(r5);
        this.data.flip();
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public ByteBuffer getBytes() {
        return this.data;
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public int getLength() {
        return this.data.limit();
    }
}
