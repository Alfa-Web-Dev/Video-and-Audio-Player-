package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
final class AviMainHeaderChunk implements AviChunk {
    private static final int AVIF_HAS_INDEX = 16;
    public final int flags;
    public final int frameDurationUs;
    public final int streams;
    public final int totalFrames;

    private AviMainHeaderChunk(int r3, int r4, int r5, int r6) {
        this.frameDurationUs = r3;
        this.flags = r4;
        this.totalFrames = r5;
        this.streams = r6;
    }

    public static AviMainHeaderChunk parseFrom(ParsableByteArray r5) {
        int r3 = r5.readLittleEndianInt();
        r5.skipBytes(8);
        int r4 = r5.readLittleEndianInt();
        int r6 = r5.readLittleEndianInt();
        r5.skipBytes(4);
        int r7 = r5.readLittleEndianInt();
        r5.skipBytes(12);
        return new AviMainHeaderChunk(r3, r4, r6, r7);
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return AviExtractor.FOURCC_avih;
    }

    public boolean hasIndex() {
        if ((this.flags & 16) != 16) goto L6;
        return true;
    L6:
        return false;
    }
}
