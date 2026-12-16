package com.bytedance.sdk.component.adexpress.sh;

import android.net.Uri;
import android.text.TextUtils;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes2.dex */
public class xi {

    public static final enum qam extends Enum<qam> {
        public static final qam jdl = null;
        public static final qam lej = null;
        public static final qam nf = null;
        private static final /* synthetic */ qam[] no = null;
        public static final qam qam = null;
        public static final qam sh = null;
        private String wc;

        static {
            qam r3 = new qam("HTML", 0, "text/html");
            qam = r3;
            qam r4 = new qam("CSS", 1, "text/css");
            nf = r4;
            qam r5 = new qam("JS", 2, "application/x-javascript");
            lej = r5;
            qam r6 = new qam("IMAGE", 3, "image/*");
            sh = r6;
            qam r7 = new qam(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 4, "video/mp4");
            jdl = r7;
            no = new qam[]{r3, r4, r5, r6, r7};
        }

        private qam(String r3, int r4, String r5) {
            super(r3, r4);
            this.wc = r5;
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) no.clone();
        }

        public String qam() {
            return this.wc;
        }
    }

    public static qam qam(String r5) {
        qam r3 = qam.sh;
        if (TextUtils.isEmpty(r5) == false) goto L41;
    L40:
        return r3;
    L41:
        String r6 = Uri.parse(r5).getPath();     // Catch: Throwable -> L10
        if (r6 == null) goto L40;
        if (r6.endsWith(".css") == false) goto L13;
        return qam.nf;
    L13:
        if (r6.endsWith(".js") == false) goto L17;
        return qam.lej;
    L17:
        if (r6.endsWith(".jpg") == true) goto L40;
        if (r6.endsWith(".gif") == true) goto L40;
        if (r6.endsWith(".png") == true) goto L40;
        if (r6.endsWith(".jpeg") == true) goto L40;
        if (r6.endsWith(".webp") == true) goto L40;
        if (r6.endsWith(".bmp") == true) goto L40;
        if (r6.endsWith(".ico") == true) goto L40;
        if (r6.endsWith(".html") == false) goto L36;
        return qam.qam;
    L36:
        if (r6.endsWith(".mp4") == false) goto L40;
        return qam.jdl;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ804lGxA==", "bvwhoBe1ZdQ=", "XOs5uAqxbA==", 42);
        goto L40
    }
}
