package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1238Su {
    public static byte[] A06;
    public static String[] A07;
    public static final C1238Su A08 = null;
    public int A00;

    @Nullable
    public XQ A01;

    @Nullable
    public Boolean A02;
    public final C1237St A03;
    public volatile Map<String, Set<InterfaceC1231Sn>> A04;
    public volatile long A05;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 70);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        byte[] r3 = {50, 42, 57, 38, -13, 41, 38, 59, -10, 41, -13, 38, 59, -10, -13, 41, 42, 40, 52, 41, 42, 55};
        String[] r4 = A07;
        String r5 = r4[7];
        String r6 = r4[4];
        if (r5.length() == r6.length()) goto L7;
        A07[5] = "AysKoXJUbI28ptcFU7Ec0EF";
        A06 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0C(boolean r5, XK r6, XR r7, String r8, InterfaceC1231Sn r9) {
        if (A0I(r5, r6) == true) goto L5;
    L56:
    L49:
        th = move-exception;
        A03().A08(r7, r9.hashCode());
        r9.AIq();
        A03().A07(r7, r9.hashCode());
        throw th;
    L42:
        if (r6.A0Y == false) goto L46;
        if (r5 == false) goto L45;
    L47:
        A03().A08(r7, r9.hashCode());
        r9.AIq();
        A03().A07(r7, r9.hashCode());
        return;
    L45:
        if (r6.A0X == true) goto L47;
    L46:
        r9.stop();     // Catch: Throwable -> L49
        goto L47
    L5:
        if (A0G(r8, r6) == false) goto L56;
        boolean r3 = true;
        monitor-enter(this);
    L38:
        th = move-exception;
        throw th;
    L9:
        if (this.A00 >= r6.A07) goto L25;
        Set<InterfaceC1231Sn> r4 = this.A04.get(r8);     // Catch: Throwable -> L38
        if (r4 != null) goto L14;
        r4 = A06();     // Catch: Throwable -> L38
        this.A04.put(r8, r4);     // Catch: Throwable -> L38
    L14:
        if (r4.contains(r9) == false) goto L16;
        r3 = false;
        goto L25
    L16:
        if (r5 == true) goto L18;
    L19:
        if (r5 == true) goto L25;
        if (r6.A0R == false) goto L25;
    L23:
        if (r4.size() >= r6.A06) goto L25;
        r4.add(r9);     // Catch: Throwable -> L38
        this.A00++;     // Catch: Throwable -> L38
        r3 = false;
        goto L25
    L18:
        if (r6.A0T == true) goto L23;
    L25:
        if (r3 == false) goto L53;
    L36:
        monitor-exit(this);     // Catch: Throwable -> L38
        goto L56
    L53:
        this.A05 = SystemClock.elapsedRealtime();     // Catch: IllegalStateException -> L31 Throwable -> L32
        r9.reset();     // Catch: IllegalStateException -> L31 Throwable -> L32
        A03().A09(r7, r9.hashCode());     // Catch: IllegalStateException -> L31 Throwable -> L32
        this.A05 = -1;     // Catch: Throwable -> L38
        monitor-exit(this);     // Catch: Throwable -> L38
        return;
    L31:
        A0B(r8, r9);     // Catch: Throwable -> L32
        this.A05 = -1;     // Catch: Throwable -> L38
        goto L36
    L32:
        th = move-exception;
        this.A05 = -1;     // Catch: Throwable -> L38
        throw th;     // Catch: Throwable -> L38
    }

    static {
        A07 = new String[]{"pSdLAabVJhqo7QB", "504ZY1AuKgNOiNBWtmEDc4VNIn9M1Am", "5Zl8ARr", "3vpm0W2HV", "koFPP", "dusBklPSZ06TUnBE7Ond9ns", "pdB1RHpxrB8GMHOKLZJpUDiRkcqMNya4", "7Flzf08JBPT5P838Pw8mNc"};
        A08();
        A08 = new C1238Su();
    }

    public C1238Su() {
        this.A04 = new HashMap();
        this.A03 = new C1237St(this);
        this.A00 = 0;
        this.A05 = -1;
    }

    public static /* synthetic */ long A00(C1238Su r3, long r4) {
        r3.A05 = r4;
        return r4;
    }

    private InterfaceC1231Sn A01(boolean r5, XK r6, XR r7, String r8) throws C1342Xb {
        if (A0I(r5, r6) == true) goto L5;
    L24:
        XS r3 = A03().A05(r5, r8, r7);     // Catch: Exception -> L21
        InterfaceC1231Sn r4 = C1237St.A01(this.A03, r5, r8);     // Catch: Exception -> L21
        A03().A06(r3, r4.hashCode());     // Catch: Exception -> L21
        return r4;
    L21:
        e = move-exception;
        throw new C1342Xb(r8, e);
    L5:
        if (A0G(r8, r6) == false) goto L24;
        monitor-enter(this);
        Set<InterfaceC1231Sn> r9 = this.A04.get(r8);     // Catch: Throwable -> L16
        if (r9 != null) goto L10;
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
        goto L24
    L10:
        if (r9.isEmpty() == true) goto L14;
        this.A00--;     // Catch: Throwable -> L16
        Iterator<InterfaceC1231Sn> r10 = r9.iterator();     // Catch: Throwable -> L16
        InterfaceC1231Sn ret = r10.next();     // Catch: Throwable -> L16
        r10.remove();     // Catch: Throwable -> L16
        A03().A0A(r5, r8, r7, ret.hashCode());     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return ret;
    L16:
        th = move-exception;
        throw th;
    }

    public static C1238Su A02() {
        return A08;
    }

    private XQ A03() {
        if (this.A01 == null) goto L7;
        return this.A01;
    L7:
        return A7.A02;
    }

    public static /* synthetic */ XQ A04(C1238Su r3) {
        return r3.A03();
    }

    private Set<InterfaceC1231Sn> A06() {
        if (this.A02 == null) goto L9;
        if (this.A02.booleanValue() == false) goto L9;
        return new CopyOnWriteArraySet();
    L9:
        return new HashSet();
    }

    public static /* synthetic */ Set A07(C1238Su r3) {
        return r3.A06();
    }

    private void A09(XQ r3) {
        if (this.A01 != null) goto L6;
        this.A01 = r3;
        return;
    }

    private void A0A(XK r3) {
        if (this.A02 != null) goto L15;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L6:
        if (this.A02 != null) goto L10;
        this.A02 = Boolean.valueOf(r3.A0Z);     // Catch: Throwable -> L12
        if (this.A02.booleanValue() == false) goto L10;
        this.A04 = new ConcurrentHashMap();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    }

    private void A0B(String r3, InterfaceC1231Sn r4) {
        Set<InterfaceC1231Sn> r5 = this.A04.get(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.remove(r4) == false) goto L9;
        this.A00--;
        return;
    }

    public static /* synthetic */ boolean A0D(C1238Su r3, boolean r4, XK r5) {
        return r3.A0I(r4, r5);
    }

    public static boolean A0E(String r3) {
        return r3.equals(A05(0, 22, 127));
    }

    public static /* synthetic */ boolean A0F(String r3) {
        return A0E(r3);
    }

    public static boolean A0G(String r3, XK r4) {
        if (A0E(r3) == false) goto L12;
        boolean r5 = r4.A0D;
        if (A07[5].length() != 23) goto L7;
        A07[5] = "nwAzwGEiO0ZIWdxLaYMsKGp";
        if (r5 == false) goto L14;
        return false;
    L14:
        return true;
    L7:
        throw new RuntimeException();
    L12:
        return true;
    }

    public static /* synthetic */ boolean A0H(String r3, XK r4) {
        return A0G(r3, r4);
    }

    private boolean A0I(boolean r8, XK r9) {
        if (r9.A0F == false) goto L15;
        if (this.A05 == (-1)) goto L15;
        long r5 = SystemClock.elapsedRealtime();
        long r3 = this.A05;
        String[] r4 = A07;
        String r6 = r4[3];
        String r7 = r4[1];
        if (r6.length() == r7.length()) goto L13;
        String[] r10 = A07;
        r10[3] = "0y00mGdSc";
        r10[1] = "YbKfGYgoQHCL7FNckkRcEOTrXyIiST7";
        if ((r5 - r3) <= 5000) goto L15;
        return false;
    L13:
        throw new RuntimeException();
    L15:
        return A0J(r8, r9);
    }

    public static boolean A0J(boolean r3, XK r4) {
        if (r3 == true) goto L4;
    L5:
        if (r3 == false) goto L7;
    L10:
        return false;
    L7:
        if (r4.A0R == false) goto L10;
    L8:
        return true;
    L4:
        if (r4.A0T == true) goto L8;
        goto L5
    }

    public final InterfaceC1231Sn A0K(boolean r3, XK r4, XQ r5, XR r6, String r7) throws C1342Xb {
        A09(r5);
        A0A(r4);
        if (r4.A0O == false) goto L7;
        return C1237St.A00(this.A03, r3, r4, r6, r7);
    L7:
        return A01(r3, r4, r6, r7);
    }

    public final void A0L(boolean r7, XK r8, XQ r9, XR r10, String r11, InterfaceC1231Sn r12) {
        A09(r9);
        if (r8.A0O == false) goto L6;
        C1237St.A06(this.A03, r7, r8, r10, r11, r12);
        return;
    L6:
        A0C(r7, r8, r10, r11, r12);
    }
}
