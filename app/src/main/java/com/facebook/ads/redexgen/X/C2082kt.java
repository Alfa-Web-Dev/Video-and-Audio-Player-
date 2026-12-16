package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2082kt {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C2082kt(AbstractC05801h r3) {
        this();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 116);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{27, 95, 96, 91, 94, 81, 66, 78, 78, 74, 86, 98, 98, 94, 97, 1, -11, 6, -1, -7, 8, 21, 17, 6, 30, -45, 12, 20, 20, 12, 17, 10, -45, 8, 20, 18, 39, 40, 35, 38, 25, -4, -3, -8, -5, -18, -24, -2, -5, -11, -18, -23, -58, -23, -15, -33, -20, -67, -37, -19, -33, -94, -88, -88, -88, -93};
    }

    static {
        A01 = new String[]{"SWOQ8EmAtKHlzZcnhV3YPL4K", "M3DVw", "YVE29eGnYTMF7iZct0Cj857VOjyovHsA", "GsTrOHOfJOMPEz3TtMJGwYId3HC2p3bG", "s7QUE4krJA5TTfkvFa", "pn7zI1zHrzc9", "8NXaUMRA8hrChxJo41VImiAbHhwwLtwc", "TY6eOsWpSXfO6Gf7dJ7d"};
        A01();
    }

    public C2082kt() {
    }

    private final boolean A02(Uri r9) {
        if (C1g.A0C(A00(36, 5, 64), r9.getAuthority()) == true) goto L6;
        return false;
    L6:
        if (A01[0].length() == 16) goto L35;
        A01[0] = "uY";
        String r3 = r9.getQueryParameter(A00(41, 9, 21));
        if (r3 != null) goto L36;
        return true;
    L36:
        Uri r6 = AbstractC2354pP.A00(r3);     // Catch: SecurityException -> L33
        C1g.A06(r6);
        String r5 = r6.getScheme();
        if (A01[6].length() == 32) goto L17;
        if (r5 == null) goto L16;
    L14:
        String r7 = r5.toLowerCase(Locale.ROOT);
        C1g.A08(r7, A00(50, 16, 6));
        if (r7 == null) goto L16;
        if (C1g.A0C(r7, A00(15, 6, 32)) == false) goto L23;
    L30:
        return true;
    L23:
        if (C1g.A0C(r6.getHost(), A00(21, 15, 49)) == false) goto L38;
        String r8 = r6.getPath();
        if (r8 != null) goto L27;
    L32:
        boolean r4 = false;
    L29:
        if (r4 == true) goto L30;
        return false;
    L27:
        if (AnonymousClass06.A07(r8, A00(0, 6, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), false, 2, null) != true) goto L32;
        r4 = true;
        goto L29
    L38:
        return false;
    L16:
        return false;
    L17:
        String[] r10 = A01;
        r10[3] = "hxXjqnt3J8MipBVWaydfLCeyVdA2hnI4";
        r10[2] = "mNw3nO79D4MJpcDCPUDZwSR6RaPlXjNk";
        if (r5 == null) goto L16;
    L33:
        return true;
    L35:
        throw new RuntimeException();
    }

    @JvmStatic
    public final String A03(Uri r9) {
        if (r9 != null) goto L6;
        return null;
    L6:
        if (A02(r9) == false) goto L8;
        return null;
    L8:
        Iterator r6 = C2054kQ.A09().iterator();
    L9:
        boolean r5 = r6.hasNext();
        String[] r3 = A01;
        if (r3[7].length() == r3[4].length()) goto L49;
        String[] r4 = A01;
        r4[3] = "cq8AP5nJp6MHzKv7Fyv9OKnr2LdcXxMx";
        r4[2] = "2i9dHveX3zMngYmJsUYoUfEAAZb6oey7";
        String r7 = A00(10, 5, 122);
        String r8 = A00(6, 4, 102);
        String r10 = A00(50, 16, 6);
        if (r5 == false) goto L32;
        String param = r9.getQueryParameter((String) r6.next());
        if (param == null) goto L9;
        if ((!AnonymousClass04.A02(param)) == false) goto L9;
        Uri r11 = AbstractC2354pP.A00(param);     // Catch: SecurityException -> L50
        C1g.A06(r11);
        String param2 = r11.getScheme();
        if (param2 == null) goto L31;
        String r12 = param2.toLowerCase(Locale.ROOT);
        C1g.A08(r12, r10);
    L22:
        if (C1g.A0C(r12, r8) == true) goto L28;
        boolean r13 = C1g.A0C(r12, r7);
        String[] r14 = A01;
        if (r14[7].length() != r14[4].length()) goto L25;
        if (r13 == false) goto L9;
    L25:
        A01[0] = "LmrebXgT8l7tt0oYZ94BNEJMt49W9u";
        if (r13 == false) goto L9;
    L28:
        return r11.toString();
    L31:
        r12 = null;
        goto L22
    L32:
        String param3 = r9.getScheme();
        if (param3 == null) goto L46;
        String scheme = param3.toLowerCase(Locale.ROOT);
        C1g.A08(scheme, r10);
    L36:
        if (C1g.A0C(scheme, r8) == true) goto L42;
        boolean r15 = C1g.A0C(scheme, r7);
        if (A01[6].length() == 32) goto L43;
        String[] r16 = A01;
        r16[1] = "KV8fk";
        r16[5] = "d3jITbKLO0sR";
        if (r15 == true) goto L42;
    L47:
        return null;
    L43:
        String[] r17 = A01;
        r17[3] = "0oHxLEndN3MKS2ZDrq77j2Kvj45sqgXr";
        r17[2] = "57qeRm75soMgQWHUXVQmato4yVZ3hQq8";
        if (r15 == false) goto L47;
    L42:
        return r9.toString();
    L46:
        scheme = null;
        goto L36
    L49:
        throw new RuntimeException();
    }
}
