package androidx.media3.decoder;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CryptoInfo {
    public int clearBlocks;
    public int encryptedBlocks;
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;

    @Nullable
    public byte[] iv;

    @Nullable
    public byte[] key;
    public int mode;

    @Nullable
    public int[] numBytesOfClearData;

    @Nullable
    public int[] numBytesOfEncryptedData;
    public int numSubSamples;

    @Nullable
    private final PatternHolderV24 patternHolder;

    /* JADX INFO: renamed from: androidx.media3.decoder.CryptoInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @RequiresApi(24)
    private static final class PatternHolderV24 {
        private final MediaCodec.CryptoInfo frameworkCryptoInfo;
        private final MediaCodec.CryptoInfo.Pattern pattern;

        /* synthetic */ PatternHolderV24(MediaCodec.CryptoInfo r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ void access$100(PatternHolderV24 r3, int r4, int r5) {
            r3.set(r4, r5);
        }

        private void set(int r3, int r4) {
            this.pattern.set(r3, r4);
            this.frameworkCryptoInfo.setPattern(this.pattern);
        }

        private PatternHolderV24(MediaCodec.CryptoInfo r3) {
            this.frameworkCryptoInfo = r3;
            this.pattern = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public CryptoInfo() {
        MediaCodec.CryptoInfo r3 = new MediaCodec.CryptoInfo();
        this.frameworkCryptoInfo = r3;
        this.patternHolder = new PatternHolderV24(r3, null);
    }

    public MediaCodec.CryptoInfo getFrameworkCryptoInfo() {
        return this.frameworkCryptoInfo;
    }

    public void increaseClearDataFirstSubSampleBy(int r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        if (this.numBytesOfClearData != null) goto L7;
        int[] r3 = new int[1];
        this.numBytesOfClearData = r3;
        this.frameworkCryptoInfo.numBytesOfClearData = r3;
    L7:
        int[] r5 = this.numBytesOfClearData;
        r5[0] = r5[0] + r4;
    }

    public void set(int r3, int[] r4, int[] r5, byte[] r6, byte[] r7, int r8, int r9, int r10) {
        this.numSubSamples = r3;
        this.numBytesOfClearData = r4;
        this.numBytesOfEncryptedData = r5;
        this.key = r6;
        this.iv = r7;
        this.mode = r8;
        this.encryptedBlocks = r9;
        this.clearBlocks = r10;
        MediaCodec.CryptoInfo r11 = this.frameworkCryptoInfo;
        r11.numSubSamples = r3;
        r11.numBytesOfClearData = r4;
        r11.numBytesOfEncryptedData = r5;
        r11.key = r6;
        r11.iv = r7;
        r11.mode = r8;
        PatternHolderV24.access$100((PatternHolderV24) Preconditions.t(this.patternHolder), r9, r10);
    }
}
