package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.util.Log;
import android.view.Window;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2449qx {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{75, 44, 126, 67, 88, 94, 75, 79, 82, 84, 85, 27, 82, 85, 27, 76, 82, 85, 95, 84, 76, 27, 82, 85, 93, 84, 27, 88, 83, 94, 88, 80, 28, 18, 14, 16, 2, 22, 5, 19, 119, 123, 110, 115, 104, 114, 106, 120, 10, 27, 25, 22, 26, 22, 7, 18, 22, 13, 90, 89};
    }

    static {
        A01 = new String[]{"75", "", "84T1cPcVhFaG3gZ5iFCuz5VGfvW435Ys", "hmgtvPST3LKdfFpjmmFZYvFoyIGtsiKE", "1o0hQSlG2MREJWQYXtVsar2Zo68mKpVL", "LjPyS32kIH6YipP2gsYrsbvo7R8K", "pRhgJcRZc8j2ATnbWVmWTgInp0JNCNsL", "EpPf5pm3Rz1UtI6LaI9QQC8GFK2ymH0S"};
        A02();
        A02 = C2449qx.class.getSimpleName();
    }

    public C2449qx() {
    }

    public static Map<String, String> A01(@Nullable C0952Hc r8) {
        HashMap r6 = new HashMap();
        if (r8 != null) goto L27;
        return r6;
    L27:
        r6.put(A00(40, 3, 111), String.valueOf(A04(r8)));     // Catch: Exception -> L24
        Activity r3 = r8.A0E();     // Catch: Exception -> L24
        if (r3 == null) goto L26;
        Window r4 = r3.getWindow();     // Catch: Exception -> L24
        if (r4 == null) goto L26;
        int r5 = r4.getAttributes().flags;     // Catch: Exception -> L24
        int flags = r4.getAttributes().type;     // Catch: Exception -> L24
        r6.put(A00(58, 2, 94), Integer.toString(flags));     // Catch: Exception -> L24
        int type = 4194304 & r5;
        String r7 = A00(1, 1, 110);
        String r9 = A00(0, 1, 8);
        if (type <= 0) goto L13;
        String r10 = r7;
    L14:
        r6.put(A00(48, 5, 14), r10);     // Catch: Exception -> L24
        if (A01[1].length() == 23) goto L23;
        A01[7] = "fwmMHJhcrVWyeAGw8Re8ymmckApbJBDL";
        int type2 = 524288 & r5;
        if (type2 > 0) goto L21;
        r7 = r9;
    L21:
        r6.put(A00(53, 5, 18), r7);     // Catch: Exception -> L24
        goto L26
    L23:
        throw new RuntimeException();
    L13:
        r10 = r9;
    L26:
        return r6;
    L24:
        e = move-exception;
        Log.e(A02, A00(2, 30, 72), e);
        InterfaceC2127le r11 = r8.A08();
        int type3 = AbstractC2128lf.A2T;
        C2129lg r12 = new C2129lg(e);
        r11.ABz(A00(43, 5, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), type3, r12);
        goto L26
    }

    public static boolean A03(C0952Hc r3) {
        return !C2429qd.A04(A01(r3));
    }

    public static boolean A04(C0952Hc r3) {
        KeyguardManager keyguardManager = (KeyguardManager) r3.getSystemService(A00(32, 8, 4));
        if (keyguardManager != null) goto L5;
    L8:
        return false;
    L5:
        if (keyguardManager.inKeyguardRestrictedInputMode() == false) goto L8;
        return true;
    }
}
