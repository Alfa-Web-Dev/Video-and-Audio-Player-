package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(17)
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    private static final int[] EGL_CONFIG_ATTRIBUTES = null;
    private static final int EGL_PROTECTED_CONTENT_EXT = 12992;
    public static final int SECURE_MODE_NONE = 0;
    public static final int SECURE_MODE_PROTECTED_PBUFFER = 2;
    public static final int SECURE_MODE_SURFACELESS_CONTEXT = 1;

    @Nullable
    private EGLContext context;

    @Nullable
    private EGLDisplay display;
    private final Handler handler;

    @Nullable
    private EGLSurface surface;

    @Nullable
    private SurfaceTexture texture;
    private final int[] textureIdHolder;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.util.EGLSurfaceTexture$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class GlException extends RuntimeException {
        /* synthetic */ GlException(String r3, AnonymousClass1 r4) {
            this(r3);
        }

        private GlException(String r3) {
            super(r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    static {
        EGL_CONFIG_ATTRIBUTES = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public EGLSurfaceTexture(Handler r3) {
        this.handler = r3;
        this.textureIdHolder = new int[1];
    }

    private static EGLConfig chooseEGLConfig(EGLDisplay r9) {
        EGLConfig[] r4 = new EGLConfig[1];
        int[] r7 = new int[1];
        boolean r10 = EGL14.eglChooseConfig(r9, EGL_CONFIG_ATTRIBUTES, 0, r4, 0, 1, r7, 0);
        if (r10 == false) goto L10;
        if (r7[0] <= 0) goto L10;
        EGLConfig r3 = r4[0];
        if (r3 == null) goto L10;
        return r3;
    L10:
        throw new GlException(Util.formatInvariant("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", new Object[]{Boolean.valueOf(r10), Integer.valueOf(r7[0]), r4[0]}), null);
    }

    private static EGLContext createEGLContext(EGLDisplay r6, EGLConfig r7, int r8) {
        if (r8 != 0) goto L5;
        int[] r9 = {12440, 2, 12344};
    L6:
        EGLContext r10 = EGL14.eglCreateContext(r6, r7, EGL14.EGL_NO_CONTEXT, r9, 0);
        if (r10 == null) goto L10;
        return r10;
    L10:
        throw new GlException("eglCreateContext failed", null);
    L5:
        r9 = new int[]{12440, 2, EGL_PROTECTED_CONTENT_EXT, 1, 12344};
        goto L6
    }

    private static EGLSurface createEGLSurface(EGLDisplay r10, EGLConfig r11, EGLContext r12, int r13) {
        AnonymousClass1 r3 = null;
        if (r13 != 1) goto L6;
        EGLSurface r14 = EGL14.EGL_NO_SURFACE;
    L12:
        if (EGL14.eglMakeCurrent(r10, r14, r14, r12) == false) goto L15;
        return r14;
    L15:
        throw new GlException("eglMakeCurrent failed", r3);
    L6:
        if (r13 != 2) goto L8;
        int[] r15 = {12375, 1, 12374, 1, EGL_PROTECTED_CONTENT_EXT, 1, 12344};
    L9:
        r14 = EGL14.eglCreatePbufferSurface(r10, r11, r15, 0);
        if (r14 != null) goto L12;
        throw new GlException("eglCreatePbufferSurface failed", r3);
    L8:
        r15 = new int[]{12375, 1, 12374, 1, 12344};
        goto L9
    }

    private static void generateTextureIds(int[] r3) {
        GLES20.glGenTextures(1, r3, 0);
        int r4 = GLES20.glGetError();
        if (r4 != 0) goto L6;
        return;
    L6:
        throw new GlException("glGenTextures failed. Error: " + Integer.toHexString(r4), null);
    }

    private static EGLDisplay getDefaultDisplay() {
        EGLDisplay r3 = EGL14.eglGetDisplay(0);
        AnonymousClass1 r4 = null;
        if (r3 == null) goto L10;
        int[] r5 = new int[2];
        if (EGL14.eglInitialize(r3, r5, 0, r5, 1) == false) goto L8;
        return r3;
    L8:
        throw new GlException("eglInitialize failed", r4);
    L10:
        throw new GlException("eglGetDisplay failed", r4);
    }

    public SurfaceTexture getSurfaceTexture() {
        return (SurfaceTexture) Assertions.checkNotNull(this.texture);
    }

    public void init(int r4) {
        EGLDisplay r3 = getDefaultDisplay();
        this.display = r3;
        EGLConfig r5 = chooseEGLConfig(r3);
        EGLContext r6 = createEGLContext(this.display, r5, r4);
        this.context = r6;
        this.surface = createEGLSurface(this.display, r5, r6, r4);
        generateTextureIds(this.textureIdHolder);
        SurfaceTexture r7 = new SurfaceTexture(this.textureIdHolder[0]);
        this.texture = r7;
        r7.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r3) {
        this.handler.post(this);
    }

    public void release() {
        this.handler.removeCallbacks(this);
        SurfaceTexture r3 = this.texture;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.release();     // Catch: Throwable -> L7
        GLES20.glDeleteTextures(1, this.textureIdHolder, 0);     // Catch: Throwable -> L7
    L9:
        EGLDisplay r4 = this.display;
        if (r4 != null) goto L12;
    L14:
        EGLSurface r5 = this.surface;
        if (r5 != null) goto L17;
    L19:
        EGLContext r6 = this.context;
        if (r6 == null) goto L23;
        EGL14.eglDestroyContext(this.display, r6);
    L23:
        if (Util.SDK_INT < 19) goto L25;
        EGL14.eglReleaseThread();
    L25:
        this.display = null;
        this.context = null;
        this.surface = null;
        this.texture = null;
        return;
    L17:
        if (r5.equals(EGL14.EGL_NO_SURFACE) == true) goto L19;
        EGL14.eglDestroySurface(this.display, this.surface);
        goto L19
    L12:
        if (r4.equals(EGL14.EGL_NO_DISPLAY) == true) goto L14;
        EGLDisplay r7 = this.display;
        EGLSurface r8 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r7, r8, r8, EGL14.EGL_NO_CONTEXT);
    L7:
        th = move-exception;
        EGLDisplay r9 = this.display;
        if (r9 != null) goto L30;
    L32:
        EGLSurface r10 = this.surface;
        if (r10 != null) goto L35;
    L37:
        EGLContext r11 = this.context;
        if (r11 == null) goto L41;
        EGL14.eglDestroyContext(this.display, r11);
    L41:
        if (Util.SDK_INT < 19) goto L43;
        EGL14.eglReleaseThread();
    L43:
        this.display = null;
        this.context = null;
        this.surface = null;
        this.texture = null;
        throw th;
    L35:
        if (r10.equals(EGL14.EGL_NO_SURFACE) == true) goto L37;
        EGL14.eglDestroySurface(this.display, this.surface);
        goto L37
    L30:
        if (r9.equals(EGL14.EGL_NO_DISPLAY) == true) goto L32;
        EGLDisplay r12 = this.display;
        EGLSurface r13 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r12, r13, r13, EGL14.EGL_NO_CONTEXT);
        goto L32
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceTexture r3 = this.texture;
        if (r3 == null) goto L6;
        r3.updateTexImage();
        return;
    }
}
