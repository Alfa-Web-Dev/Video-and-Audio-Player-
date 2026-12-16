package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DiscardingTrackOutput implements TrackOutput {
    private final byte[] readBuffer;

    public DiscardingTrackOutput() {
        this.readBuffer = new byte[4096];
    }

    @Override // androidx.media3.extractor.TrackOutput
    public void format(Format r3) {
    }

    @Override // androidx.media3.extractor.TrackOutput
    public int sampleData(DataReader r3, int r4, boolean r5, int r6) throws IOException {
        int r7 = Math.min(this.readBuffer.length, r4);
        int r8 = r3.read(this.readBuffer, 0, r7);
        if (r8 != (-1)) goto L8;
        if (r5 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        return r8;
    }

    @Override // androidx.media3.extractor.TrackOutput
    public void sampleMetadata(long r3, int r4, int r5, int r6, @Nullable TrackOutput.CryptoData r7) {
    }

    @Override // androidx.media3.extractor.TrackOutput
    public void sampleData(ParsableByteArray r3, int r4, int r5) {
        r3.skipBytes(r4);
    }
}
