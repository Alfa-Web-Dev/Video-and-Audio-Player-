package androidx.media3.common;

import android.view.SurfaceView;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = null;

    static {
        NONE = new k();
    }

    static /* synthetic */ SurfaceView a(int r3, int r4) {
        return null;
    }

    @Nullable
    SurfaceView getDebugPreviewSurfaceView(int r3, int r4);
}
