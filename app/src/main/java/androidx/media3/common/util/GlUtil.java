package androidx.media3.common.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media3.common.C;
import androidx.work.Data;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GlUtil {
    public static final int[] EGL_CONFIG_ATTRIBUTES_RGBA_1010102 = null;
    public static final int[] EGL_CONFIG_ATTRIBUTES_RGBA_8888 = null;
    private static final int EGL_GL_COLORSPACE_BT2020_HLG_EXT = 13632;
    private static final int EGL_GL_COLORSPACE_BT2020_PQ_EXT = 13120;
    private static final int EGL_GL_COLORSPACE_KHR = 12445;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_HLG = null;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ = null;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_NONE = null;
    private static final String EXTENSION_COLORSPACE_BT2020_HLG = "EGL_EXT_gl_colorspace_bt2020_hlg";
    private static final String EXTENSION_COLORSPACE_BT2020_PQ = "EGL_EXT_gl_colorspace_bt2020_pq";
    private static final String EXTENSION_PROTECTED_CONTENT = "EGL_EXT_protected_content";
    private static final String EXTENSION_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
    private static final String EXTENSION_YUV_TARGET = "GL_EXT_YUV_target";
    private static final long GL_FENCE_SYNC_FAILED = 0;
    public static final int HOMOGENEOUS_COORDINATE_VECTOR_SIZE = 4;
    public static final float LENGTH_NDC = 2.0f;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final int MAX_BITMAP_DECODING_SIZE = 4096;

    public static final class GlException extends Exception {
        public final ImmutableList<Integer> errorCodes;

        public GlException(String r3) {
            this(r3, ImmutableList.F());
        }

        public GlException(String r3, List<Integer> r4) {
            super(r3);
            this.errorCodes = ImmutableList.y(r4);
        }
    }

    static {
        EGL_CONFIG_ATTRIBUTES_RGBA_8888 = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
        EGL_CONFIG_ATTRIBUTES_RGBA_1010102 = new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
        EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ = new int[]{EGL_GL_COLORSPACE_KHR, EGL_GL_COLORSPACE_BT2020_PQ_EXT, 12344, 12344};
        EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_HLG = new int[]{EGL_GL_COLORSPACE_KHR, EGL_GL_COLORSPACE_BT2020_HLG_EXT, 12344, 12344};
        EGL_WINDOW_SURFACE_ATTRIBUTES_NONE = new int[]{12344};
    }

    private GlUtil() {
    }

    private static void assertValidTextureSize(int r4, int r5) throws GlException {
        boolean r3 = true;
        int[] r6 = new int[1];
        GLES20.glGetIntegerv(3379, r6, 0);
        int r7 = r6[0];
        if (r7 > 0) goto L6;
        r3 = false;
    L6:
        Preconditions.A(r3, "Create a OpenGL context first or run the GL methods on an OpenGL thread.");
        if (r4 < 0) goto L15;
        if (r5 < 0) goto L15;
        if (r4 > r7) goto L13;
        if (r5 > r7) goto L13;
        return;
    L13:
        throw new GlException("width or height is greater than GL_MAX_TEXTURE_SIZE " + r7);
    L15:
        throw new GlException("width or height is less than 0");
    }

    public static void awaitSyncObject(long r3) throws GlException {
        if (r3 != 0) goto L6;
        GLES20.glFinish();
        return;
    L6:
        GLES30.glWaitSync(r3, 0, -1);
        checkGlError();
    }

    public static void bindTexture(int r3, int r4, int r5) throws GlException {
        GLES20.glBindTexture(r3, r4);
        checkGlError();
        GLES20.glTexParameteri(r3, Data.MAX_DATA_BYTES, r5);
        checkGlError();
        GLES20.glTexParameteri(r3, 10241, r5);
        checkGlError();
        GLES20.glTexParameteri(r3, 10242, 33071);
        checkGlError();
        GLES20.glTexParameteri(r3, 10243, 33071);
        checkGlError();
    }

    public static void blitFrameBuffer(int r15, GlRect r16, int r17, GlRect r18) throws GlException {
        int[] r3 = new int[1];
        GLES20.glGetIntegerv(36006, r3, 0);
        checkGlError();
        GLES20.glBindFramebuffer(36008, r15);
        checkGlError();
        GLES20.glBindFramebuffer(36009, r17);
        checkGlError();
        GLES30.glBlitFramebuffer(r16.left, r16.bottom, r16.right, r16.top, r18.left, r18.bottom, r18.right, r18.top, 16384, C.TEXTURE_MIN_FILTER_LINEAR);
        checkGlError();
        GLES20.glBindFramebuffer(36160, r3[0]);
        checkGlError();
    }

    private static void checkEglException(String r3) throws GlException {
        int r4 = EGL14.eglGetError();
        if (r4 != 12288) goto L6;
        return;
    L6:
        throw new GlException(r3 + ", error code: 0x" + Integer.toHexString(r4), ImmutableList.G(Integer.valueOf(r4)));
    }

    public static void checkGlError() throws GlException {
        StringBuilder r3 = new StringBuilder();
        ImmutableList.Builder r4 = new ImmutableList.Builder();
        boolean r5 = false;
    L3:
        int r6 = GLES20.glGetError();
        if (r6 == 0) goto L11;
        if (r5 == false) goto L7;
        r3.append('\n');
    L7:
        String r7 = GLU.gluErrorString(r6);
        if (r7 != null) goto L10;
        r7 = "error code: 0x" + Integer.toHexString(r6);
    L10:
        r3.append("glError: ");
        r3.append(r7);
        r4.i(Integer.valueOf(r6));
        r5 = true;
        goto L3
    L11:
        if (r5 == true) goto L14;
        return;
    L14:
        throw new GlException(r3.toString(), r4.m());
    }

    public static void checkGlException(boolean r3, String r4) throws GlException {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new GlException(r4);
    }

    public static void clearFocusedBuffers() throws GlException {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        checkGlError();
    }

    public static float[] create4x4IdentityMatrix() {
        float[] r3 = new float[16];
        setToIdentity(r3);
        return r3;
    }

    public static FloatBuffer createBuffer(float[] r3) {
        return (FloatBuffer) createBuffer(r3.length).put(r3).flip();
    }

    public static EGLContext createEglContext(EGLDisplay r3) throws GlException {
        return createEglContext(EGL14.EGL_NO_CONTEXT, r3, 2, EGL_CONFIG_ATTRIBUTES_RGBA_8888);
    }

    public static EGLSurface createEglSurface(EGLDisplay r3, Object r4, int r5, boolean r6) throws GlException {
        if (r5 != 3) goto L5;
    L27:
        int[] r7 = EGL_CONFIG_ATTRIBUTES_RGBA_8888;
        int[] r8 = EGL_WINDOW_SURFACE_ATTRIBUTES_NONE;
    L28:
        EGLSurface r9 = EGL14.eglCreateWindowSurface(r3, getEglConfig(r3, r7), r4, r8, 0);
        checkEglException("Error creating a new EGL surface");
        return r9;
    L5:
        if (r5 == 10) goto L27;
        if (r5 == 7) goto L13;
        if (r5 == 6) goto L13;
        throw new IllegalArgumentException("Unsupported color transfer: " + r5);
    L13:
        r7 = EGL_CONFIG_ATTRIBUTES_RGBA_1010102;
        if (r6 == false) goto L16;
        r8 = EGL_WINDOW_SURFACE_ATTRIBUTES_NONE;
        goto L28
    L16:
        if (r5 != 6) goto L23;
        if (isBt2020PqExtensionSupported() == false) goto L21;
        r8 = EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ;
        goto L28
    L21:
        throw new GlException("BT.2020 PQ OpenGL output isn't supported.");
    L23:
        if (isBt2020HlgExtensionSupported() == false) goto L26;
        r8 = EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_HLG;
        goto L28
    L26:
        throw new GlException("BT.2020 HLG OpenGL output isn't supported.");
    }

    public static int createExternalTexture() throws GlException {
        int r3 = generateTexture();
        bindTexture(36197, r3, C.TEXTURE_MIN_FILTER_LINEAR);
        return r3;
    }

    public static int createFboForTexture(int r5) throws GlException {
        int[] r3 = new int[1];
        GLES20.glGenFramebuffers(1, r3, 0);
        checkGlError();
        GLES20.glBindFramebuffer(36160, r3[0]);
        checkGlError();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r5, 0);
        checkGlError();
        return r3[0];
    }

    public static EGLSurface createFocusedPlaceholderEglSurface(EGLContext r3, EGLDisplay r4) throws GlException {
        int[] r5 = EGL_CONFIG_ATTRIBUTES_RGBA_8888;
        if (isSurfacelessContextExtensionSupported() == false) goto L5;
        EGLSurface r6 = EGL14.EGL_NO_SURFACE;
    L6:
        focusEglSurface(r4, r3, r6, 1, 1);
        return r6;
    L5:
        r6 = createPbufferSurface(r4, 1, 1, r5);
        goto L6
    }

    public static long createGlSyncFence() throws GlException {
        if (getContextMajorVersion() < 3) goto L6;
        long r3 = GLES30.glFenceSync(37143, 0);
        checkGlError();
        GLES20.glFlush();
        checkGlError();
        return r3;
    L6:
        return 0;
    }

    private static EGLSurface createPbufferSurface(EGLDisplay r3, int r4, int r5, int[] r6) throws GlException {
        int[] r7 = {12375, r4, 12374, r5, 12344};
        EGLSurface r8 = EGL14.eglCreatePbufferSurface(r3, getEglConfig(r3, r6), r7, 0);
        checkEglException("Error creating a new EGL Pbuffer surface");
        return r8;
    }

    public static int createPixelBufferObject(int r5) throws GlException {
        int[] r3 = new int[1];
        GLES20.glGenBuffers(1, r3, 0);
        checkGlError();
        GLES20.glBindBuffer(35051, r3[0]);
        checkGlError();
        GLES20.glBufferData(35051, r5, null, 35049);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
        return r3[0];
    }

    public static int createRgb10A2Texture(int r3, int r4) throws GlException {
        return createTextureUninitialized(r3, r4, 32857, 33640);
    }

    public static int createTexture(Bitmap r3) throws GlException {
        int r4 = generateTexture();
        setTexture(r4, r3);
        return r4;
    }

    private static int createTextureUninitialized(int r12, int r13, int r14, int r15) throws GlException {
        assertValidTextureSize(r12, r13);
        int r3 = generateTexture();
        bindTexture(3553, r3, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexImage2D(3553, 0, r14, r12, r13, 0, 6408, r15, null);
        checkGlError();
        return r3;
    }

    public static float[] createVertexBuffer(List<float[]> r6) {
        float[] r3 = new float[r6.size() * 4];
        int r4 = 0;
    L4:
        if (r4 >= r6.size()) goto L6;
        System.arraycopy(r6.get(r4), 0, r3, r4 * 4, 4);
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    public static void deleteBuffer(int r3) throws GlException {
        GLES20.glDeleteBuffers(1, new int[]{r3}, 0);
        checkGlError();
    }

    public static void deleteFbo(int r3) throws GlException {
        GLES20.glDeleteFramebuffers(1, new int[]{r3}, 0);
        checkGlError();
    }

    public static void deleteRbo(int r3) throws GlException {
        GLES20.glDeleteRenderbuffers(1, new int[]{r3}, 0);
        checkGlError();
    }

    public static void deleteSyncObject(long r3) throws GlException {
        deleteSyncObjectQuietly(r3);
        checkGlError();
    }

    public static void deleteSyncObjectQuietly(long r3) {
        GLES30.glDeleteSync(r3);
    }

    public static void deleteTexture(int r3) throws GlException {
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);
        checkGlError();
    }

    public static void destroyEglContext(@Nullable EGLDisplay r3, @Nullable EGLContext r4) throws GlException {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.equals(EGL14.EGL_NO_DISPLAY) == true) goto L15;
        EGLSurface r5 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r3, r5, r5, EGL14.EGL_NO_CONTEXT);
        checkEglException("Error releasing context");
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.equals(EGL14.EGL_NO_CONTEXT) == true) goto L14;
        EGL14.eglDestroyContext(r3, r4);
        checkEglException("Error destroying context");
        return;
    L14:
        return;
    }

    public static void destroyEglSurface(@Nullable EGLDisplay r3, @Nullable EGLSurface r4) throws GlException {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.equals(EGL14.EGL_NO_DISPLAY) == true) goto L14;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.equals(EGL14.EGL_NO_SURFACE) == true) goto L15;
        EGL14.eglDestroySurface(r3, r4);
        checkEglException("Error destroying surface");
        return;
    L15:
        return;
    }

    public static void focusEglSurface(EGLDisplay r6, EGLContext r7, EGLSurface r8, int r9, int r10) throws GlException {
        focusRenderTarget(r6, r7, r8, 0, r9, r10);
    }

    public static void focusFramebuffer(EGLDisplay r3, EGLContext r4, EGLSurface r5, int r6, int r7, int r8) throws GlException {
        focusRenderTarget(r3, r4, r5, r6, r7, r8);
    }

    public static void focusFramebufferUsingCurrentContext(int r3, int r4, int r5) throws GlException {
        int[] r6 = new int[1];
        GLES20.glGetIntegerv(36006, r6, 0);
        if (r6[0] == r3) goto L5;
        GLES20.glBindFramebuffer(36160, r3);
    L5:
        checkGlError();
        GLES20.glViewport(0, 0, r4, r5);
        checkGlError();
    }

    private static void focusRenderTarget(EGLDisplay r3, EGLContext r4, EGLSurface r5, int r6, int r7, int r8) throws GlException {
        EGL14.eglMakeCurrent(r3, r5, r5, r4);
        checkEglException("Error making context current");
        focusFramebufferUsingCurrentContext(r6, r7, r8);
    }

    public static int generateTexture() throws GlException {
        int[] r3 = new int[1];
        GLES20.glGenTextures(1, r3, 0);
        checkGlError();
        return r3[0];
    }

    public static long getContextMajorVersion() throws GlException {
        int[] r3 = new int[1];
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, r3, 0);
        checkGlError();
        return r3[0];
    }

    public static EGLContext getCurrentContext() {
        return EGL14.eglGetCurrentContext();
    }

    public static EGLDisplay getDefaultEglDisplay() throws GlException {
        EGLDisplay r3 = EGL14.eglGetDisplay(0);
        checkGlException(!r3.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
        checkGlException(EGL14.eglInitialize(r3, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
        checkGlError();
        return r3;
    }

    private static EGLConfig getEglConfig(EGLDisplay r9, int[] r10) throws GlException {
        EGLConfig[] r4 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(r9, r10, 0, r4, 0, 1, new int[1], 0) == false) goto L7;
        return r4[0];
    L7:
        throw new GlException("eglChooseConfig failed.");
    }

    public static float[] getNormalizedCoordinateBounds() {
        return new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static float[] getTextureCoordinateBounds() {
        return new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static boolean isBt2020HlgExtensionSupported() throws GlException {
        return isExtensionSupported(EXTENSION_COLORSPACE_BT2020_HLG);
    }

    public static boolean isBt2020PqExtensionSupported() throws GlException {
        if (Build.VERSION.SDK_INT >= 33) goto L5;
        return false;
    L5:
        if (isExtensionSupported(EXTENSION_COLORSPACE_BT2020_PQ) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isColorTransferSupported(int r3) throws GlException {
        if (r3 != 6) goto L7;
        return isBt2020PqExtensionSupported();
    L7:
        if (r3 == 7) goto L9;
        return true;
    L9:
        return isBt2020HlgExtensionSupported();
    }

    private static boolean isExtensionSupported(String r3) throws GlException {
        String r4 = EGL14.eglQueryString(getDefaultEglDisplay(), 12373);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.contains(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isProtectedContentExtensionSupported(Context r5) throws GlException {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 26) goto L5;
    L9:
        if (r3 >= 26) goto L14;
        if (r5.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance") == true) goto L14;
        return false;
    L14:
        return isExtensionSupported(EXTENSION_PROTECTED_CONTENT);
    L5:
        if ("samsung".equals(Build.MANUFACTURER) == false) goto L7;
    L8:
        return false;
    L7:
        if ("XT1650".equals(Build.MODEL) == false) goto L9;
        goto L8
    }

    public static boolean isSurfacelessContextExtensionSupported() throws GlException {
        return isExtensionSupported(EXTENSION_SURFACELESS_CONTEXT);
    }

    public static boolean isYuvTargetExtensionSupported() {
        if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT) == true) goto L14;
        String r3 = GLES20.glGetString(7939);
    L8:
        if (r3 != null) goto L10;
    L13:
        return false;
    L10:
        if (r3.contains(EXTENSION_YUV_TARGET) == false) goto L13;
        return true;
    L14:
        EGLDisplay r4 = getDefaultEglDisplay();     // Catch: GlException -> L6
        EGLContext r5 = createEglContext(r4);     // Catch: GlException -> L6
        createFocusedPlaceholderEglSurface(r5, r4);     // Catch: GlException -> L6
        r3 = GLES20.glGetString(7939);     // Catch: GlException -> L6
        destroyEglContext(r4, r5);     // Catch: GlException -> L6
    L6:
        return false;
    }

    @RequiresApi(24)
    public static ByteBuffer mapPixelBufferObject(int r3, int r4) throws GlException {
        GLES20.glBindBuffer(35051, r3);
        checkGlError();
        ByteBuffer r5 = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, r4, 1);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
        return r5;
    }

    @RequiresApi(24)
    public static void schedulePixelBufferRead(int r7, int r8, int r9, int r10) throws GlException {
        focusFramebufferUsingCurrentContext(r7, r8, r9);
        GLES20.glBindBuffer(35051, r10);
        checkGlError();
        GLES30.glReadBuffer(36064);
        GLES30.glReadPixels(0, 0, r8, r9, 6408, 5121, 0);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
    }

    public static void setTexture(int r3, Bitmap r4) throws GlException {
        assertValidTextureSize(r4.getWidth(), r4.getHeight());
        bindTexture(3553, r3, C.TEXTURE_MIN_FILTER_LINEAR);
        GLUtils.texImage2D(3553, 0, r4, 0);
        checkGlError();
    }

    public static void setToIdentity(float[] r3) {
        Matrix.setIdentityM(r3, 0);
    }

    public static void terminate(EGLDisplay r3) throws GlException {
        EGL14.eglReleaseThread();
        checkEglException("Error releasing thread");
        EGL14.eglTerminate(r3);
        checkEglException("Error terminating display");
    }

    @RequiresApi(24)
    public static void unmapPixelBufferObject(int r3) throws GlException {
        GLES20.glBindBuffer(35051, r3);
        checkGlError();
        GLES30.glUnmapBuffer(35051);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
    }

    private static FloatBuffer createBuffer(int r3) {
        return ByteBuffer.allocateDirect(r3 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static EGLContext createEglContext(EGLContext r3, EGLDisplay r4, @IntRange(from = 2, to = 3) int r5, int[] r6) throws GlException {
        boolean r7 = true;
        if (Arrays.equals(r6, EGL_CONFIG_ATTRIBUTES_RGBA_8888) == false) goto L5;
    L8:
        boolean r8 = true;
    L9:
        Preconditions.d(r8);
        if (r5 != 2) goto L12;
    L15:
        Preconditions.d(r7);
        EGLContext r9 = EGL14.eglCreateContext(r4, getEglConfig(r4, r6), r3, new int[]{12440, r5, 12344}, 0);
        if (r9 != null) goto L18;
    L21:
        EGL14.eglTerminate(r4);
        throw new GlException("eglCreateContext() failed to create a valid context. The device may not support EGL version " + r5);
    L18:
        if (r9.equals(EGL14.EGL_NO_CONTEXT) == true) goto L21;
        checkGlError();
        return r9;
    L12:
        if (r5 == 3) goto L15;
        r7 = false;
        goto L15
    L5:
        if (Arrays.equals(r6, EGL_CONFIG_ATTRIBUTES_RGBA_1010102) == true) goto L8;
        r8 = false;
        goto L9
    }

    public static int createTexture(int r3, int r4, boolean r5) throws GlException {
        if (r5 == false) goto L6;
        return createTextureUninitialized(r3, r4, 34842, 5131);
    L6:
        return createTextureUninitialized(r3, r4, 6408, 5121);
    }
}
