package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class CryptoInfo {
    public int clearBlocks;
    public int encryptedBlocks;
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    public byte[] iv;
    public byte[] key;
    public int mode;
    public int[] numBytesOfClearData;
    public int[] numBytesOfEncryptedData;
    public int numSubSamples;
    private final PatternHolderV24 patternHolder;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.decoder.CryptoInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @TargetApi(24)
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

    /* JADX WARN: Multi-variable type inference failed */
    public CryptoInfo() {
        int r3 = Util.SDK_INT;
        PatternHolderV24 r4 = null;
        Object[] r5 = 0;
        if (r3 < 16) goto L5;
        MediaCodec.CryptoInfo r6 = newFrameworkCryptoInfoV16();
    L6:
        this.frameworkCryptoInfo = r6;
        if (r3 < 24) goto L9;
        r4 = new PatternHolderV24(r6, r5 == true ? 1 : 0);
    L9:
        this.patternHolder = r4;
        return;
    L5:
        r6 = null;
        goto L6
    }

    @TargetApi(16)
    private MediaCodec.CryptoInfo newFrameworkCryptoInfoV16() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    private void updateFrameworkCryptoInfoV16() {
        MediaCodec.CryptoInfo r3 = this.frameworkCryptoInfo;
        r3.numSubSamples = this.numSubSamples;
        r3.numBytesOfClearData = this.numBytesOfClearData;
        r3.numBytesOfEncryptedData = this.numBytesOfEncryptedData;
        r3.key = this.key;
        r3.iv = this.iv;
        r3.mode = this.mode;
        if (Util.SDK_INT < 24) goto L6;
        PatternHolderV24.access$100(this.patternHolder, this.encryptedBlocks, this.clearBlocks);
        return;
    }

    @TargetApi(16)
    public MediaCodec.CryptoInfo getFrameworkCryptoInfoV16() {
        return this.frameworkCryptoInfo;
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
        if (Util.SDK_INT < 16) goto L6;
        updateFrameworkCryptoInfoV16();
        return;
    }
}
