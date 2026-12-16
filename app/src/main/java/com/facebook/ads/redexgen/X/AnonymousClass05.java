package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.05, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AnonymousClass05 extends AnonymousClass07 {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 50);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{-38, -50, 100, 100, 100, -61, -5, -17, -16, -6, -59, -84, -65, -80, -80, -81, -68, -50, -51, -47, -46, -60, -57, -42, -19, -17, -30, -29, -26, -11, -22, -36, -25, -40, -23, -40, -21, -26, -23, 31, 29, 32, 25, 14, 12, 31, 16, 15};
    }

    static {
        A01 = new String[]{"1v0pRZ4EZ2w", "vjP8jl5DzLDUdEkDIAXYqQdV2z2R6N9O", "XMQGLFY74Gi", "z5jlm0j8OFUT6MOfmnqz3pd5aKZTgkVU", "p7ZAfPZCP4ENy7MV30eHXsUvVBKZnXfa", "0V1midOWZRjkD1zVAF0zrX3VnEBgMPfa", "4mTJ1FPV9ndJNSa2yue4dOltog8", "GOTolrBuVVz8uV1jXLOAAvl8Hvpw"};
        A04();
    }

    public static final <T, A extends Appendable> A A00(Iterable<? extends T> r4, A r5, CharSequence r6, CharSequence r7, CharSequence r8, int r9, CharSequence r10, InterfaceC05610m<? super T, ? extends CharSequence> r11) {
        C1g.A09(r4, A01(5, 6, 85));
        C1g.A09(r5, A01(11, 6, 24));
        C1g.A09(r6, A01(30, 9, 69));
        C1g.A09(r7, A01(24, 6, 75));
        C1g.A09(r8, A01(17, 7, 44));
        C1g.A09(r10, A01(39, 9, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        r5.append(r7);
        int r3 = 0;
        Iterator<? extends T> r12 = r4.iterator();
    L4:
        if (r12.hasNext() == false) goto L11;
        T r13 = r12.next();
        r3 = r3 + 1;
        if (r3 <= 1) goto L8;
        r5.append(r6);
    L8:
        if (r9 < 0) goto L10;
        if (r3 > r9) goto L11;
    L10:
        C1Y.A0A(r5, r13, r11);
    L11:
        if (r9 < 0) goto L14;
        if (r3 <= r9) goto L14;
        r5.append(r10);
    L14:
        r5.append(r8);
        return r5;
    }

    public static final <T> String A02(Iterable<? extends T> r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, InterfaceC05610m<? super T, ? extends CharSequence> r10) {
        C1g.A09(r4, A01(5, 6, 85));
        C1g.A09(r5, A01(30, 9, 69));
        C1g.A09(r6, A01(24, 6, 75));
        C1g.A09(r7, A01(17, 7, 44));
        C1g.A09(r9, A01(39, 9, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        return ((StringBuilder) A00(r4, new StringBuilder(), r5, r6, r7, r8, r9, r10)).toString();
    }

    public static /* synthetic */ String A03(Iterable r4, String r5, String r6, String r7, int r8, String r9, InterfaceC05610m r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L5;
        r5 = A01(0, 2, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
    L5:
        int r3 = r11 & 2;
        String r13 = A01(0, 0, 27);
        if (r3 == 0) goto L9;
        r6 = r13;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r7 = r13;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r8 = -1;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r9 = A01(2, 3, 4);
    L18:
        if ((r11 & 32) == 0) goto L21;
        r10 = null;
    L21:
        if (A01[1].charAt(0) == 'Y') goto L25;
        A01[3] = "CLjae6322Y65QZcxw1xHxIHFcH92cReV";
        return A02(r4, r5, r6, r7, r8, r9, r10);
    L25:
        throw new RuntimeException();
    }
}
