package com.bytedance.sdk.openadsdk.sh.qam.qam;

import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    private static int qam = -1;

    private static class qam {
        public static qam qam;
        private int lej;
        private final HashSet<String> nf;

        static {
            qam = new qam();
        }

        public qam() {
            this.nf = new HashSet();
            this.lej = 0;
        }

        public boolean qam(String r3) {
            boolean r4 = this.nf.contains(r3);
            int r5 = this.lej;
            if (r5 != 0) goto L6;
            if (r4 == false) goto L6;
            return true;
        L6:
            if (1 != r5) goto L9;
            if (r4 == true) goto L11;
            return true;
        L11:
            return false;
        L9:
            return false;
        }

        public qam(String r4) {
            this.nf = new HashSet();
            int r3 = 0;
            this.lej = 0;
            JSONObject r5 = new JSONObject(r4);     // Catch: Exception -> L10
            this.lej = r5.optInt("mode", this.lej);     // Catch: Exception -> L10
            JSONArray r6 = r5.optJSONArray("types");     // Catch: Exception -> L10
            if (r6 != null) goto L6;
            return;
        L6:
            if (r3 >= r6.length()) goto L15;
            this.nf.add(r6.optString(r3));     // Catch: Exception -> L10
            r3 = r3 + 1;
            goto L6
        L15:
            return;
        }
    }

    static {
    }

    public static boolean nf() {
        if (qam() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public static int qam() {
        if (qam != (-1)) goto L6;
        qam = com.bytedance.sdk.openadsdk.sks.jdl.qam("send_log_type", 2);
    L6:
        return qam;
    }

    public static boolean qam(String r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        qam r3 = (qam) com.bytedance.sdk.openadsdk.sks.jdl.qam("stats_new_log", qam.qam, new AnonymousClass1());
        if (r3 != null) goto L9;
        return false;
    L9:
        return r3.qam(r4);
    }
}
