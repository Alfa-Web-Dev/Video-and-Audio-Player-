package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
final class StreamNameChunk implements AviChunk {
    public final String name;

    private StreamNameChunk(String r3) {
        this.name = r3;
    }

    public static StreamNameChunk parseFrom(ParsableByteArray r3) {
        return new StreamNameChunk(r3.readString(r3.bytesLeft()));
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return AviExtractor.FOURCC_strn;
    }
}
