package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.util.Log;
import com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1709em {
    public static byte[] A09;
    public static String[] A0A;
    public static final String A0B = null;
    public long A00;
    public long A01;
    public Application A02;
    public EnumC1700ec A03;
    public InterfaceC1702ee A04;
    public UserReturnTracker$UserReturnListener A05;
    public String A06;
    public boolean A07;
    public final InterfaceC2226nG A08;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 108);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A09 = new byte[]{27, 32, 47, 44, 34, 43, 110, 58, 33, 110, 2, 33, 41, 110, 27, 61, 43, 60, 110, 28, 43, 58, 59, 60, 32, 110, 57, 38, 43, 32, 110, 58, 33, 37, 43, 32, 110, 39, 61, 110, 32, 59, 34, 34, 96, 6, 5, 7, 15, 59, 16, 13, 9, 1, 9, 0, 4, 19, 0, 58, 17, 12, 8, 0, 62, 36, 37, 50, 62, 60, 52, 101, 114, 103, 120, 101, 99, 126, 121, 112};
    }

    static {
        A0A = new String[]{"jY95Z4e8SjES", "FWAQk0vwFzOT3H3ejUps9E7fwyQUHgqv", "R9UUrzGy7cjs1hDg6byYlCYbXfp8nW0w", "dKAdSxu4tDkfYe86wdSSQ2n2Du5", "FgFVZj7d091u9rUO", "kSt0PMlvWs2DEAK3GKEU98UDJan6EgWc", "nGXCIrfUxBd8PJB10o2gs7oQf", "n"};
        A03();
        A0B = C1709em.class.getSimpleName();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener] */
    public C1709em(InterfaceC2226nG r3, final Activity r4, int r5) {
        this.A01 = 0;
        this.A00 = 0;
        this.A06 = null;
        this.A03 = null;
        this.A08 = r3;
        this.A02 = r4.getApplication();
        this.A05 = new UserReturnTracker$UserReturnListener(r4, this);
        this.A07 = false;
    }

    public static C1709em A00(InterfaceC2226nG r3, Activity r4) {
        return A01(r3, r4, Build.VERSION.SDK_INT);
    }

    public static C1709em A01(InterfaceC2226nG r3, Activity r4, int r5) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r5 >= 14) goto L6;
        return null;
    L6:
        return new C1709em(r3, r4, r5);
    }

    private void A04(String r5, long r6, long r8, EnumC1700ec r10) {
        HashMap r3 = new HashMap();
        r3.put(A02(54, 10, 9), Long.toString(r6));
        r3.put(A02(45, 9, 8), Long.toString(r8));
        if (r10 == null) goto L5;
        r3.put(A02(64, 7, 61), r10.name());
    L5:
        this.A08.ACz(r5, r3);
    }

    public final void A05() {
        this.A00 = System.currentTimeMillis();
        if ((this.A00 - this.A01) >= 2000) goto L8;
        if (this.A04 == null) goto L8;
        this.A04.AGi();
    L8:
        if (this.A06 == null) goto L16;
        A04(this.A06, this.A01, this.A00, this.A03);
    L11:
        if (this.A02 != null) goto L13;
        return;
    L13:
        if (this.A05 == null) goto L27;
        this.A02.unregisterActivityLifecycleCallbacks(this.A05);
        this.A07 = false;
        return;
    L27:
        return;
    L16:
        Application r3 = this.A02;
        String r5 = A02(0, 45, 34);
        if (r3 == null) goto L23;
        Application r4 = this.A02;
        String[] r6 = A0A;
        String r7 = r6[4];
        String r8 = r6[0];
        if (r7.length() == r8.length()) goto L25;
        String[] r9 = A0A;
        r9[7] = "R";
        r9[3] = "uDbcWZDwGd0CyBour5pMpKFIjJJ";
        if ((r4.getBaseContext() instanceof C0952Hc) == false) goto L23;
        InterfaceC2127le r10 = ((C0952Hc) this.A02.getBaseContext()).A08();
        int r11 = AbstractC2128lf.A22;
        C2129lg r12 = new C2129lg(r5);
        r10.ABz(A02(71, 9, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE), r11, r12);
        goto L23
    L25:
        throw new RuntimeException();
    L23:
        Log.w(A0B, r5);
        goto L11
    }

    public final void A06(EnumC1700ec r3) {
        this.A03 = r3;
    }

    public final void A07(InterfaceC1702ee r3) {
        this.A04 = r3;
    }

    public final void A08(String r9) {
        this.A06 = r9;
        this.A01 = System.currentTimeMillis();
        if (this.A05 != null) goto L5;
    L12:
        A04(r9, -1, -1, EnumC1700ec.A04);
        return;
    L5:
        if (this.A02 == null) goto L12;
        if (this.A07 == true) goto L12;
        if (A0A[6].length() == 8) goto L14;
        A0A[2] = "hmmgXQelZ1oxTn8xtWXCDJO1aYxf7Xnb";
        this.A07 = true;
        this.A02.registerActivityLifecycleCallbacks(this.A05);
        return;
    L14:
        throw new RuntimeException();
    }
}
