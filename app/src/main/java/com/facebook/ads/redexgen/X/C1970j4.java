package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1970j4 {
    public static byte[] A09;
    public static String[] A0A;
    public int A00;
    public C1969j3 A01;
    public ArrayList<AbstractC1980jE> A02;
    public int A03;
    public AbstractC1978jC A04;
    public final ArrayList<AbstractC1980jE> A05;
    public final ArrayList<AbstractC1980jE> A06;
    public final List<AbstractC1980jE> A07;
    public final /* synthetic */ C7N A08;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 58);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A09 = new byte[]{-91, -18, -8, -58, -7, -7, -26, -24, -19, -22, -23, -65, -59, -32, 39, 30, 30, 43, 29, 44, -14, -53, -48, -62, -21, 22, 7, 15, -62, 5, 17, 23, 16, 22, -36, -38, -33, 36, 37, 18, 37, 22, -21, -120, 122, -83, -50, -69, -50, -65, 122, -61, -50, -65, -57, 122, -67, -55, -49, -56, -50, 122, -61, -51, 122, -13, 17, 28, 28, 21, 20, -48, 35, 19, 34, 17, 32, -48, 38, 25, 21, 39, -48, 39, 25, 36, 24, -48, 17, 30, -48, 25, 30, 38, 17, 28, 25, 20, -48, 38, 25, 21, 39, -34, -48, -7, 30, 38, 17, 28, 25, 20, -48, 38, 25, 21, 39, 35, -48, 19, 17, 30, 30, 31, 36, -48, 18, 21, -48, 34, 21, 37, 35, 21, 20, -48, 22, 34, 31, 29, -48, 35, 19, 34, 17, 32, -36, -48, 36, 24, 21, 41, -48, 35, 24, 31, 37, 28, 20, -48, 34, 21, 18, 31, 37, 30, 20, -48, 22, 34, 31, 29, -48, 34, 21, 19, 41, 19, 28, 21, 34, -48, 32, 31, 31, 28, -34, -13, 24, 13, 25, 24, 29, 19, 29, 30, 15, 24, 13, 35, -54, 14, 15, 30, 15, 13, 30, 15, 14, -40, -54, -13, 24, 32, 11, 22, 19, 14, -54, 19, 30, 15, 23, -54, 26, 25, 29, 19, 30, 19, 25, 24, -54, -125, -88, -99, -87, -88, -83, -93, -83, -82, -97, -88, -99, -77, 90, -98, -97, -82, -97, -99, -82, -97, -98, 104, 90, -125, -88, -80, -101, -90, -93, -98, 90, -80, -93, -97, -79, 90, -94, -87, -90, -98, -97, -84, 90, -101, -98, -101, -86, -82, -97, -84, 90, -86, -87, -83, -93, -82, -93, -87, -88, -73, -36, -28, -49, -38, -41, -46, -114, -41, -30, -45, -37, -114, -34, -35, -31, -41, -30, -41, -35, -36, -114, -36, -20, -5, -22, -7, -7, -18, -19, -87, -8, -5, -87, -22, -3, -3, -22, -20, -15, -18, -19, -87, -1, -14, -18, 0, -4, -87, -10, -22, 2, -87, -9, -8, -3, -87, -21, -18, -87, -5, -18, -20, 2, -20, -11, -18, -19, -73, -87, -14, -4, -36, -20, -5, -22, -7, -61, -102, -77, -74, 102, -86, -85, -70, -89, -87, -82, -85, -86, 102, -68, -81, -85, -67, 102, -71, -82, -75, -69, -78, -86, 102, -88, -85, 102, -72, -85, -77, -75, -68, -85, -86, 102, -84, -72, -75, -77, 102, -104, -85, -87, -65, -87, -78, -85, -72, -100, -81, -85, -67, 102, -88, -85, -84, -75, -72, -85, 102, -81, -70, 102, -87, -89, -76, 102, -88, -85, 102, -72, -85, -87, -65, -87, -78, -85, -86, -128, 102, -38, -8, -1, -17, -12, -19, -90, -6, -11, -90, -8, -21, -23, -1, -23, -14, -21, -90, -25, -12, -90, -17, -19, -12, -11, -8, -21, -22, -90, -4, -17, -21, -3, -90, -18, -11, -14, -22, -21, -8, -76, -90, -33, -11, -5, -90, -7, -18, -11, -5, -14, -22, -90, -20, -17, -8, -7, -6, -90, -23, -25, -14, -14, -90, -7, -6, -11, -10, -49, -19, -12, -11, -8, -17, -12, -19, -36, -17, -21, -3, -82, -4, -17, -21, -3, -81, -90, -24, -21, -20, -11, -8, -21, -90, -23, -25, -14, -14, -17, -12, -19, -90, -8, -21, -23, -1, -23, -14, -21, -76, -78, -80, -65, -95, -76, -80, -62, -111, -70, -67, -101, -70, -66, -76, -65, -76, -70, -71, -116, -71, -81, -97, -60, -69, -80, -66, -61, -53, -74, -63, -66, -71, 117, -59, -60, -56, -66, -55, -66, -60, -61, 117, -28, -39, -15, -25, -19, -20, -104, -31, -26, -36, -35, -16, -104, -21, -32, -25, -19, -28, -36, -104, -26, -25, -20, -104, -38, -35, -104, -91, -87, -104, -39, -34, -20, -35, -22, -104, -19, -26, -32, -31, -36, -31, -26, -33, -104, -39, -104, -18, -31, -35, -17, -78, -12, -13, -37, -18, -22, -4, -41, -22, -24, -2, -24, -15, -22, -23};
    }

    static {
        A0A = new String[]{"ulA9tMpXJ0Fgz3L6", "kmBp6JcSqPlb9eogqvbvj6g5ppHVaWSS", "klPqAM4BpBJNr6xIOjiQhoS6UO4TrOHS", "7VyM9GgXJuu8YzSYQI3HrMroeBYRJajD", "jF2bnw6E6wYHKm8plX11kYiLrSAbSJmD", "6pBnRch9VxXRPJwtqH0gd323b09mKXXU", "Clk2oRExhn8z5HC1wWkAqM8aEwWEfAA8", "Myq33IQdIYqIzBMhSJhfspyke76FBM0c"};
        A05();
    }

    public C1970j4(C7N r3) {
        this.A08 = r3;
        this.A05 = new ArrayList();
        this.A02 = null;
        this.A06 = new ArrayList();
        this.A07 = Collections.unmodifiableList(this.A05);
        this.A03 = 2;
        this.A00 = 2;
    }

    private final View A00(int r3, boolean r4) {
        return A0J(r3, r4, Long.MAX_VALUE).A0H;
    }

    private final AbstractC1980jE A01(int r11) {
        if (this.A02 == null) goto L6;
        int r8 = this.A02.size();
        if (r8 == 0) goto L6;
        int r3 = 0;
    L9:
        if (r3 >= r8) goto L18;
        AbstractC1980jE r4 = this.A02.get(r3);
        if (r4.A0t() == true) goto L16;
        int i3 = r4.A0T();
        if (i3 != r11) goto L16;
        r4.A0e(32);
        return r4;
    L16:
        r3 = r3 + 1;
        goto L9
    L18:
        if (this.A08.A04.A0O() == false) goto L32;
        int r5 = this.A08.A00.A0D(r11);
        if (r5 <= 0) goto L32;
        int offsetPosition = this.A08.A04.A0B();
        if (r5 >= offsetPosition) goto L32;
        long r6 = this.A08.A04.A0D(r5);
        int r7 = 0;
    L24:
        if (r7 >= r8) goto L32;
        AbstractC1980jE r9 = this.A02.get(r7);
        if (r9.A0t() == true) goto L31;
        if (r9.A0V() != r6) goto L31;
        r9.A0e(32);
        return r9;
    L31:
        r7 = r7 + 1;
    L32:
        return null;
    L6:
        return null;
    }

    private final AbstractC1980jE A02(int r6, boolean r7) {
        int r3 = this.A05.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L17;
        AbstractC1980jE r5 = this.A05.get(r4);
        if (r5.A0t() == true) goto L16;
        int scrapCount = r5.A0T();
        if (scrapCount != r6) goto L16;
        if (r5.A0m() == true) goto L16;
        if (this.A08.A0s.A09 == true) goto L14;
        if (r5.A0n() == true) goto L16;
    L14:
        r5.A0e(32);
        return r5;
    L16:
        r4 = r4 + 1;
        goto L3
    L17:
        if (r7 == true) goto L26;
        View r8 = this.A08.A01.A08(r6);
        if (r8 == null) goto L26;
        AbstractC1980jE r9 = C7N.A0F(r8);
        this.A08.A01.A0G(r8);
        int r10 = this.A08.A01.A07(r8);
        if (r10 == (-1)) goto L25;
        this.A08.A01.A0C(r10);
        A0X(r8);
        r9.A0e(8224);
        return r9;
    L25:
        throw new IllegalStateException(A04(TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR, 52, 62) + r9 + this.A08.A1L());
    L26:
        int r11 = this.A06.size();
        int i3 = 0;
    L27:
        if (i3 >= r11) goto L36;
        AbstractC1980jE r12 = this.A06.get(i3);
        if (r12.A0m() == true) goto L35;
        int scrapCount2 = r12.A0T();
        if (scrapCount2 != r6) goto L35;
        if (r7 == true) goto L34;
        this.A06.remove(i3);
    L34:
        return r12;
    L35:
        i3 = i3 + 1;
        goto L27
    L36:
        return null;
    }

    private final AbstractC1980jE A03(long r8, int r10, boolean r11) {
        int count = this.A05.size();
        int r4 = count - 1;
    L3:
        if (r4 < 0) goto L19;
        AbstractC1980jE r3 = this.A05.get(r4);
        if (r3.A0V() != r8) goto L18;
        if (r3.A0t() == true) goto L18;
        int count2 = r3.A0S();
        if (r10 == count2) goto L10;
        if (r11 == true) goto L18;
        this.A05.remove(r4);
        this.A08.removeDetachedView(r3.A0H, false);
        A0W(r3.A0H);
        goto L18
    L10:
        r3.A0e(32);
        if (r3.A0n() == false) goto L47;
        C7N r5 = this.A08;
        int i3 = A0A[4].charAt(3);
        if (i3 != 98) goto L15;
        A0A[0] = "q3aWXTgT7NsVf007";
        if (r5.A0s.A07() == true) goto L47;
        String[] r6 = A0A;
        String r7 = r6[2];
        String r9 = r6[1];
        int cacheSize = r7.charAt(0);
        int count3 = r9.charAt(0);
        if (cacheSize == count3) goto L48;
        A0A[4] = "NC6bFXUosLdTEwJsXrsHGkbXBsQUMG7q";
        r3.A0f(2, 14);
        goto L47
    L48:
        String[] r12 = A0A;
        r12[2] = "kBSMDIkt47Rx4hHhTamY1xnSrMWRxYxp";
        r12[1] = "kToZLwND7zKVFlbtf8XZb6UwHA5zPLAu";
        r3.A0f(2, 14);
    L15:
        throw new RuntimeException();
    L47:
        return r3;
    L18:
        r4 = r4 - 1;
        goto L3
    L19:
        int count4 = this.A06.size();
        int r13 = count4 - 1;
    L21:
        if (r13 < 0) goto L51;
        AbstractC1980jE r14 = this.A06.get(r13);
        if (r14.A0V() != r8) goto L41;
        int r15 = r14.A0S();
        int cacheSize2 = A0A[0].length();
        if (cacheSize2 == 16) goto L34;
        String[] r16 = A0A;
        r16[7] = "lrD7iCy3KBiO8gA6PsFToJiVZrW1xMAl";
        r16[6] = "amz9CZtibeJcU8bEqG7a4ZYgRNeZgxWk";
        if (r10 == r15) goto L28;
    L37:
        if (r11 == true) goto L41;
        A07(r13);
        String[] r17 = A0A;
        String r18 = r17[2];
        String r19 = r17[1];
        int cacheSize3 = r18.charAt(0);
        int count5 = r19.charAt(0);
        if (cacheSize3 != count5) goto L15;
        A0A[4] = "2lrbY7WLbUziAPe6QkcwvBQ2VEr9QFta";
        return null;
    L28:
        if (r11 == true) goto L32;
        ArrayList<AbstractC1980jE> r20 = this.A06;
        String[] r21 = A0A;
        String r22 = r21[5];
        String r23 = r21[3];
        int cacheSize4 = r22.charAt(0);
        int count6 = r23.charAt(0);
        if (cacheSize4 == count6) goto L33;
        String[] r24 = A0A;
        r24[5] = "or4YmCu0ppqzW1VFAnuQtpcwvOCNSyKL";
        r24[3] = "x7G8xrEgau2heO3LEdjWfX9qC3RDyC0d";
        r20.remove(r13);
        goto L32
    L33:
        r20.remove(r13);
    L32:
        return r14;
    L34:
        String[] r25 = A0A;
        r25[2] = "kYzWBiiTSiU3KogqfJ4EJctPAodLTQqF";
        r25[1] = "kIBKgO4naDZyukeXVXxcwMENrZxoY36q";
        if (r10 != r15) goto L37;
    L41:
        r13 = r13 - 1;
        goto L21
    L51:
        return null;
    }

    private final void A06() {
        int count = this.A06.size();
        int count2 = count - 1;
    L3:
        if (count2 < 0) goto L5;
        A07(count2);
        count2 = count2 - 1;
        goto L3
    L5:
        this.A06.clear();
        if (C7N.A11() == false) goto L10;
        this.A08.A02.A02();
        return;
    }

    private final void A07(int r3) {
        A0e(this.A06.get(r3), true);
        this.A06.remove(r3);
    }

    private void A08(ViewGroup r7, boolean r8) {
        int r5 = r7.getChildCount() - 1;
    L3:
        if (r5 < 0) goto L12;
        View r3 = r7.getChildAt(r5);
        if ((r3 instanceof ViewGroup) == false) goto L9;
        String[] r4 = A0A;
        String r6 = r4[7];
        String r9 = r4[6];
        int r10 = r6.charAt(8);
        int i3 = r9.charAt(8);
        if (r10 == i3) goto L11;
        A0A[4] = "0ZJbYELQTNKw4GYvMFOIJ2JFgvUoupt2";
        A08((ViewGroup) r3, true);
        goto L9
    L11:
        throw new RuntimeException();
    L9:
        r5 = r5 - 1;
        goto L3
    L12:
        if (r8 == true) goto L15;
        return;
    L15:
        if (r7.getVisibility() != 4) goto L18;
        r7.setVisibility(0);
        r7.setVisibility(4);
        return;
    L18:
        int visibility = r7.getVisibility();
        r7.setVisibility(4);
        r7.setVisibility(visibility);
    }

    private void A09(AbstractC1980jE r3) {
        if (this.A08.A1x() == false) goto L11;
        View r4 = r3.A0H;
        if (AbstractC1882hb.A00(r4) != 0) goto L8;
        AbstractC1882hb.A09(r4, 1);
    L8:
        if (AbstractC1882hb.A0F(r4) == true) goto L12;
        r3.A0e(16384);
        AbstractC1882hb.A0B(r4, this.A08.A09.A0A());
        return;
    L12:
        return;
    }

    private void A0A(AbstractC1980jE r3) {
        if ((r3.A0H instanceof ViewGroup) == false) goto L6;
        A08((ViewGroup) r3.A0H, false);
        return;
    }

    private final void A0B(AbstractC1980jE r4) {
        if (0 == 0) goto L7;
        throw new NullPointerException(A04(656, 14, 75));
    L7:
        if (this.A08.A04 == null) goto L10;
        this.A08.A04.A0K(r4);
    L10:
        if (this.A08.A0s == null) goto L13;
        this.A08.A0t.A0B(r4);
        return;
    }

    private final boolean A0C(AbstractC1980jE r7) {
        if (r7.A0n() == false) goto L7;
        return this.A08.A0s.A07();
    L7:
        if (r7.A03 < 0) goto L23;
        if (r7.A03 >= this.A08.A04.A0B()) goto L23;
        if (this.A08.A0s.A07() == true) goto L16;
        int r3 = this.A08.A04.A0C(r7.A03);
        int type = r7.A0S();
        if (r3 == type) goto L16;
        return false;
    L16:
        if (this.A08.A04.A0O() == true) goto L18;
        return true;
    L18:
        if (r7.A0V() != this.A08.A04.A0D(r7.A03)) goto L24;
        return true;
    L24:
        return false;
    L23:
        throw new IndexOutOfBoundsException(A04(233, 60, 0) + r7 + this.A08.A1L());
    }

    private boolean A0D(AbstractC1980jE r10, int r11, int r12, long startBindNs) {
        r10.A08 = this.A08;
        int r4 = r10.A0S();
        long r5 = this.A08.getNanoTime();
        if (startBindNs == Long.MAX_VALUE) goto L12;
        C1969j3 r3 = this.A01;
        String[] r6 = A0A;
        String r7 = r6[5];
        String r8 = r6[3];
        int r9 = r7.charAt(0);
        int viewType = r8.charAt(0);
        if (r9 == viewType) goto L11;
        A0A[0] = "We3abAYlnqMpJzTP";
        if (r3.A0A(r4, r5, startBindNs) == true) goto L12;
        return false;
    L11:
        throw new RuntimeException();
    L12:
        this.A08.A04.A0L(r10, r11);
        long r13 = this.A08.getNanoTime();
        this.A01.A05(r10.A0S(), r13 - r5);
        A09(r10);
        if (this.A08.A0s.A07() == false) goto L17;
        r10.A04 = r12;
        return true;
    L17:
        return true;
    }

    public final int A0E() {
        return this.A05.size();
    }

    public final int A0F(int r5) {
        if (r5 < 0) goto L15;
        C7N r3 = this.A08;
        if (A0A[0].length() != 16) goto L6;
        A0A[0] = "3KxCBQFQ0qPnaRqJ";
        if (r5 >= r3.A0s.A03()) goto L15;
        if (this.A08.A0s.A07() == true) goto L13;
        return r5;
    L13:
        return this.A08.A00.A0D(r5);
    L6:
        throw new RuntimeException();
    L15:
        throw new IndexOutOfBoundsException(A04(587, 17, 27) + r5 + A04(43, 22, 32) + this.A08.A0s.A03() + this.A08.A1L());
    }

    public final View A0G(int r3) {
        return this.A05.get(r3).A0H;
    }

    public final View A0H(int r3) {
        return A00(r3, false);
    }

    public final C1969j3 A0I() {
        if (this.A01 != null) goto L6;
        this.A01 = new C1969j3();
    L6:
        return this.A01;
    }

    public final AbstractC1980jE A0J(int r21, boolean r22, long r23) {
        if (r21 < 0) goto L114;
        if (r21 >= this.A08.A0s.A03()) goto L114;
        boolean r7 = false;
        AbstractC1980jE r9 = null;
        boolean fromScrapOrHiddenOrCache = this.A08.A0s.A07();
        boolean r3 = true;
        if (fromScrapOrHiddenOrCache == false) goto L12;
        r9 = A01(r21);
        if (r9 == null) goto L43;
        r7 = true;
        goto L12
    L43:
        r7 = false;
    L12:
        if (r9 != null) goto L24;
        r9 = A02(r21, r22);
        if (r9 == null) goto L24;
        boolean fromScrapOrHiddenOrCache2 = A0C(r9);
        if (fromScrapOrHiddenOrCache2 == true) goto L42;
        if (r22 == true) goto L22;
        r9.A0e(4);
        boolean fromScrapOrHiddenOrCache3 = r9.A0o();
        if (fromScrapOrHiddenOrCache3 == false) goto L39;
        this.A08.removeDetachedView(r9.A0H, false);
        r9.A0d();
    L21:
        A0c(r9);
        goto L22
    L39:
        boolean fromScrapOrHiddenOrCache4 = r9.A0t();
        if (fromScrapOrHiddenOrCache4 == false) goto L21;
        r9.A0Z();
    L22:
        r9 = null;
        goto L24
    L42:
        r7 = true;
    L24:
        if (r9 != null) goto L67;
        int r5 = this.A08.A00.A0D(r21);
        if (r5 < 0) goto L60;
        if (r5 >= this.A08.A04.A0B()) goto L60;
        int r15 = this.A08.A04.A0C(r5);
        boolean fromScrapOrHiddenOrCache5 = this.A08.A04.A0O();
        if (fromScrapOrHiddenOrCache5 == false) goto L34;
        r9 = A03(this.A08.A04.A0D(r5), r15, r22);
        if (r9 == null) goto L34;
        r9.A03 = r5;
        r7 = true;
    L34:
        if (r9 == null) goto L36;
    L44:
        if (r9 != null) goto L50;
        r9 = A0I().A03(r15);
        if (r9 == null) goto L50;
        r9.A0b();
        boolean fromScrapOrHiddenOrCache6 = C7N.A1C;
        if (fromScrapOrHiddenOrCache6 == false) goto L50;
        A0A(r9);
    L50:
        if (r9 != null) goto L67;
        long r16 = this.A08.getNanoTime();
        if (r23 == Long.MAX_VALUE) goto L61;
        boolean fromScrapOrHiddenOrCache7 = this.A01.A0B(r15, r16, r23);
        if (fromScrapOrHiddenOrCache7 == true) goto L61;
        String[] r4 = A0A;
        if (r4[7].charAt(8) == r4[6].charAt(8)) goto L83;
        A0A[4] = "fdYbLns5cH4Uqi6qZhk44zURNmgZymnf";
        return null;
    L83:
        throw new RuntimeException();
    L61:
        r9 = this.A08.A04.A0E(this.A08, r15);
        boolean fromScrapOrHiddenOrCache8 = C7N.A11();
        if (fromScrapOrHiddenOrCache8 == false) goto L66;
        C7N r6 = C7N.A0H(r9.A0H);
        if (r6 == null) goto L66;
        r9.A09 = new WeakReference(r6);
    L66:
        this.A01.A06(r15, this.A08.getNanoTime() - r16);
        goto L67
    L36:
        if (0 == 0) goto L44;
        throw new NullPointerException(A04(TTAdConstant.STYLE_SIZE_RADIO_9_16, 25, 17));
    L60:
        throw new IndexOutOfBoundsException(A04(WebmConstants.MkvEbmlElement.CUE_POINT, 46, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE) + r21 + A04(13, 8, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE) + r5 + A04(35, 8, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) + this.A08.A0s.A03() + this.A08.A1L());
    L67:
        if (r7 == true) goto L69;
    L75:
        boolean r8 = false;
        if (this.A08.A0s.A07() == false) goto L101;
        if (r9.A0l() == false) goto L101;
        r9.A04 = r21;
    L80:
        View r10 = r9.A0H;
        if (A0A[4].charAt(3) != 'b') goto L83;
        String[] r11 = A0A;
        r11[5] = "ymmTOXtQojU6rRVoJMbBfUBDtyf096Lh";
        r11[3] = "VCdUEMmmzbvfUZbBbNepcELfQrdDFyYX";
        ViewGroup.LayoutParams r12 = r10.getLayoutParams();
        if (r12 != null) goto L94;
        C1963ix r13 = (C1963ix) this.A08.generateDefaultLayoutParams();
        r9.A0H.setLayoutParams(r13);
    L87:
        r13.A00 = r9;
        if (r7 == false) goto L92;
        if (r8 == false) goto L92;
    L90:
        r13.A02 = r3;
        return r9;
    L92:
        r3 = false;
        goto L90
    L94:
        if (this.A08.checkLayoutParams(r12) == true) goto L99;
        ViewGroup.LayoutParams r14 = this.A08.generateLayoutParams(r12);
        String[] r17 = A0A;
        if (r17[2].charAt(0) != r17[1].charAt(0)) goto L83;
        String[] r18 = A0A;
        r18[2] = "kqh2PWeHxAL2DpvJL4iRMn0O7hIhaGbv";
        r18[1] = "kmhB7ilmrFE2abkLd0sKBmmWm2mWDiPj";
        r13 = (C1963ix) r14;
        r9.A0H.setLayoutParams(r13);
        goto L87
    L99:
        r13 = (C1963ix) r12;
    L101:
        if (r9.A0l() == false) goto L108;
        boolean r19 = r9.A0r();
        String[] r20 = A0A;
        if (r20[7].charAt(8) == r20[6].charAt(8)) goto L111;
        A0A[0] = "CFgmPUuP3iY97c6j";
        if (r19 == true) goto L108;
    L107:
        if (r9.A0m() == false) goto L80;
    L111:
        if (r19 == false) goto L107;
    L108:
        int r110 = this.A08.A00.A0D(r21);
        String[] r24 = A0A;
        if (r24[5].charAt(0) == r24[3].charAt(0)) goto L83;
        String[] r25 = A0A;
        r25[7] = "X7QTRdk7uAM61axx4OEln6Aqdeva9JgC";
        r25[6] = "2m6xaCXVB1m17nX7qirmFmeuDGGSO6lD";
        r8 = A0D(r9, r110, r21, r23);
        goto L80
    L69:
        if (this.A08.A0s.A07() == true) goto L75;
        if (r9.A0v(8192) == false) goto L75;
        r9.A0f(0, 8192);
        if (this.A08.A0s.A0C == false) goto L75;
        int changeFlags = AbstractC1958is.A06(r9);
        C1957ir info = this.A08.A05.A0F(this.A08.A0s, r9, changeFlags | 4096, r9.A0W());
        this.A08.A1r(r9, info);
    L114:
        throw new IndexOutOfBoundsException(A04(293, 22, 52) + r21 + A04(12, 1, 99) + r21 + A04(21, 14, 104) + this.A08.A0s.A03() + this.A08.A1L());
    }

    public final List<AbstractC1980jE> A0K() {
        return this.A07;
    }

    public final void A0L() {
        int r3 = this.A06.size();
        int i3 = 0;
    L3:
        if (i3 >= r3) goto L5;
        this.A06.get(i3).A0X();
        i3 = i3 + 1;
        goto L3
    L5:
        int i4 = this.A05.size();
        int scrapCount = 0;
    L6:
        if (scrapCount >= i4) goto L8;
        this.A05.get(scrapCount).A0X();
        scrapCount = scrapCount + 1;
        goto L6
    L8:
        ArrayList<AbstractC1980jE> r4 = this.A02;
        String[] r5 = A0A;
        String r6 = r5[2];
        String r7 = r5[1];
        int scrapCount2 = r6.charAt(0);
        int cachedCount = r7.charAt(0);
        if (scrapCount2 != cachedCount) goto L11;
        String[] r8 = A0A;
        r8[7] = "w7WcMXH384MQxArKBWq9tfOfmOANhXYh";
        r8[6] = "ji6HgViVTGyvfONq8Vqt8Uaju4D1iJHU";
        if (r4 == null) goto L17;
        int changedScrapCount = this.A02.size();
        int scrapCount3 = 0;
    L15:
        if (scrapCount3 >= changedScrapCount) goto L21;
        this.A02.get(scrapCount3).A0X();
        scrapCount3 = scrapCount3 + 1;
        goto L15
    L21:
        return;
    L17:
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A0M() {
        this.A05.clear();
        if (this.A02 == null) goto L6;
        this.A02.clear();
        return;
    }

    public final void A0N() {
        int r3 = this.A06.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        C1963ix r5 = (C1963ix) this.A06.get(r4).A0H.getLayoutParams();
        if (r5 == null) goto L7;
        r5.A01 = true;
    L7:
        r4 = r4 + 1;
        goto L3
    }

    public final void A0O() {
        if (this.A08.A04 != null) goto L5;
    L16:
        A06();
        return;
    L5:
        if (this.A08.A04.A0O() == false) goto L16;
        int r5 = this.A06.size();
        int r4 = 0;
    L7:
        if (r4 >= r5) goto L22;
        AbstractC1980jE r3 = this.A06.get(r4);
        int i3 = A0A[0].length();
        if (i3 != 16) goto L11;
        String[] r6 = A0A;
        r6[2] = "kx9etu5Uswf3mlSSd54JM5SDJxoMGNTv";
        r6[1] = "kxxNK4Rys8aPJuu822sP3fs8sDM7v1G0";
        if (r3 == null) goto L15;
        r3.A0e(6);
        r3.A0j(null);
    L15:
        r4 = r4 + 1;
        goto L7
    L11:
        throw new RuntimeException();
    }

    public final void A0P() {
        if (this.A08.A06 == null) goto L8;
        AbstractC1962iw r3 = this.A08.A06;
        if (A0A[0].length() != 16) goto L7;
        String[] r4 = A0A;
        r4[2] = "kSelswvDf1EbxUzrii1mBr6dHJR0d4zj";
        r4[1] = "kcuGN1lunmBh6z5P1vsNJWvgiUTpOK0Q";
        int extraCache = r3.A00;
    L10:
        this.A00 = this.A03 + extraCache;
        int extraCache2 = this.A06.size();
        int r5 = extraCache2 - 1;
    L11:
        if (r5 < 0) goto L22;
        int r6 = this.A06.size();
        String[] r7 = A0A;
        String r8 = r7[2];
        String r9 = r7[1];
        int i3 = r8.charAt(0);
        int extraCache3 = r9.charAt(0);
        if (i3 != extraCache3) goto L7;
        String[] r10 = A0A;
        r10[2] = "kpxxdOz3cEfo3MLV8RPQuR2Jasv2n6jF";
        r10[1] = "kgO1H2GjmHeLX2ZusVi9gFRUJKE1zGI0";
        int extraCache4 = this.A00;
        if (r6 <= extraCache4) goto L18;
        A07(r5);
        r5 = r5 - 1;
        goto L11
    L18:
        return;
    L22:
        return;
    L7:
        throw new RuntimeException();
    L8:
        extraCache = 0;
        goto L10
    }

    public final void A0Q() {
        this.A05.clear();
        A06();
    }

    public final void A0R(int r3) {
        this.A03 = r3;
        A0P();
    }

    public final void A0S(int r5, int r6) {
        int r3 = this.A06.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L10;
        AbstractC1980jE r7 = this.A06.get(r4);
        if (r7 == null) goto L9;
        int cachedCount = r7.A03;
        if (cachedCount < r5) goto L9;
        r7.A0h(r6, true);
    L9:
        r4 = r4 + 1;
        goto L3
    }

    public final void A0T(int r11, int r12) {
        if (r11 >= r12) goto L19;
        int r8 = r11;
        int r7 = r12;
        int r6 = -1;
    L4:
        int r5 = this.A06.size();
        int i3 = 0;
    L5:
        if (i3 >= r5) goto L22;
        AbstractC1980jE r3 = this.A06.get(i3);
        if (r3 == null) goto L12;
        int start = r3.A03;
        if (start < r8) goto L12;
        int start2 = r3.A03;
        if (start2 > r7) goto L12;
        int r9 = r3.A03;
        String[] r4 = A0A;
        String r10 = r4[5];
        String r13 = r4[3];
        int end = r10.charAt(0);
        int start3 = r13.charAt(0);
        if (end == start3) goto L21;
        String[] r14 = A0A;
        r14[2] = "kvvW4F2OCwdEIl1qwIuxYVFpmp0ugJY5";
        r14[1] = "kzcCp2wTfEGQm2KGuN32b5oIYABnQWPG";
        if (r9 != r11) goto L18;
        int end2 = r12 - r11;
        r3.A0h(end2, false);
        goto L12
    L18:
        r3.A0h(r6, false);
        goto L12
    L21:
        throw new RuntimeException();
    L12:
        i3 = i3 + 1;
        goto L5
    L22:
        return;
    L19:
        r8 = r12;
        r7 = r11;
        r6 = 1;
        goto L4
    }

    public final void A0U(int r5, int r6) {
        int r3 = r5 + r6;
        int i3 = this.A06.size() - 1;
    L3:
        if (i3 < 0) goto L11;
        AbstractC1980jE r4 = this.A06.get(i3);
        if (r4 == null) goto L6;
        int positionEnd = r4.A03;
        if (positionEnd < r5) goto L6;
        if (positionEnd >= r3) goto L6;
        r4.A0e(2);
        A07(i3);
    L6:
        i3 = i3 - 1;
        goto L3
    }

    public final void A0V(int r5, int r6, boolean r7) {
        int r3 = r5 + r6;
        int removedEnd = this.A06.size();
        int i3 = removedEnd - 1;
    L3:
        if (i3 < 0) goto L13;
        AbstractC1980jE r4 = this.A06.get(i3);
        if (r4 == null) goto L9;
        int removedEnd2 = r4.A03;
        if (removedEnd2 < r3) goto L10;
        int removedEnd3 = -r6;
        r4.A0h(removedEnd3, r7);
        goto L9
    L10:
        int removedEnd4 = r4.A03;
        if (removedEnd4 < r5) goto L9;
        r4.A0e(8);
        A07(i3);
    L9:
        i3 = i3 - 1;
        goto L3
    }

    public final void A0W(View r3) {
        AbstractC1980jE r4 = C7N.A0F(r3);
        AbstractC1980jE.A0C(r4, null);
        AbstractC1980jE.A0Q(r4, false);
        r4.A0Z();
        A0c(r4);
    }

    public final void A0X(View r6) {
        AbstractC1980jE r3 = C7N.A0F(r6);
        if (r3.A0v(12) == false) goto L5;
    L8:
        boolean r4 = r3.A0m();
        if (A0A[0].length() != 16) goto L11;
        String[] r5 = A0A;
        r5[5] = "cscHAR4ImnAFzAxZJ9yqjMNa91RcN8Vb";
        r5[3] = "pspTzLDNU823NSI2ymIgIumCpfqVQlal";
        if (r4 == true) goto L19;
    L22:
        r3.A0i(this, false);
        this.A05.add(r3);
        return;
    L19:
        if (r3.A0n() == true) goto L22;
        if (this.A08.A04.A0O() == true) goto L22;
        throw new IllegalArgumentException(A04(65, 122, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE) + this.A08.A1L());
    L11:
        throw new RuntimeException();
    L5:
        if (r3.A0q() == false) goto L8;
        if (this.A08.A25(r3) == true) goto L8;
        if (this.A02 != null) goto L15;
        this.A02 = new ArrayList();
    L15:
        r3.A0i(this, true);
        this.A02.add(r3);
    }

    public final void A0Y(View r4) {
        AbstractC1980jE r3 = C7N.A0F(r4);
        if (r3.A0p() == false) goto L6;
        this.A08.removeDetachedView(r4, false);
    L6:
        if (r3.A0o() == false) goto L11;
        r3.A0d();
    L8:
        A0c(r3);
        return;
    L11:
        if (r3.A0t() == false) goto L8;
        r3.A0Z();
        goto L8
    }

    public final void A0Z(AbstractC1950ik r3, AbstractC1950ik r4, boolean r5) {
        A0Q();
        A0I().A08(r3, r4, r5);
    }

    public final void A0a(C1969j3 r5) {
        if (this.A01 == null) goto L7;
        C1969j3 r3 = this.A01;
        String[] r4 = A0A;
        String r6 = r4[7];
        String r7 = r4[6];
        if (r6.charAt(8) == r7.charAt(8)) goto L12;
        String[] r8 = A0A;
        r8[5] = "eg5celMCH5XhNc8VzkIGx3YtNAPnP9H4";
        r8[3] = "1J6YUmXidV7MMEP0bzwuQdNnIs5cPq10";
        r3.A04();
        goto L7
    L12:
        throw new RuntimeException();
    L7:
        this.A01 = r5;
        if (r5 == null) goto L13;
        this.A01.A07(this.A08.getAdapter());
        return;
    }

    public final void A0b(AbstractC1978jC r3) {
        this.A04 = r3;
    }

    public final void A0c(AbstractC1980jE r10) {
        boolean r4 = false;
        if (r10.A0o() == false) goto L5;
    L6:
        StringBuilder r3 = new StringBuilder().append(A04(315, 56, 79)).append(r10.A0o()).append(A04(0, 12, 75));
        if (r10.A0H.getParent() == null) goto L10;
        r4 = true;
    L10:
        throw new IllegalArgumentException(r3.append(r4).append(this.A08.A1L()).toString());
    L5:
        if (r10.A0H.getParent() != null) goto L6;
        boolean r5 = r10.A0p();
        String[] r6 = A0A;
        if (r6[2].charAt(0) != r6[1].charAt(0)) goto L14;
        A0A[4] = "QZZbfikyhDCMiV1imXgamooHNWBI4VfH";
        if (r5 == true) goto L66;
        if (r10.A0s() == true) goto L64;
        boolean r8 = AbstractC1980jE.A0P(r10);
        if (this.A08.A04 == null) goto L62;
        if (r8 == false) goto L62;
        boolean transientStatePreventsRecycling = this.A08.A04.A0P(r10);
        if (transientStatePreventsRecycling == false) goto L62;
        boolean transientStatePreventsRecycling2 = true;
    L25:
        boolean r7 = false;
        boolean r9 = false;
        if (transientStatePreventsRecycling2 == true) goto L29;
        boolean transientStatePreventsRecycling3 = r10.A0u();
        if (transientStatePreventsRecycling3 == true) goto L29;
    L52:
        this.A08.A0t.A0B(r10);
        if (r7 == true) goto L69;
        if (r9 == true) goto L70;
        if (r8 == false) goto L71;
        r10.A08 = null;
        return;
    L71:
        return;
    L70:
        return;
    L69:
        return;
    L29:
        int r11 = this.A00;
        String[] r12 = A0A;
        if (r12[2].charAt(0) == r12[1].charAt(0)) goto L59;
        A0A[4] = "JXkbPmQXP2BcwiEI3FqqjfiGok6rwhAB";
        if (r11 <= 0) goto L50;
    L33:
        boolean transientStatePreventsRecycling4 = r10.A0v(526);
        if (transientStatePreventsRecycling4 == true) goto L50;
        int r13 = this.A06.size();
        if (r13 < this.A00) goto L39;
        if (r13 <= 0) goto L39;
        A07(0);
        r13 = r13 - 1;
    L39:
        boolean transientStatePreventsRecycling5 = C7N.A11();
        if (transientStatePreventsRecycling5 == false) goto L49;
        if (r13 <= 0) goto L49;
        boolean transientStatePreventsRecycling6 = this.A08.A02.A05(r10.A03);
        if (transientStatePreventsRecycling6 == true) goto L49;
        int r14 = r13 - 1;
    L45:
        if (r14 < 0) goto L48;
        int targetCacheIndex = this.A06.get(r14).A03;
        boolean transientStatePreventsRecycling7 = this.A08.A02.A05(targetCacheIndex);
        if (transientStatePreventsRecycling7 == false) goto L48;
        r14 = r14 - 1;
    L48:
        r13 = r14 + 1;
    L49:
        this.A06.add(r13, r10);
        r7 = true;
    L50:
        if (r7 == true) goto L52;
        A0e(r10, true);
        r9 = true;
        goto L52
    L59:
        A0A[4] = "iMRb6lH7bzEtCSJD4TfZYArDATXy6kqw";
        if (r11 <= 0) goto L50;
    L62:
        transientStatePreventsRecycling2 = false;
        goto L25
    L64:
        throw new IllegalArgumentException(A04(452, 110, 76) + this.A08.A1L());
    L66:
        throw new IllegalArgumentException(A04(371, 81, 12) + r10 + this.A08.A1L());
    L14:
        throw new RuntimeException();
    }

    public final void A0d(AbstractC1980jE r3) {
        if (AbstractC1980jE.A0N(r3) == false) goto L7;
        this.A02.remove(r3);
    L5:
        AbstractC1980jE.A0C(r3, null);
        AbstractC1980jE.A0Q(r3, false);
        r3.A0Z();
        return;
    L7:
        this.A05.remove(r3);
        goto L5
    }

    public final void A0e(AbstractC1980jE r4, boolean r5) {
        C7N.A0t(r4);
        if (r4.A0v(16384) == false) goto L5;
        r4.A0f(0, 16384);
        AbstractC1882hb.A0B(r4.A0H, null);
    L5:
        if (r5 == false) goto L7;
        A0B(r4);
    L7:
        r4.A08 = null;
        A0I().A09(r4);
    }
}
