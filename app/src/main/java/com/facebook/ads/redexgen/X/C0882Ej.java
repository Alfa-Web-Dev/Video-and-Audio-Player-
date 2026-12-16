package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0882Ej implements InterfaceC2372ph {
    public static byte[] A0B;
    public static String[] A0C;
    public int A00;
    public int A01;
    public int A02;
    public AbstractC2454r2 A03;
    public String A04;
    public String A05;
    public ViewOnClickListenerC0878Ef A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 44);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {-69, -45, -59, -61, -45, -67, -18, 2, 1, -4, -16, -7, -10, -16, -8};
        if (A0C[5].length() == 17) goto L7;
        String[] r4 = A0C;
        r4[7] = "4rqaLE5ZbqFcULNB9c87AdfXRmFVNOuy";
        r4[0] = "UmGixQziu9kcJVx2wygXDh2bknYXJmsp";
        A0B = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0C = new String[]{"yjxjfYdrUuNcQdEaAwocONv5EWPutnE0", "dRlwVer0DvGhJUYrc6Uo0NmXUudA179W", "0RnVmJRwwZudZEhL6bHsgo2zllxyZ4rb", "m0b7Xk04EuyV6HvP3aQ0qivYD5xsobzk", "0t24jhYDd0ZYm7OB5Pi8K72QIL3VEz", "lOzGJRW4wb6yqjR22F", "IF7HB2KmjMtnMILVYc8NomcIB26UEqSU", "4w4SFr7wcyEc7Fy4rwfiYpUJCop0r4V7"};
        A01();
    }

    public C0882Ej(int r3, int r4, int r5, String r6, String r7, AbstractC2454r2 r8, ViewOnClickListenerC0878Ef r9) {
        this.A0A = false;
        this.A09 = false;
        this.A08 = false;
        this.A07 = null;
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
        this.A05 = r6;
        this.A04 = r7;
        this.A03 = r8;
        this.A06 = r9;
    }

    private synchronized void A02() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.A08 == false) goto L6;
        A04();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public static /* synthetic */ void A03(C0882Ej r3) {
        r3.A02();
    }

    public final synchronized void A04() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.A09 = true;     // Catch: Throwable -> L20
        if (this.A01 == 1) goto L11;
    L18:
        monitor-exit(this);
        return;
    L11:
        if (this.A03 == null) goto L18;
        this.A03.setProgressImage(null);     // Catch: Throwable -> L20
        this.A03.setProgressClickListener(null);     // Catch: Throwable -> L20
        this.A03.setToolbarActionMessage(A00(0, 0, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE));     // Catch: Throwable -> L20
        this.A03.A0A();     // Catch: Throwable -> L20
        if (this.A07 == null) goto L16;
        this.A03.setToolbarActionMode(this.A07.intValue());     // Catch: Throwable -> L20
    L16:
        if (this.A06.getColorInfo() == null) goto L18;
        this.A03.A0D(this.A06.getColorInfo(), false);     // Catch: Throwable -> L20
        goto L18
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2372ph
    public final synchronized void AET() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == true) goto L6;
        this.A06.A0E(A00(6, 9, 97));     // Catch: Throwable -> L9
    L6:
        A04();     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2372ph
    public final synchronized void AGc(float r7) {
        monitor-enter(this);
    L34:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == false) goto L6;
    L32:
        monitor-exit(this);
        return;
    L6:
        if (this.A03 == null) goto L32;
        if (this.A01 == 1) goto L11;
    L30:
        monitor-exit(this);
        return;
    L11:
        if (this.A0A == true) goto L18;
        this.A07 = Integer.valueOf(this.A03.getToolbarActionMode());     // Catch: Throwable -> L34
        this.A03.setProgressClickListener(new ViewOnClickListenerC2638u0(this));     // Catch: Throwable -> L34
        this.A03.A0B();     // Catch: Throwable -> L34
        this.A03.setToolbarListener(new C0883Ek(this));     // Catch: Throwable -> L34
        this.A0A = true;     // Catch: Throwable -> L34
        if (this.A07 != null) goto L15;
    L16:
        this.A03.setToolbarActionMode(5);     // Catch: Throwable -> L34
        goto L18
    L15:
        if (this.A07.intValue() == 4) goto L16;
        this.A03.setToolbarActionMode(6);     // Catch: Throwable -> L34
    L18:
        if (r7 <= this.A02) goto L20;
        this.A03.setToolbarActionMessage(this.A05);     // Catch: Throwable -> L34
        goto L30
    L20:
        if (this.A08 == true) goto L26;
        this.A08 = true;     // Catch: Throwable -> L34
        if (this.A07 != null) goto L24;
    L25:
        this.A03.setToolbarActionMode(7);     // Catch: Throwable -> L34
        goto L26
    L24:
        if (this.A07.intValue() == 4) goto L25;
        this.A03.setProgressImage(EnumC2439qn.A0a);     // Catch: Throwable -> L34
        this.A03.setToolbarActionMode(6);     // Catch: Throwable -> L34
    L26:
        this.A03.setToolbarActionMessage(this.A04.replace(A00(0, 6, 52), String.valueOf((int) Math.ceil(r7))));     // Catch: Throwable -> L34
        goto L30
    }
}
