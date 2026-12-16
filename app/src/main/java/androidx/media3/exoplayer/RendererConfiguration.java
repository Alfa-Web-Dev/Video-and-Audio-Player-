package androidx.media3.exoplayer;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class RendererConfiguration {
    public static final RendererConfiguration DEFAULT = null;
    public final int offloadModePreferred;
    public final boolean tunneling;

    static {
        DEFAULT = new RendererConfiguration(0, false);
    }

    public RendererConfiguration(boolean r3) {
        this.offloadModePreferred = 0;
        this.tunneling = r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (RendererConfiguration.class != r5.getClass()) goto L15;
        RendererConfiguration r6 = (RendererConfiguration) r5;
        if (this.offloadModePreferred != r6.offloadModePreferred) goto L15;
        if (this.tunneling != r6.tunneling) goto L15;
        return true;
    }

    public int hashCode() {
        return (this.offloadModePreferred << 1) + (this.tunneling ? 1 : 0);
    }

    public RendererConfiguration(int r3, boolean r4) {
        this.offloadModePreferred = r3;
        this.tunneling = r4;
    }
}
