package com.facebook.ads.androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.N1;
import com.facebook.ads.redexgen.X.XT;
import com.facebook.ads.redexgen.X.XU;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class DummySurface extends Surface {
    public static int A03;
    public static boolean A04;
    public static byte[] A05;
    public boolean A00;
    public final boolean A01;
    public final XU A02;

    static {
        A04();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 46);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A05 = new byte[]{-58, -56, -51, -32, -58, -39, -43, -32, -15, -13, -16, -11, -26, -28, -11, -26, -27, -32, -28, -16, -17, -11, -26, -17, -11, -82, -80, -75, -56, -76, -79, -69, -56, -36, -34, -37, -49, -54, -52, -50, -43, -50, -36, -36, -56, -52, -40, -41, -35, -50, -31, -35, -84, -59, -54, -52, -57, -57, -58, -55, -53, -68, -69, 119, -57, -55, -64, -58, -55, 119, -53, -58, 119, -104, -89, -96, 119, -61, -68, -51, -68, -61, 119, -120, -114, -21, -25, -60, -55, -56, -61, -100, -87, -97, -83, -86, -92, -97, 105, -93, -100, -83, -97, -78, -100, -83, -96, 105, -79, -83, 105, -93, -92, -94, -93, -102, -85, -96, -83, -95, -86, -83, -88, -100, -87, -98, -96, -91, -109, -97, -91, -89, -96, -103};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static synchronized boolean A05(Context r4) {
        monitor-enter(DummySurface.class);
        boolean r3 = true;
        if (A04 == false) goto L7;
    L11:
        if (A03 != 0) goto L15;
        r3 = false;
    L15:
        monitor-exit(DummySurface.class);
        return r3;
    L7:
        if (N1.A02 >= 24) goto L9;
        int r5 = 0;
    L10:
        A03 = r5;     // Catch: Throwable -> L17
        A04 = true;     // Catch: Throwable -> L17
        goto L11
    L9:
        r5 = A00(r4);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public DummySurface(XU r3, SurfaceTexture r4, boolean r5) {
        super(r4);
        this.A02 = r3;
        this.A01 = r5;
    }

    public /* synthetic */ DummySurface(XU r3, SurfaceTexture r4, boolean r5, XT r6) {
        this(r3, r4, r5);
    }

    public static int A00(Context r5) {
        if (N1.A02 >= 26) goto L10;
        if (A02(127, 7, 4).equals(N1.A05) == false) goto L7;
    L8:
        return 0;
    L7:
        if (A02(85, 6, 101).equals(N1.A06) == true) goto L8;
    L10:
        if (N1.A02 < 26) goto L12;
    L14:
        String r3 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r3 != null) goto L18;
        return 0;
    L18:
        if (r3.contains(A02(0, 25, 83)) == true) goto L21;
        return 0;
    L21:
        if (r3.contains(A02(25, 27, 59)) == false) goto L24;
        return 1;
    L24:
        return 2;
    L12:
        if (r5.getPackageManager().hasSystemFeature(A02(91, 36, 13)) == true) goto L14;
        return 0;
    }

    public static DummySurface A01(Context r3, boolean r4) {
        A03();
        int r5 = 0;
        if (r4 == true) goto L5;
    L6:
        boolean r6 = true;
    L7:
        AbstractC1062Ln.A08(r6);
        XU r7 = new XU();
        if (r4 == false) goto L11;
        r5 = A03;
    L11:
        return r7.A04(r5);
    L5:
        if (A05(r3) == true) goto L6;
        r6 = false;
        goto L7
    }

    public static void A03() {
        if (N1.A02 < 17) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException(A02(52, 33, 41));
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        XU r3 = this.A02;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.A00 == true) goto L7;
        this.A02.A05();     // Catch: Throwable -> L9
        this.A00 = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L9
    }
}
