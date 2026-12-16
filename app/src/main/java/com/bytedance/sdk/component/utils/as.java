package com.bytedance.sdk.component.utils;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class as {
    private static nf qam;

    public interface nf {
        void qam(String r3, boolean r4, qam r5);
    }

    public static abstract class qam {
        public qam() {
        }

        public final String nf() {
            return qam().toString();
        L4:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aMoGuQy7bsKSDvZfnwWyKVj6HZQRvWTUp0/ZWJ4QtCdJ", "XOs5sBW5Z9OwS8VcgQI=", 30);
            return "";
        }

        public abstract JSONObject qam();
    }

    public static void qam(nf r3) {
        qam = r3;
    }

    public static void qam(String r3, qam r4) {
        nf r5 = qam;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.qam(r3, false, r4);
    }
}
