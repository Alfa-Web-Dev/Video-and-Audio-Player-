package androidx.media3.common;

import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface VideoCompositorSettings {
    public static final VideoCompositorSettings DEFAULT = null;

    static {
        DEFAULT = new AnonymousClass1();
    }

    Size getOutputSize(List<Size> r3);

    OverlaySettings getOverlaySettings(int r3, long r4);
}
