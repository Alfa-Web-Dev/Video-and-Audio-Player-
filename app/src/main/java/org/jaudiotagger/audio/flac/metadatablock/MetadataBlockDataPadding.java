package org.jaudiotagger.audio.flac.metadatablock;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBlockDataPadding implements MetadataBlockData {
    private int length;

    public MetadataBlockDataPadding(int r3) {
        this.length = r3;
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public ByteBuffer getBytes() {
        return ByteBuffer.allocate(this.length);
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public int getLength() {
        return this.length;
    }
}
