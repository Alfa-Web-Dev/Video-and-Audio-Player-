package com.yalantis.ucrop.util;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.GLES10;
import android.opengl.GLES20;
import android.util.Log;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes6.dex */
public class EglUtils {
    private static final String TAG = "EglUtils";

    private EglUtils() {
    }

    @TargetApi(14)
    private static int getMaxTextureEgl10() {
        EGL10 r3 = (EGL10) EGLContext.getEGL();
        EGLDisplay r4 = r3.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        r3.eglInitialize(r4, new int[2]);
        EGLConfig[] r5 = new EGLConfig[1];
        int[] r6 = new int[1];
        r3.eglChooseConfig(r4, new int[]{12351, 12430, 12329, 0, 12339, 1, 12344}, r5, 1, r6);
        if (r6[0] != 0) goto L5;
        return 0;
    L5:
        EGLConfig r7 = r5[0];
        EGLSurface r8 = r3.eglCreatePbufferSurface(r4, r7, new int[]{12375, 64, 12374, 64, 12344});
        EGLContext r9 = EGL10.EGL_NO_CONTEXT;
        EGLContext r10 = r3.eglCreateContext(r4, r7, r9, new int[]{12440, 1, 12344});
        r3.eglMakeCurrent(r4, r8, r8, r10);
        int[] r11 = new int[1];
        GLES10.glGetIntegerv(3379, r11, 0);
        EGLSurface r12 = EGL10.EGL_NO_SURFACE;
        r3.eglMakeCurrent(r4, r12, r12, r9);
        r3.eglDestroySurface(r4, r8);
        r3.eglDestroyContext(r4, r10);
        r3.eglTerminate(r4);
        return r11[0];
    }

    @TargetApi(17)
    private static int getMaxTextureEgl14() {
        android.opengl.EGLDisplay r3 = EGL14.eglGetDisplay(0);
        int[] r4 = new int[2];
        EGL14.eglInitialize(r3, r4, 0, r4, 1);
        android.opengl.EGLConfig[] r5 = new android.opengl.EGLConfig[1];
        int[] r7 = new int[1];
        EGL14.eglChooseConfig(r3, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, r5, 0, 1, r7, 0);
        if (r7[0] != 0) goto L5;
        return 0;
    L5:
        android.opengl.EGLConfig r6 = r5[0];
        android.opengl.EGLSurface r8 = EGL14.eglCreatePbufferSurface(r3, r6, new int[]{12375, 64, 12374, 64, 12344}, 0);
        android.opengl.EGLContext r9 = EGL14.EGL_NO_CONTEXT;
        android.opengl.EGLContext r10 = EGL14.eglCreateContext(r3, r6, r9, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(r3, r8, r8, r10);
        int[] r11 = new int[1];
        GLES20.glGetIntegerv(3379, r11, 0);
        android.opengl.EGLSurface r12 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r3, r12, r12, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(r3, r8);
        EGL14.eglDestroyContext(r3, r10);
        EGL14.eglTerminate(r3);
        return r11[0];
    }

    public static int getMaxTextureSize() {
        return getMaxTextureEgl14();
    L4:
        e = move-exception;
        Log.d(TAG, "getMaxTextureSize: ", e);
        return 0;
    }
}
