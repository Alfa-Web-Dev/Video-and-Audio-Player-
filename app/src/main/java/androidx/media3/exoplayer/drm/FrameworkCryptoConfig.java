package androidx.media3.exoplayer.drm;

import android.os.Build;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoConfig;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FrameworkCryptoConfig implements CryptoConfig {
    public static final boolean WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC = false;

    @Deprecated
    public final boolean forceAllowInsecureDecoderComponents;
    public final byte[] sessionId;
    public final UUID uuid;

    static {
        if ("Amazon".equals(Build.MANUFACTURER) == false) goto L9;
        String r3 = Build.MODEL;
        if ("AFTM".equals(r3) == false) goto L7;
    L8:
        boolean r4 = true;
    L10:
        WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC = r4;
        return;
    L7:
        if ("AFTB".equals(r3) == true) goto L8;
    L9:
        r4 = false;
        goto L10
    }

    public FrameworkCryptoConfig(UUID r3, byte[] r4) {
        this(r3, r4, false);
    }

    @Deprecated
    public FrameworkCryptoConfig(UUID r3, byte[] r4, boolean r5) {
        this.uuid = r3;
        this.sessionId = r4;
        this.forceAllowInsecureDecoderComponents = r5;
    }
}
