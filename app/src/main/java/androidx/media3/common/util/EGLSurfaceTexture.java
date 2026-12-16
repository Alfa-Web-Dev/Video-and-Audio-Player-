package androidx.media3.common.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    private static final int[] EGL_CONFIG_ATTRIBUTES = null;
    private static final int EGL_PROTECTED_CONTENT_EXT = 12992;
    private static final int EGL_SURFACE_HEIGHT = 1;
    private static final int EGL_SURFACE_WIDTH = 1;
    public static final int SECURE_MODE_NONE = 0;
    public static final int SECURE_MODE_PROTECTED_PBUFFER = 2;
    public static final int SECURE_MODE_SURFACELESS_CONTEXT = 1;

    @Nullable
    private final TextureImageListener callback;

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

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    public interface TextureImageListener {
        void onFrameAvailable();
    }

    static {
        EGL_CONFIG_ATTRIBUTES = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public EGLSurfaceTexture(Handler r3) {
        this(r3, null);
    }

    private static EGLConfig chooseEGLConfig(EGLDisplay r9) throws GlUtil.GlException {
        boolean r3 = true;
        EGLConfig[] r4 = new EGLConfig[1];
        int[] r7 = new int[1];
        boolean r10 = EGL14.eglChooseConfig(r9, EGL_CONFIG_ATTRIBUTES, 0, r4, 0, 1, r7, 0);
        if (r10 == true) goto L5;
    L9:
        r3 = false;
    L10:
        GlUtil.checkGlException(r3, Util.formatInvariant("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", new Object[]{Boolean.valueOf(r10), Integer.valueOf(r7[0]), r4[0]}));
        return r4[0];
    L5:
        if (r7[0] <= 0) goto L9;
        if (r4[0] == null) goto L9;
        goto L9
    }

    private static EGLContext createEGLContext(EGLDisplay r6, EGLConfig r7, int r8) throws GlUtil.GlException {
        boolean r4 = true;
        if (r8 != 0) goto L5;
        int[] r9 = {12440, 2, 12344};
    L6:
        EGLContext r10 = EGL14.eglCreateContext(r6, r7, EGL14.EGL_NO_CONTEXT, r9, 0);
        if (r10 != null) goto L10;
        r4 = false;
    L10:
        GlUtil.checkGlException(r4, "eglCreateContext failed");
        return r10;
    L5:
        r9 = new int[]{12440, 2, EGL_PROTECTED_CONTENT_EXT, 1, 12344};
        goto L6
    }

    private static EGLSurface createEGLSurface(EGLDisplay r9, EGLConfig r10, EGLContext r11, int r12) throws GlUtil.GlException {
        boolean r3 = true;
        if (r12 != 1) goto L6;
        EGLSurface r13 = EGL14.EGL_NO_SURFACE;
    L14:
        GlUtil.checkGlException(EGL14.eglMakeCurrent(r9, r13, r13, r11), "eglMakeCurrent failed");
        return r13;
    L6:
        if (r12 != 2) goto L8;
        int[] r14 = {12375, 1, 12374, 1, EGL_PROTECTED_CONTENT_EXT, 1, 12344};
    L9:
        r13 = EGL14.eglCreatePbufferSurface(r9, r10, r14, 0);
        if (r13 != null) goto L13;
        r3 = false;
    L13:
        GlUtil.checkGlException(r3, "eglCreatePbufferSurface failed");
        goto L14
    L8:
        r14 = new int[]{12375, 1, 12374, 1, 12344};
        goto L9
    }

    private void dispatchOnFrameAvailable() {
        TextureImageListener r3 = this.callback;
        if (r3 == null) goto L6;
        r3.onFrameAvailable();
        return;
    }

    private static void generateTextureIds(int[] r3) throws GlUtil.GlException {
        GLES20.glGenTextures(1, r3, 0);
        GlUtil.checkGlError();
    }

    private static EGLDisplay getDefaultDisplay() throws GlUtil.GlException {
        EGLDisplay r3 = EGL14.eglGetDisplay(0);
        if (r3 == null) goto L5;
        boolean r4 = true;
    L6:
        GlUtil.checkGlException(r4, "eglGetDisplay failed");
        int[] r5 = new int[2];
        GlUtil.checkGlException(EGL14.eglInitialize(r3, r5, 0, r5, 1), "eglInitialize failed");
        return r3;
    L5:
        r4 = false;
        goto L6
    }

    public SurfaceTexture getSurfaceTexture() {
        return (SurfaceTexture) Preconditions.t(this.texture);
    }

    public void init(int r4) throws GlUtil.GlException {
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
        if (r6 == null) goto L22;
        EGL14.eglDestroyContext(this.display, r6);
    L22:
        EGL14.eglReleaseThread();
        EGLDisplay r7 = this.display;
        if (r7 != null) goto L25;
    L27:
        this.display = null;
        this.context = null;
        this.surface = null;
        this.texture = null;
        return;
    L25:
        if (r7.equals(EGL14.EGL_NO_DISPLAY) == true) goto L27;
        EGL14.eglTerminate(this.display);
        goto L27
    L17:
        if (r5.equals(EGL14.EGL_NO_SURFACE) == true) goto L19;
        EGL14.eglDestroySurface(this.display, this.surface);
        goto L19
    L12:
        if (r4.equals(EGL14.EGL_NO_DISPLAY) == true) goto L14;
        EGLDisplay r8 = this.display;
        EGLSurface r9 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r8, r9, r9, EGL14.EGL_NO_CONTEXT);
    L7:
        th = move-exception;
        EGLDisplay r10 = this.display;
        if (r10 != null) goto L32;
    L34:
        EGLSurface r11 = this.surface;
        if (r11 != null) goto L37;
    L39:
        EGLContext r12 = this.context;
        if (r12 == null) goto L42;
        EGL14.eglDestroyContext(this.display, r12);
    L42:
        EGL14.eglReleaseThread();
        EGLDisplay r13 = this.display;
        if (r13 != null) goto L45;
    L47:
        this.display = null;
        this.context = null;
        this.surface = null;
        this.texture = null;
        throw th;
    L45:
        if (r13.equals(EGL14.EGL_NO_DISPLAY) == true) goto L47;
        EGL14.eglTerminate(this.display);
        goto L47
    L37:
        if (r11.equals(EGL14.EGL_NO_SURFACE) == true) goto L39;
        EGL14.eglDestroySurface(this.display, this.surface);
        goto L39
    L32:
        if (r10.equals(EGL14.EGL_NO_DISPLAY) == true) goto L34;
        EGLDisplay r14 = this.display;
        EGLSurface r15 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r14, r15, r15, EGL14.EGL_NO_CONTEXT);
        goto L34
    }

    @Override // java.lang.Runnable
    public void run() {
        dispatchOnFrameAvailable();
        SurfaceTexture r3 = this.texture;
        if (r3 == null) goto L9;
        r3.updateTexImage();     // Catch: RuntimeException -> L6
        return;
    L10:
        return;
    }

    public EGLSurfaceTexture(Handler r3, @Nullable TextureImageListener r4) {
        this.handler = r3;
        this.callback = r4;
        this.textureIdHolder = new int[1];
    }
}
