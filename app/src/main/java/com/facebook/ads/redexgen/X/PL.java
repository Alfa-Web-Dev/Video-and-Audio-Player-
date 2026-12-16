package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class PL {
    public static byte[] A01;
    public static String[] A02;
    public final Map<Integer, PK> A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A02[2].length() != 3) goto L8;
        A02[4] = "TfJQcclkNqpSqrpu";
        r7[r8] = (byte) (r3 ^ 9);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{41, 10, 24, 14, 39, 10, 31, 14, 5, 8, 18, 8, 43, 54, 54, 39, 48, 19, 44, 48, 42, 55, 42, 44, 45, 65, 115, 127, 98, 126, 123, 124, 117, 64, 115, 102, 119};
    }

    static {
        A02 = new String[]{"T1WONoMoNswt", "h95A9DDID2vy51YJ5wTrOXhJwWEWA5M6", "BNh", "qYCUhreSRwGU8bTsLEFLm0uZ8opPUzs2", "o2FupUf2MvleyHmS", "1Ictx1ghV5lK6qxO9G", "z6g5eCQjfqntXruTrk2yHJwNc84H20ye", "RpoIaAfZP"};
        A01();
    }

    public PL(String r10) {
        this.A00 = new HashMap();
        if (r10 != null) goto L14;
        return;
    L14:
        if (r10.isEmpty() == true) goto L19;
        JSONArray r4 = new JSONArray(r10);     // Catch: Exception -> L13
        int jitter = 0;
    L9:
        if (jitter >= r4.length()) goto L18;
        JSONObject r7 = r4.getJSONObject(jitter);     // Catch: Exception -> L13
        int r8 = r7.getInt(A00(17, 8, 74));     // Catch: Exception -> L13
        int samplingRate = r7.getInt(A00(0, 11, 98));     // Catch: Exception -> L13
        int position = r7.getInt(A00(11, 6, 75));     // Catch: Exception -> L13
        PK r3 = new PK(this, samplingRate, position, r7.getInt(A00(25, 12, 27)));     // Catch: Exception -> L13
        this.A00.put(Integer.valueOf(r8), r3);     // Catch: Exception -> L13
        jitter = jitter + 1;     // Catch: Exception -> L13
    L18:
        return;
    L19:
        return;
    }

    public final PK A02() {
        if (this.A00.containsKey(0) == true) goto L5;
        return null;
    L5:
        return this.A00.get(0);
    }
}
