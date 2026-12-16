package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2145lw {
    public static byte[] A04;
    public static String[] A05;
    public final String A00;
    public final String A01;
    public final Map<EnumC2149m0, List<String>> A02;
    public final JSONObject A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 9);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {-23, -18, -27, -38, -69, -72, -78};
        String[] r4 = A05;
        String r5 = r4[2];
        String r6 = r4[5];
        if (r5.length() != r6.length()) goto L5;
        String[] r7 = A05;
        r7[4] = "sekG1ort6wl";
        r7[7] = "5zf1LSqUL7z";
        A04 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"MRuBx", "tnrUNtkj", "pjyIxrC6Yt5E7Bc8e3CsDS5x0xMg", "2xISKY0hJDtdJSu4Q6JXzE3xpGdbyGij", "ditV1dZQcpc", "LaRPF5Qegj7e827D6k5bX2o3j9w5", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ieJW9hY3GIu"};
        A01();
    }

    public C2145lw(String r7, String r8, JSONObject r9, JSONArray r10) {
        this.A02 = new HashMap();
        this.A00 = r7;
        this.A01 = r8;
        this.A03 = r9;
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.length() == 0) goto L28;
        EnumC2149m0[] r5 = EnumC2149m0.values();
        int r4 = r5.length;
        int r3 = 0;
    L8:
        if (r3 >= r4) goto L10;
        EnumC2149m0 r6 = r5[r3];
        this.A02.put(r6, new LinkedList());
        r3 = r3 + 1;
        goto L8
    L10:
        int r11 = 0;
    L11:
        int i3 = r10.length();
        if (r11 >= i3) goto L19;
        JSONObject r12 = r10.getJSONObject(r11);     // Catch: Exception -> L20
        String trackerUrl = r12.getString(A00(0, 4, 108));     // Catch: Exception -> L20
        String trackerTypeStr = r12.getString(A00(4, 3, 61));     // Catch: Exception -> L20
        EnumC2149m0 r13 = EnumC2149m0.valueOf(trackerUrl.toUpperCase(Locale.US));     // Catch: Exception -> L20
        if (TextUtils.isEmpty(trackerTypeStr) == true) goto L18;
        List<String> r14 = this.A02.get(r13);     // Catch: Exception -> L20
        if (r14 == null) goto L18;
        r14.add(trackerTypeStr);     // Catch: Exception -> L20
    L18:
        r11 = r11 + 1;
        goto L11
    L19:
        return;
    }

    public final String A02() {
        return this.A00;
    }

    public final List<String> A03(EnumC2149m0 r3) {
        return this.A02.get(r3);
    }

    public final JSONObject A04() {
        return this.A03;
    }
}
