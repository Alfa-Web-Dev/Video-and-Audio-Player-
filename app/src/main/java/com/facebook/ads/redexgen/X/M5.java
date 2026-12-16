package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class M5 implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static byte[] A06;
    public static String[] A07;
    public static final int[] A08 = null;
    public SurfaceTexture A00;
    public EGLContext A01;
    public EGLDisplay A02;
    public EGLSurface A03;
    public final Handler A04;
    public final int[] A05;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 22);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A06 = new byte[]{-48, -46, -41, -82, -45, -38, -38, -34, -48, -82, -38, -39, -47, -44, -46, -117, -47, -52, -44, -41, -48, -49, -91, -117, -34, -32, -50, -50, -48, -34, -34, -88, -112, -51, -105, -117, -39, -32, -40, -82, -38, -39, -47, -44, -46, -34, -58, -101, -56, -88, -112, -49, -105, -117, -50, -38, -39, -47, -44, -46, -34, -58, -101, -56, -88, -112, -34, -99, -97, -92, 123, -86, -99, -103, -84, -99, 123, -89, -90, -84, -99, -80, -84, 88, -98, -103, -95, -92, -99, -100, -7, -5, 0, -41, 6, -7, -11, 8, -7, -28, -10, 9, -6, -6, -7, 6, -25, 9, 6, -6, -11, -9, -7, -76, -6, -11, -3, 0, -7, -8, -94, -92, -87, -124, -94, -79, -127, -90, -80, -83, -87, -98, -74, 93, -93, -98, -90, -87, -94, -95, -128, -126, -121, 100, -119, -124, -113, -124, 124, -121, -124, -107, -128, 59, -127, 124, -124, -121, -128, 127, -93, -91, -86, -117, -97, -87, -93, -127, -77, -80, -80, -93, -84, -78, 94, -92, -97, -89, -86, -93, -94, -100, -95, 124, -102, -93, -119, -102, -83, -87, -86, -89, -102, -88, 85, -101, -106, -98, -95, -102, -103, 99, 85, 122, -89, -89, -92, -89, 111, 85};
    }

    static {
        A07 = new String[]{"lHEUmbhnHbDqf9jIpOC7QME5k", "Ncc0e6Lf61n7f67vuL7LxSW2UpGbB3y4", "Do0lDsrRt7Bt2nUHFi6x4zRVTYRlNh8q", "5T19TwKvbyb1Z0bnsiS6nPJ8sWeZGlni", "riOI9xXq0YhJWAQP0wPGheJcFKtAr7wZ", "pwFNi0NtAro5jxbFyuoox4Iz4Ath1DVB", "gNcteiQ", "MBKxZ1Ew9y"};
        A05();
        A08 = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public M5(Handler r3) {
        this.A04 = r3;
        this.A05 = new int[1];
    }

    public static EGLConfig A00(EGLDisplay r14) {
        EGLConfig[] configs = new EGLConfig[1];
        int[] r12 = new int[1];
        boolean success = EGL14.eglChooseConfig(r14, A08, 0, configs, 0, 1, r12, 0);
        if (success == false) goto L15;
        if (r12[0] <= 0) goto L15;
        if (configs[0] == null) goto L15;
        EGLConfig r3 = configs[0];
        if (A07[0].length() == 6) goto L13;
        A07[1] = "FdU9nhcNF0FEgGWnnbFQuT53fRs5PBot";
        return r3;
    L13:
        throw new RuntimeException();
    L15:
        throw new M3(N1.A0n(A04(0, 67, 85), new Object[]{Boolean.valueOf(success), Integer.valueOf(r12[0]), configs[0]}), null);
    }

    public static EGLContext A01(EGLDisplay r5, EGLConfig r6, int r7) {
        if (r7 != 0) goto L8;
        int[] r3 = {12440, 2, 12344};
    L5:
        EGLContext r4 = EGL14.eglCreateContext(r5, r6, EGL14.EGL_NO_CONTEXT, r3, 0);
        if (r4 == null) goto L10;
        return r4;
    L10:
        throw new M3(A04(67, 23, 34), null);
    L8:
        r3 = new int[]{12440, 2, 12992, 1, 12344};
        goto L5
    }

    public static EGLDisplay A02() {
        EGLDisplay r3 = EGL14.eglGetDisplay(0);
        if (r3 == null) goto L10;
        int[] r4 = new int[2];
        boolean eglInitialized = EGL14.eglInitialize(r3, r4, 0, r4, 1);
        if (eglInitialized == false) goto L8;
        return r3;
    L8:
        throw new M3(A04(140, 20, 5), null);
    L10:
        throw new M3(A04(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 20, 39), null);
    }

    public static EGLSurface A03(EGLDisplay r5, EGLConfig r6, EGLContext r7, int r8) {
        if (r8 != 1) goto L11;
        EGLSurface r4 = EGL14.EGL_NO_SURFACE;
    L5:
        boolean r9 = EGL14.eglMakeCurrent(r5, r4, r4, r7);
        String[] r3 = A07;
        String r10 = r3[5];
        String r11 = r3[4];
        if (r10.charAt(18) == r11.charAt(18)) goto L20;
        A07[0] = "xrntSmi998AA9vI3V3XDLrsgx";
        if (r9 == false) goto L18;
        return r4;
    L18:
        throw new M3(A04(160, 21, 40), null);
    L20:
        throw new RuntimeException();
    L11:
        if (r8 != 2) goto L16;
        int[] pbufferAttributes = {12375, 1, 12374, 1, 12992, 1, 12344};
    L13:
        r4 = EGL14.eglCreatePbufferSurface(r5, r6, pbufferAttributes, 0);
        if (r4 != null) goto L5;
        throw new M3(A04(90, 30, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), null);
    L16:
        pbufferAttributes = new int[]{12375, 1, 12374, 1, 12344};
        goto L13
    }

    public static void A06(int[] r4) {
        GLES20.glGenTextures(1, r4, 0);
        int r5 = GLES20.glGetError();
        if (r5 != 0) goto L6;
        return;
    L6:
        throw new M3(A04(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 29, 31) + Integer.toHexString(r5), null);
    }

    public final SurfaceTexture A07() {
        return (SurfaceTexture) AbstractC1062Ln.A01(this.A00);
    }

    public final void A08() {
        this.A04.removeCallbacks(this);
    L25:
        th = move-exception;
        if (this.A03 != null) goto L29;
    L31:
        EGLContext r4 = this.A01;
        String[] r3 = A07;
        String r5 = r3[2];
        String r6 = r3[3];
        if (r5.charAt(17) == r6.charAt(17)) goto L37;
        if (r4 == null) goto L35;
    L34:
        EGL14.eglDestroyContext(this.A02, this.A01);
    L35:
        this.A02 = null;
        this.A01 = null;
        this.A03 = null;
        this.A00 = null;
        throw th;
    L37:
        String[] r7 = A07;
        r7[5] = "EwAhHbtQEuX5KWQXaSwbE8ikCiLqxrp6";
        r7[4] = "dc6GrG0lCFHF0xhkfrj5Em8Gqpe608ZQ";
        if (r4 == null) goto L35;
    L29:
        if (this.A03.equals(EGL14.EGL_NO_SURFACE) == true) goto L31;
        EGL14.eglDestroySurface(this.A02, this.A03);
        goto L31
    L4:
        if (this.A00 == null) goto L6;
        this.A00.release();     // Catch: Throwable -> L25
        GLES20.glDeleteTextures(1, this.A05, 0);     // Catch: Throwable -> L25
    L6:
        EGLSurface r8 = this.A03;
        String[] r9 = A07;
        String r10 = r9[2];
        String r11 = r9[3];
        if (r10.charAt(17) != r11.charAt(17)) goto L9;
        A07[1] = "H7NfP8zZOBcQuiJ7VpdOmaBCr8ZMGR45";
        if (r8 == null) goto L18;
        boolean r12 = this.A03.equals(EGL14.EGL_NO_SURFACE);
        String[] r13 = A07;
        String r14 = r13[2];
        String r15 = r13[3];
        if (r14.charAt(17) == r15.charAt(17)) goto L22;
        String[] r16 = A07;
        r16[2] = "OrgyMNOs01hKfdUuciAlGvqNPkvnXMlP";
        r16[3] = "uzjvcDhHL1UpxZs72i4mdi50b2ocuvvb";
        if (r12 == true) goto L18;
    L16:
        EGL14.eglDestroySurface(this.A02, this.A03);
        goto L18
    L22:
        A07[7] = "jrDX84OvsM";
        if (r12 == false) goto L16;
    L18:
        if (this.A01 == null) goto L20;
        EGL14.eglDestroyContext(this.A02, this.A01);
    L20:
        this.A02 = null;
        this.A01 = null;
        this.A03 = null;
        this.A00 = null;
        return;
    L9:
        throw new RuntimeException();
    }

    public final void A09(int r4) {
        this.A02 = A02();
        EGLConfig r3 = A00(this.A02);
        this.A01 = A01(this.A02, r3, r4);
        this.A03 = A03(this.A02, r3, this.A01, r4);
        A06(this.A05);
        this.A00 = new SurfaceTexture(this.A05[0]);
        this.A00.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture r3) {
        this.A04.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (this.A00 == null) goto L15;
        this.A00.updateTexImage();     // Catch: Throwable -> L10
        return;
    }
}
