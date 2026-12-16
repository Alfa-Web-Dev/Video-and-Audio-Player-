package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.InlineMe;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final PlaceholderSurfaceThread thread;
    private boolean threadReleased;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.video.PlaceholderSurface$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class PlaceholderSurfaceThread extends HandlerThread implements Handler.Callback {
        private static final int MSG_INIT = 1;
        private static final int MSG_RELEASE = 2;
        private EGLSurfaceTexture eglSurfaceTexture;
        private Handler handler;

        @Nullable
        private Error initError;

        @Nullable
        private RuntimeException initException;

        @Nullable
        private PlaceholderSurface surface;

        public PlaceholderSurfaceThread() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void initInternal(int r4) throws GlUtil.GlException {
            Preconditions.t(this.eglSurfaceTexture);
            this.eglSurfaceTexture.init(r4);
            SurfaceTexture r3 = this.eglSurfaceTexture.getSurfaceTexture();
            if (r4 == 0) goto L5;
            boolean r5 = true;
        L6:
            this.surface = new PlaceholderSurface(this, r3, r5, null);
            return;
        L5:
            r5 = false;
            goto L6
        }

        private void releaseInternal() {
            Preconditions.t(this.eglSurfaceTexture);
            this.eglSurfaceTexture.release();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r4) {
            int r3 = r4.what;
            if (r3 != 1) goto L5;
            initInternal(r4.arg1);     // Catch: Throwable -> L24 Error -> L26 GlUtil.GlException -> L28 RuntimeException -> L30
            monitor-enter(this);
            notify();     // Catch: Throwable -> L21
            monitor-exit(this);     // Catch: Throwable -> L21
        L77:
            return true;
        L21:
            th = move-exception;
            throw th;
        L28:
            e = move-exception;
            Log.e(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e);     // Catch: Throwable -> L24
            this.initException = new IllegalStateException(e);     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L45
        L45:
            th = move-exception;
            throw th;
        L26:
            e = move-exception;
            Log.e(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e);     // Catch: Throwable -> L24
            this.initError = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L37
        L37:
            th = move-exception;
            throw th;
        L30:
            e = move-exception;
            Log.e(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e);     // Catch: Throwable -> L24
            this.initException = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L53
        L53:
            th = move-exception;
            throw th;
        L5:
            if (r3 == 2) goto L63;
            return true;
        L63:
            releaseInternal();     // Catch: Throwable -> L9
        L8:
            quit();
            return true;
        L9:
            th = move-exception;
            Log.e(PlaceholderSurface.TAG, "Failed to release placeholder surface", th);     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            quit();
            throw th;
        L24:
            th = move-exception;
            monitor-enter(this);
            notify();     // Catch: Throwable -> L60
            throw th;
        L60:
            th = move-exception;
            throw th;
        }

        public PlaceholderSurface init(int r4) {
            start();
            this.handler = new Handler(getLooper(), this);
            this.eglSurfaceTexture = new EGLSurfaceTexture(this.handler);
            monitor-enter(this);
            boolean r3 = false;
            this.handler.obtainMessage(1, r4, 0).sendToTarget();     // Catch: Throwable -> L13
        L6:
            if (this.surface != null) goto L16;
            if (this.initException != null) goto L16;
            if (this.initError != null) goto L16;
            wait();     // Catch: Throwable -> L13 InterruptedException -> L15
        L15:
            r3 = true;
        L16:
            monitor-exit(this);     // Catch: Throwable -> L13
            if (r3 == false) goto L19;
            Thread.currentThread().interrupt();
        L19:
            RuntimeException r5 = this.initException;
            if (r5 != null) goto L26;
            Error r6 = this.initError;
            if (r6 == null) goto L24;
            throw r6;
        L24:
            return (PlaceholderSurface) Preconditions.t(this.surface);
        L26:
            throw r5;
        L13:
            th = move-exception;
            throw th;
        }

        public void release() {
            Preconditions.t(this.handler);
            this.handler.sendEmptyMessage(2);
        }
    }

    /* synthetic */ PlaceholderSurface(PlaceholderSurfaceThread r3, SurfaceTexture r4, boolean r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    private static int getSecureMode(Context r3) {
    L11:
        e = move-exception;
        Log.e(TAG, "Failed to determine secure mode due to GL error: " + e.getMessage());
        return 0;
    L4:
        if (GlUtil.isProtectedContentExtensionSupported(r3) == false) goto L13;
        if (GlUtil.isSurfacelessContextExtensionSupported() == false) goto L9;
        return 1;
    L9:
        return 2;
    L13:
        return 0;
    }

    public static synchronized boolean isSecureSupported(Context r3) {
        monitor-enter(PlaceholderSurface.class);
        boolean r4 = true;
        if (secureModeInitialized == true) goto L9;
        secureMode = getSecureMode(r3);     // Catch: Throwable -> L7
        secureModeInitialized = true;     // Catch: Throwable -> L7
    L9:
        if (secureMode != 0) goto L13;
        r4 = false;
    L13:
        monitor-exit(PlaceholderSurface.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public static PlaceholderSurface newInstance(Context r3, boolean r4) {
        int r5 = 0;
        if (r4 == true) goto L5;
    L8:
        boolean r6 = true;
    L9:
        Preconditions.z(r6);
        PlaceholderSurfaceThread r7 = new PlaceholderSurfaceThread();
        if (r4 == false) goto L13;
        r5 = secureMode;
    L13:
        return r7.init(r5);
    L5:
        if (isSecureSupported(r3) == true) goto L8;
        r6 = false;
        goto L9
    }

    @InlineMe
    @Deprecated
    public static PlaceholderSurface newInstanceV17(Context r3, boolean r4) {
        return newInstance(r3, r4);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        PlaceholderSurfaceThread r3 = this.thread;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.threadReleased == true) goto L9;
        this.thread.release();     // Catch: Throwable -> L7
        this.threadReleased = true;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
    }

    private PlaceholderSurface(PlaceholderSurfaceThread r3, SurfaceTexture r4, boolean r5) {
        super(r4);
        this.thread = r3;
        this.secure = r5;
    }
}
