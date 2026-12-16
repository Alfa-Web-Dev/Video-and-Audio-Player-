package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class XZ {
    public static Constructor<?> A00;
    public static Constructor<?> A01;
    public static Method A02;
    public static Method A03;
    public static Method A04;
    public static byte[] A05;
    public static String[] A06;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A05 = new byte[]{-53, -34, -46, -43, -51, -48, -36, -38, -101, -45, -50, -48, -46, -49, -36, -36, -40, -101, -50, -47, -32, -101, -50, -37, -47, -33, -36, -42, -47, -27, -101, -38, -46, -47, -42, -50, -96, -101, -46, -27, -36, -35, -39, -50, -26, -46, -33, -101, -46, -45, -45, -46, -48, -31, -101, -79, -46, -45, -50, -30, -39, -31, -61, -42, -47, -46, -36, -77, -33, -50, -38, -46, -67, -33, -36, -48, -46, -32, -32, -36, -33, -111, -77, -50, -48, -31, -36, -33, -26, -111, -81, -30, -42, -39, -47, -46, -33, -35, -23, -25, -88, -32, -37, -35, -33, -36, -23, -23, -27, -88, -37, -34, -19, -88, -37, -24, -34, -20, -23, -29, -34, -14, -88, -25, -33, -34, -29, -37, -83, -88, -33, -14, -23, -22, -26, -37, -13, -33, -20, -88, -33, -32, -32, -33, -35, -18, -88, -51, -35, -37, -26, -33, -69, -24, -34, -52, -23, -18, -37, -18, -33, -50, -20, -37, -24, -19, -32, -23, -20, -25, -37, -18, -29, -23, -24, -98, -68, -17, -29, -26, -34, -33, -20, 54, 40, 55, 21, 50, 55, 36, 55, 44, 50, 49, 7, 40, 42, 53, 40, 40, 54};
    }

    static {
        A06 = new String[]{"eu05oA", "WfEYyrkWKDczQQs6EpnQVx6r1PNsdBuZ", "6mDWkQ", "K9Z6hG9phcTLRo9VVn8qo09aG4zNy8oH", "9i09uX", "07ACxvvx6ucHgjW2fwcJ87I6TEHnGEba", "IwREdo", "Q8Or3ZDZqxr9uSZLNEJjFVWmMNJoCXAt"};
        A03();
    }

    public static M6 A00(float r5) throws Exception {
        A04();
        Object r3 = A00.newInstance(new Object[0]);
        A04.invoke(r3, new Object[]{Float.valueOf(r5)});
        Object builder = A02.invoke(r3, new Object[0]);
        AbstractC1062Ln.A01(builder);
        return null;
    }

    public static N3 A01() throws Exception {
        A04();
        Object r3 = A01.newInstance(new Object[0]);
        Object builder = A03.invoke(r3, new Object[0]);
        AbstractC1062Ln.A01(builder);
        return null;
    }

    @EnsuresNonNull
    public static void A04() throws Exception {
        Constructor<?> r5 = A00;
        String r4 = A02(0, 5, 30);
        String[] r3 = A06;
        if (r3[0].length() != r3[6].length()) goto L5;
        String[] r6 = A06;
        r6[1] = "gyse3TwgdjTT9qQRFr8wU78EOVzUblV4";
        r6[5] = "qxnLeXUToHQSBEhPoOa1VGuM8Ct96GN6";
        if (r5 == null) goto L16;
        Method r7 = A04;
        String[] r8 = A06;
        if (r8[4].length() != r8[2].length()) goto L11;
        String[] r9 = A06;
        r9[1] = "7nBN6UpD5k1MY1LIXOsSDDGZY9iU4q4R";
        r9[5] = "XcRWRbcFW5xJRfg3Zi177agndEK16bFi";
        if (r7 == null) goto L16;
        if (A02 == null) goto L16;
    L18:
        if (A01 != null) goto L20;
    L21:
        Class<?> r10 = Class.forName(A02(5, 92, 34));
        A01 = r10.getConstructor(new Class[0]);
        A03 = r10.getMethod(r4, new Class[0]);
        return;
    L20:
        if (A03 == null) goto L21;
        return;
    L11:
        throw new RuntimeException();
    L16:
        Class<?> r11 = Class.forName(A02(97, 86, 47));
        A00 = r11.getConstructor(new Class[0]);
        Class<?> scaleAndRotateTransformationBuilderClass = Float.TYPE;
        A04 = r11.getMethod(A02(WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 18, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), new Class[]{scaleAndRotateTransformationBuilderClass});
        A02 = r11.getMethod(r4, new Class[0]);
        goto L18
    L5:
        throw new RuntimeException();
    }
}
