package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.qam$qam, reason: collision with other inner class name */
    static class C0070qam {
        static final Random qam = null;

        static {
            qam = qam.lej();
        }
    }

    public static String lej(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r4;
    L5:
        if (r4.length() < 49) goto L12;
        String r3 = qam(r4.substring(1, 33), 32);
        String r5 = r4.substring(33, 49);
        if (r5 == null) goto L13;
        if (r3 != null) goto L10;
        return r4;
    L10:
        return com.bytedance.sdk.component.jdl.qam.nf(r4.substring(49), r5, r3);
    L13:
        return r4;
    L12:
        return r4;
    }

    public static String nf(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r4;
    L5:
        String r3 = qam();
        String r5 = qam(r3, 32);
        String r6 = nf();
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        String r7 = com.bytedance.sdk.component.jdl.qam.qam(r4, r6, r5);
    L11:
        return 3 + r3 + r6 + r7;
    L9:
        r7 = null;
        goto L11
    }

    public static JSONObject qam(JSONObject r3) {
        if (r3 != null) goto L6;
        return new JSONObject();
    L6:
        return qam(r3.toString());
    }

    public static JSONObject qam(String r9) {
        JSONObject r3 = new JSONObject();
        if (TextUtils.isEmpty(r9) == false) goto L20;
    L19:
        return r3;
    L20:
        String r4 = nf(r9);     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r3.put(PglCryptUtils.KEY_MESSAGE, r4);     // Catch: Throwable -> L10
        r3.put("cypher", 3);     // Catch: Throwable -> L10
        return r3;
    L12:
        r3.put(PglCryptUtils.KEY_MESSAGE, r9);     // Catch: Throwable -> L10
        r3.put("cypher", 0);     // Catch: Throwable -> L10
        return r3;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "XuAuhxqsffSUWPVSiAiXIU/mDrcg", 64);
        r3.put(PglCryptUtils.KEY_MESSAGE, r9);     // Catch: Throwable -> L17
        r3.put("cypher", 0);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "XuAuhxqsffSUWPVSiAiXIU/mDrcg", 68);
        th.getMessage();
        goto L19
    }

    public static Random lej() {
        if (Build.VERSION.SDK_INT < 26) goto L10;
        return com.bytedance.sdk.component.no.qam.wc.a.a();
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "XOs5pwKybciNY9lOmBCuK14=", 180);
        return new SecureRandom();
    L10:
        return new SecureRandom();
    }

    public static String nf() {
        String r3 = qam(8);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.length() != 16) goto L10;
        return r3;
    L10:
        return null;
    }

    public static String qam() {
        String r3 = qam(16);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.length() != 32) goto L10;
        return r3;
    L10:
        return null;
    }

    public static String qam(String r3, int r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() != r4) goto L10;
        int r5 = r4 / 2;
        return r3.substring(r5, r4) + r3.substring(0, r5);
    L10:
        return null;
    }

    public static String qam(int r4) {
        byte[] r5 = new byte[r4];     // Catch: Exception -> L4
        C0070qam.qam.nextBytes(r5);     // Catch: Exception -> L4
        return jdl.qam(r5);
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "S/wikRa/bPWBRNNSgSK0Og==", 170);
        return null;
    }
}
