package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface DrmSessionManager {
    public static final DrmSessionManager DRM_UNSUPPORTED = null;

    public interface DrmSessionReference {
        public static final DrmSessionReference EMPTY = null;

        static {
            EMPTY = new o();
        }

        static /* synthetic */ void a() {
        }

        void release();
    }

    static {
        DRM_UNSUPPORTED = new AnonymousClass1();
    }

    @Nullable
    DrmSession acquireSession(@Nullable DrmSessionEventListener.EventDispatcher r3, Format r4);

    int getCryptoType(Format r3);

    default DrmSessionReference preacquireSession(@Nullable DrmSessionEventListener.EventDispatcher r3, Format r4) {
        return DrmSessionReference.EMPTY;
    }

    default void prepare() {
    }

    default void release() {
    }

    void setPlayer(Looper r3, PlayerId r4);
}
