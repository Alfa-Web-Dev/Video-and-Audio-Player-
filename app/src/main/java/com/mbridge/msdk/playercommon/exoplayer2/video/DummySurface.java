package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.EGLSurfaceTexture;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(17)
public final class DummySurface extends Surface {
    private static final String EXTENSION_PROTECTED_CONTENT = "EGL_EXT_protected_content";
    private static final String EXTENSION_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
    private static final String TAG = "DummySurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final DummySurfaceThread thread;
    private boolean threadReleased;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.video.DummySurface$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DummySurfaceThread extends HandlerThread implements Handler.Callback {
        private static final int MSG_INIT = 1;
        private static final int MSG_RELEASE = 2;

        @Nullable
        private EGLSurfaceTexture eglSurfaceTexture;

        @Nullable
        private Handler handler;

        @Nullable
        private Error initError;

        @Nullable
        private RuntimeException initException;

        @Nullable
        private DummySurface surface;

        public DummySurfaceThread() {
            super("dummySurface");
        }

        private void initInternal(int r4) {
            Assertions.checkNotNull(this.eglSurfaceTexture);
            this.eglSurfaceTexture.init(r4);
            SurfaceTexture r3 = this.eglSurfaceTexture.getSurfaceTexture();
            if (r4 == 0) goto L5;
            boolean r5 = true;
        L6:
            this.surface = new DummySurface(this, r3, r5, null);
            return;
        L5:
            r5 = false;
            goto L6
        }

        private void releaseInternal() {
            Assertions.checkNotNull(this.eglSurfaceTexture);
            this.eglSurfaceTexture.release();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r4) {
            int r3 = r4.what;
            if (r3 != 1) goto L5;
            initInternal(r4.arg1);     // Catch: Throwable -> L24 Error -> L26 RuntimeException -> L28
            monitor-enter(this);
            notify();     // Catch: Throwable -> L21
            monitor-exit(this);     // Catch: Throwable -> L21
        L63:
            return true;
        L21:
            th = move-exception;
            throw th;
        L26:
            e = move-exception;
            Log.e(DummySurface.TAG, "Failed to initialize dummy surface", e);     // Catch: Throwable -> L24
            this.initError = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L35
        L35:
            th = move-exception;
            throw th;
        L28:
            e = move-exception;
            Log.e(DummySurface.TAG, "Failed to initialize dummy surface", e);     // Catch: Throwable -> L24
            this.initException = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L43
        L43:
            th = move-exception;
            throw th;
        L5:
            if (r3 == 2) goto L66;
            return true;
        L66:
            releaseInternal();     // Catch: Throwable -> L9
        L11:
            quit();
            return true;
        L9:
            th = move-exception;
            Log.e(DummySurface.TAG, "Failed to release dummy surface", th);     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            quit();
            throw th;
        L24:
            th = move-exception;
            monitor-enter(this);
            notify();     // Catch: Throwable -> L50
            throw th;
        L50:
            th = move-exception;
            throw th;
        }

        public DummySurface init(int r4) {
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
            return (DummySurface) Assertions.checkNotNull(this.surface);
        L26:
            throw r5;
        L13:
            th = move-exception;
            throw th;
        }

        public void release() {
            Assertions.checkNotNull(this.handler);
            this.handler.sendEmptyMessage(2);
        }
    }

    /* synthetic */ DummySurface(DummySurfaceThread r3, SurfaceTexture r4, boolean r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    private static void assertApiLevel17OrHigher() {
        if (Util.SDK_INT < 17) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("Unsupported prior to API level 17");
    }

    @TargetApi(24)
    private static int getSecureModeV24(Context r5) {
        int r3 = Util.SDK_INT;
        if (r3 < 26) goto L5;
    L9:
        if (r3 < 26) goto L11;
    L13:
        String r6 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r6 != null) goto L17;
        return 0;
    L17:
        if (r6.contains(EXTENSION_PROTECTED_CONTENT) == true) goto L20;
        return 0;
    L20:
        if (r6.contains(EXTENSION_SURFACELESS_CONTEXT) == false) goto L23;
        return 1;
    L23:
        return 2;
    L11:
        if (r5.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance") == true) goto L13;
        return 0;
    L5:
        if ("samsung".equals(Util.MANUFACTURER) == false) goto L7;
    L8:
        return 0;
    L7:
        if ("XT1650".equals(Util.MODEL) == false) goto L9;
        goto L8
    }

    public static synchronized boolean isSecureSupported(Context r5) {
        monitor-enter(DummySurface.class);
        boolean r3 = true;
        if (secureModeInitialized == false) goto L7;
    L13:
        if (secureMode != 0) goto L17;
        r3 = false;
    L17:
        monitor-exit(DummySurface.class);
        return r3;
    L7:
        if (Util.SDK_INT >= 24) goto L9;
        int r6 = 0;
    L10:
        secureMode = r6;     // Catch: Throwable -> L11
        secureModeInitialized = true;     // Catch: Throwable -> L11
        goto L13
    L9:
        r6 = getSecureModeV24(r5);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static DummySurface newInstanceV17(Context r3, boolean r4) {
        assertApiLevel17OrHigher();
        int r5 = 0;
        if (r4 == true) goto L5;
    L8:
        boolean r6 = true;
    L9:
        Assertions.checkState(r6);
        DummySurfaceThread r7 = new DummySurfaceThread();
        if (r4 == false) goto L13;
        r5 = secureMode;
    L13:
        return r7.init(r5);
    L5:
        if (isSecureSupported(r3) == true) goto L8;
        r6 = false;
        goto L9
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        DummySurfaceThread r3 = this.thread;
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

    private DummySurface(DummySurfaceThread r3, SurfaceTexture r4, boolean r5) {
        super(r4);
        this.thread = r3;
        this.secure = r5;
    }
}
