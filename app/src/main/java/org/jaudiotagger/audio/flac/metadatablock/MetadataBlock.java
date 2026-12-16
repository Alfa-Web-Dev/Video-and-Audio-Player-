package org.jaudiotagger.audio.flac.metadatablock;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBlock {
    private MetadataBlockData mbd;
    private MetadataBlockHeader mbh;

    public MetadataBlock(MetadataBlockHeader r3, MetadataBlockData r4) {
        this.mbh = r3;
        this.mbd = r4;
    }

    public MetadataBlockData getData() {
        return this.mbd;
    }

    public MetadataBlockHeader getHeader() {
        return this.mbh;
    }

    public int getLength() {
        return this.mbh.getDataLength() + 4;
    }
}
