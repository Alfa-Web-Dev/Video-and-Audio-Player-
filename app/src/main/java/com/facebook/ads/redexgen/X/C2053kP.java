package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2053kP {
    public static byte[] A07;
    public static String[] A08;
    public final Handler A00;
    public final InterfaceC2052kO A01;
    public final C2088kz A02;
    public final String A03;
    public final String A04;
    public final JSONObject A05;
    public final boolean A06;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 52);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A07 = new byte[]{72, 90, 90, 76, 93, 90, 78, 65, 68, 77, 105, 109, 97, 103, 101, 0, 31, 18, 19, 25};
    }

    static {
        A08 = new String[]{"QC6ROF3GbFPL6U2BchtfuOIlWA", "mAXyphBg0ZoA2", "nmk1i7vNQUMlLTVPnMJLcVhB6M", "xf2dPS9SncVtV17kxTxgHOfrSuJpis3", "Y24xgR3", "pU5dMF2zEzzc2yzou8JPWDE5BQxzeO1x", "dnQEZ1usH0f6s5VsA3sVBX2XHmBfQenJ", "5qnsTvKOcggfe9NlhRnI8aAzom1PIzJ"};
        A07();
    }

    public C2053kP(C2088kz r3, JSONObject r4, String r5, String r6, boolean r7, InterfaceC2052kO r8) {
        this.A02 = r3;
        this.A05 = r4;
        this.A03 = r5;
        this.A04 = r6;
        if (r7 == true) goto L5;
    L9:
        boolean r9 = false;
    L7:
        this.A06 = r9;
        this.A01 = r8;
        this.A00 = new Handler(Looper.getMainLooper());
        return;
    L5:
        if (A0A(this.A05) == false) goto L9;
        r9 = true;
        goto L7
    }

    public static /* synthetic */ Handler A00(C2053kP r3) {
        return r3.A00;
    }

    public static /* synthetic */ InterfaceC2052kO A01(C2053kP r3) {
        return r3.A01;
    }

    public static /* synthetic */ C2088kz A02(C2053kP r3) {
        return r3.A02;
    }

    public static /* synthetic */ String A04(C2053kP r3) {
        return r3.A04;
    }

    public static /* synthetic */ String A05(C2053kP r3) {
        return r3.A03;
    }

    public static /* synthetic */ JSONObject A06(C2053kP r3) {
        return r3.A05;
    }

    public static /* synthetic */ void A08(C2053kP r3, boolean r4, C2051kN r5) {
        r3.A09(r4, r5);
    }

    private void A09(boolean r8, C2051kN r9) {
        String r3 = A03(6, 4, 28);
        String r4 = A03(15, 5, 66);
        String r5 = A03(10, 5, 52);
        if (r8 == false) goto L17;
        boolean r6 = r5.equals(r9.A02);
        if (A08[6].charAt(22) == 'q') goto L26;
        String[] r7 = A08;
        r7[3] = "Ngd5gA2SMQ4Pqx2mjoy1oHjbJUKCicI";
        r7[7] = "LorLYeRbgteEMpgZiQ82pTGbH7n24yI";
        if (r6 == false) goto L11;
        this.A02.A0d(new C2086kx(r9.A03, -1, -1, this.A04, this.A03));
        return;
    L11:
        if (r4.equals(r9.A02) == false) goto L14;
        this.A02.A0a(new C2084kv(r9.A03, this.A04, this.A03));
        return;
    L14:
        if (r3.equals(r9.A02) == false) goto L28;
        this.A02.A0Z(new C2084kv(r9.A03, this.A04, this.A03));
        return;
    L28:
        return;
    L26:
        throw new RuntimeException();
    L17:
        if (r5.equals(r9.A02) == false) goto L20;
        this.A02.A0c(new C2086kx(r9.A03, -1, -1, this.A04, this.A03));
        return;
    L20:
        if (r4.equals(r9.A02) == false) goto L23;
        this.A02.A0b(new C2084kv(r9.A03, this.A04, this.A03));
        return;
    L23:
        if (r3.equals(r9.A02) == false) goto L32;
        this.A02.A0Y(new C2084kv(r9.A03, this.A04, this.A03));
        return;
    }

    public static boolean A0A(JSONObject r3) {
        if (r3 != null) goto L4;
    L7:
        return false;
    L4:
        if (r3.has(A03(0, 6, 29)) == false) goto L7;
        return true;
    }

    public final void A0B() {
        if (this.A06 == true) goto L5;
        this.A01.ADu();
    L5:
        ExecutorC2433qh.A06.execute(new C0970Hu(this));
    }
}
