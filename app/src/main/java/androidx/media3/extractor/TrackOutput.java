package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface TrackOutput {
    public static final int SAMPLE_DATA_PART_ENCRYPTION = 1;
    public static final int SAMPLE_DATA_PART_MAIN = 0;
    public static final int SAMPLE_DATA_PART_SUPPLEMENTAL = 2;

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

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SampleDataPart {
    }

    default void durationUs(long r3) {
    }

    void format(Format r3);

    default int sampleData(DataReader r3, int r4, boolean r5) throws IOException {
        return sampleData(r3, r4, r5, 0);
    }

    int sampleData(DataReader r3, int r4, boolean r5, int r6) throws IOException;

    void sampleData(ParsableByteArray r3, int r4, int r5);

    void sampleMetadata(long r3, int r4, int r5, int r6, @Nullable CryptoData r7);

    default void sampleData(ParsableByteArray r3, int r4) {
        sampleData(r3, r4, 0);
    }
}
