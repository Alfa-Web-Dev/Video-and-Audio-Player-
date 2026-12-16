package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public interface TrackOutput {

    public static final class CryptoData {
        public final int clearBlocks;
        public final int cryptoMode;
        public final int encryptedBlocks;
        public final byte[] encryptionKey;

        public CryptoData(int r3, byte[] r4, int r5, int r6) {
            this.cryptoMode = r3;
            this.encryptionKey = r4;
            this.encryptedBlocks = r5;
            this.clearBlocks = r6;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L19:
            return false;
        L8:
            if (CryptoData.class != r5.getClass()) goto L19;
            CryptoData r6 = (CryptoData) r5;
            if (this.cryptoMode != r6.cryptoMode) goto L19;
            if (this.encryptedBlocks != r6.encryptedBlocks) goto L19;
            if (this.clearBlocks != r6.clearBlocks) goto L19;
            if (Arrays.equals(this.encryptionKey, r6.encryptionKey) == false) goto L19;
            return true;
        }

        public int hashCode() {
            return (((((this.cryptoMode * 31) + Arrays.hashCode(this.encryptionKey)) * 31) + this.encryptedBlocks) * 31) + this.clearBlocks;
        }
    }

    void format(Format r3);

    int sampleData(ExtractorInput r3, int r4, boolean r5) throws IOException, InterruptedException;

    void sampleData(ParsableByteArray r3, int r4);

    void sampleMetadata(long r3, int r4, int r5, int r6, CryptoData r7);
}
