package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.TrackOutput;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TrackEncryptionBox {
    private static final String TAG = "TrackEncryptionBox";
    public final TrackOutput.CryptoData cryptoData;

    @Nullable
    public final byte[] defaultInitializationVector;
    public final boolean isEncrypted;
    public final int perSampleIvSize;

    @Nullable
    public final String schemeType;

    public TrackEncryptionBox(boolean r4, @Nullable String r5, int r6, byte[] r7, int r8, int r9, @Nullable byte[] r10) {
        boolean r3 = false;
        if (r6 != 0) goto L5;
        boolean r11 = true;
    L6:
        if (r10 != null) goto L8;
        r3 = true;
    L8:
        Preconditions.d(r3 ^ r11);
        this.isEncrypted = r4;
        this.schemeType = r5;
        this.perSampleIvSize = r6;
        this.defaultInitializationVector = r10;
        this.cryptoData = new TrackOutput.CryptoData(schemeToCryptoMode(r5), r7, r8, r9);
        return;
    L5:
        r11 = false;
        goto L6
    }

    private static int schemeToCryptoMode(@Nullable String r4) {
        if (r4 != null) goto L5;
        return 1;
    L5:
        byte r3 = -1;
        switch(r4.hashCode()) {
            case 3046605: goto L21;
            case 3046671: goto L17;
            case 3049879: goto L13;
            case 3049895: goto L9;
            default: goto L24;
        };
    L24:
        switch(r3) {
            case 0: goto L27;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L26;
            default: goto L25;
        };
    L25:
        Log.w(TAG, "Unsupported protection scheme type '" + r4 + "'. Assuming AES-CTR crypto mode.");
    L26:
        return 1;
    L27:
        return 2;
    L9:
        if (r4.equals("cens") == false) goto L24;
        r3 = 3;
        goto L24
    L13:
        if (r4.equals("cenc") == false) goto L24;
        r3 = 2;
        goto L24
    L17:
        if (r4.equals("cbcs") == false) goto L24;
        r3 = 1;
        goto L24
    L21:
        if (r4.equals("cbc1") == false) goto L24;
        r3 = 0;
        goto L24
    }
}
