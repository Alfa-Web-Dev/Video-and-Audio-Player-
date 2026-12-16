package com.unity3d.ads.gl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0004J\u0010\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"H\u0002R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"Lcom/unity3d/ads/gl/EglCore;", "", "sharedContext", "Landroid/opengl/EGLContext;", "flags", "", "<init>", "(Landroid/opengl/EGLContext;I)V", "mEGLDisplay", "Landroid/opengl/EGLDisplay;", "kotlin.jvm.PlatformType", "mEGLContext", "mEGLConfig", "Landroid/opengl/EGLConfig;", "glVersion", "getGlVersion", "()I", "setGlVersion", "(I)V", "getConfig", "version", "release", "", "finalize", "releaseSurface", "", "eglSurface", "Landroid/opengl/EGLSurface;", "createOffscreenSurface", "width", "height", "makeCurrent", "checkEglError", NotificationCompat.CATEGORY_MESSAGE, "", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class EglCore {

    @NotNull
    public static final Companion Companion = null;
    private static final int EGL_RECORDABLE_ANDROID = 12610;
    public static final int FLAG_RECORDABLE = 1;
    public static final int FLAG_TRY_GLES3 = 2;
    private int glVersion;

    @Nullable
    private EGLConfig mEGLConfig;
    private EGLContext mEGLContext;
    private EGLDisplay mEGLDisplay;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/gl/EglCore$Companion;", "", "<init>", "()V", "FLAG_RECORDABLE", "", "FLAG_TRY_GLES3", "EGL_RECORDABLE_ANDROID", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EglCore() {
        EGLContext r3 = null;
        this(r3, 0, 3, 0 == true ? 1 : 0);
    }

    private final void checkEglError(String r4) {
        int r3 = EGL14.eglGetError();
        if (r3 != 12288) goto L6;
        return;
    L6:
        throw new RuntimeException(r4 + ": EGL error: 0x" + Integer.toHexString(r3));
    }

    private final EGLConfig getConfig(int r13, int r14) {
        if (r14 < 3) goto L5;
        int r15 = 68;
    L6:
        int[] r4 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, r15, 12344, 0, 12344};
        if ((r13 & 1) == 0) goto L9;
        r4[10] = EGL_RECORDABLE_ANDROID;
        r4[11] = 1;
    L9:
        EGLConfig[] r6 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.mEGLDisplay, r4, 0, r6, 0, 1, new int[1], 0) == true) goto L14;
        return null;
    L14:
        return r6[0];
    L5:
        r15 = 4;
        goto L6
    }

    @NotNull
    public final EGLSurface createOffscreenSurface(int r4, int r5) {
        int[] r6 = {12375, r4, 12374, r5, 12344};
        EGLSurface r7 = EGL14.eglCreatePbufferSurface(this.mEGLDisplay, this.mEGLConfig, r6, 0);
        checkEglError("eglCreatePbufferSurface");
        if (r7 == null) goto L6;
        return r7;
    L6:
        throw new RuntimeException("surface was null");
    }

    protected final void finalize() {
        if (this.mEGLDisplay == EGL14.EGL_NO_DISPLAY) goto L6;
        release();
        return;
    }

    public final int getGlVersion() {
        return this.glVersion;
    }

    public final void makeCurrent(@Nullable EGLSurface r3) {
        if (EGL14.eglMakeCurrent(this.mEGLDisplay, r3, r3, this.mEGLContext) == false) goto L6;
        return;
    L6:
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public final void release() {
        EGLDisplay r3 = this.mEGLDisplay;
        if (r3 == EGL14.EGL_NO_DISPLAY) goto L5;
        EGLSurface r4 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r3, r4, r4, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroyContext(this.mEGLDisplay, this.mEGLContext);
        EGL14.eglReleaseThread();
        EGL14.eglTerminate(this.mEGLDisplay);
    L5:
        this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.mEGLConfig = null;
    }

    public final boolean releaseSurface(@Nullable EGLSurface r3) {
        return EGL14.eglDestroySurface(this.mEGLDisplay, r3);
    }

    public final void setGlVersion(int r3) {
        this.glVersion = r3;
    }

    public EglCore(@Nullable EGLContext r11, int r12) {
        EGLDisplay r3 = EGL14.EGL_NO_DISPLAY;
        this.mEGLDisplay = r3;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.glVersion = -1;
        if (r3 != EGL14.EGL_NO_DISPLAY) goto L31;
        if (r11 != null) goto L6;
        r11 = EGL14.EGL_NO_CONTEXT;
    L6:
        EGLDisplay r4 = EGL14.eglGetDisplay(0);
        this.mEGLDisplay = r4;
        if (r4 == EGL14.EGL_NO_DISPLAY) goto L29;
        int[] r5 = new int[2];
        if (EGL14.eglInitialize(r4, r5, 0, r5, 1) == true) goto L11;
        this.mEGLDisplay = null;
        throw new RuntimeException("unable to initialize EGL14");
    L11:
        if ((r12 & 2) == 0) goto L18;
        EGLConfig r6 = getConfig(r12, 3);
        if (r6 == null) goto L18;
        EGLDisplay r8 = this.mEGLDisplay;
        EGLContext r7 = EGL14.eglCreateContext(r8, r6, r11, new int[]{12440, 3, 12344}, 0);
        if (EGL14.eglGetError() != 12288) goto L18;
        this.mEGLConfig = r6;
        this.mEGLContext = r7;
        this.glVersion = 3;
    L18:
        if (this.mEGLContext != EGL14.EGL_NO_CONTEXT) goto L24;
        EGLConfig r13 = getConfig(r12, 2);
        if (r13 == null) goto L23;
        EGLDisplay r9 = this.mEGLDisplay;
        EGLContext r14 = EGL14.eglCreateContext(r9, r13, r11, new int[]{12440, 2, 12344}, 0);
        checkEglError("eglCreateContext");
        this.mEGLConfig = r13;
        this.mEGLContext = r14;
        this.glVersion = 2;
        goto L24
    L23:
        throw new RuntimeException("Unable to find a suitable EGLConfig");
    L24:
        EGLDisplay r15 = this.mEGLDisplay;
        EGLContext r10 = this.mEGLContext;
        EGL14.eglQueryContext(r15, r10, 12440, new int[1], 0);
        return;
    L29:
        throw new RuntimeException("unable to get EGL14 display");
    L31:
        throw new RuntimeException("EGL already set up");
    }

    public /* synthetic */ EglCore(EGLContext r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = 0;
    L8:
        this(r3, r4);
    }
}
