package com.bytedance.sdk.component.no.qam.wc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.no.qam.no;
import com.tiktok.util.UrlConst;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements nf {
    private final jdl nf;
    private final Context qam;

    @SuppressLint({"StaticFieldLeak"})
    private class qam extends com.bytedance.sdk.component.no.qam.jdl.jdl {
        private final String lej;
        private final sh nf;
        final /* synthetic */ lej qam;
        private final Map<String, String> sh;

        /* synthetic */ qam(lej r3, sh r4, String r5, Map r6, AnonymousClass1 r7) {
            this(r3, r4, r5, r6);
        }

        private String lej(String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L5;
            return r6;
        L5:
            if (r6.contains("{TS}") == false) goto L7;
        L8:
            long r3 = System.currentTimeMillis();
            r6 = r6.replace("{TS}", String.valueOf(r3)).replace("__TS__", String.valueOf(r3));
        L10:
            if (r6.contains("{UID}") == true) goto L14;
            if (r6.contains("__UID__") == true) goto L14;
            return r6;
        L14:
            if (TextUtils.isEmpty(this.lej) == false) goto L16;
            return r6;
        L16:
            return r6.replace("{UID}", this.lej).replace("__UID__", this.lej);
        L7:
            if (r6.contains("__TS__") == false) goto L10;
            goto L8
        }

        String nf(String r5) {
            if (TextUtils.isEmpty(r5) == true) goto L9;
            return r5.replace("[ss_random]", String.valueOf(lej.nf().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        L10:
            return r5;
        L9:
            return r5;
        }

        boolean qam(String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return false;
        L5:
            if (r3.startsWith("http://") == false) goto L7;
            return true;
        L7:
            if (r3.startsWith(UrlConst.HTTPS) == false) goto L13;
            return true;
        L13:
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.no.qam.jdl r3 = no.wc().qi();
            if (r3 != null) goto L5;
            return;
        L5:
            if (no.wc().jdl() != null) goto L8;
            return;
        L8:
            if (r3.lej() == true) goto L11;
            return;
        L11:
            if (qam(this.nf.nf()) == true) goto L14;
            return;
        L14:
            if (this.nf.sh() < r3.lej(this.nf.wc())) goto L66;
            lej.qam(this.qam).lej(this.nf);
            return;
        L66:
            if (this.nf.dvi() == false) goto L21;
            lej.qam(this.qam).qam(this.nf);     // Catch: Throwable -> L61
        L21:
            if (r3.qam(this.qam.qam()) == false) goto L69;
            long r4 = System.currentTimeMillis();     // Catch: Throwable -> L61
            String r5 = this.nf.nf();     // Catch: Throwable -> L61
            if (r3.wc() != 0) goto L28;
            r5 = lej(this.nf.nf());     // Catch: Throwable -> L61
            if (this.nf.lej() == false) goto L28;
            r5 = nf(r5);     // Catch: Throwable -> L61
        L28:
            com.bytedance.sdk.component.no.qam.jdl.lej r6 = r3.nih();     // Catch: Throwable -> L61
            if (r6 == null) goto L70;
            r6.qam("User-Agent", r3.xi());     // Catch: Throwable -> L61
            r6.qam("csj_client_source_from", "1");     // Catch: Throwable -> L61
            if (this.sh == null) goto L38;
            JSONObject r7 = new JSONObject();     // Catch: Throwable -> L61
            Iterator<Map.Entry<String, String>> r8 = this.sh.entrySet().iterator();     // Catch: Throwable -> L61
        L35:
            if (r8.hasNext() == false) goto L37;
            Map.Entry<String, String> r9 = r8.next();     // Catch: Throwable -> L61
            r7.put(r9.getKey(), r9.getValue());     // Catch: Throwable -> L61
            goto L35
        L37:
            r6.qam("csj_extra_info", r7.toString());     // Catch: Throwable -> L61
        L38:
            r6.qam(r5);     // Catch: Throwable -> L61
            com.bytedance.sdk.component.no.qam.jdl.sh r10 = r6.qam();     // Catch: Throwable -> L42
            r10.qam();     // Catch: Throwable -> L60
        L43:
            sh r11 = this.nf;     // Catch: Throwable -> L61
            r11.qam(r11.sh() + 1);     // Catch: Throwable -> L61
            if (r10 != null) goto L46;
        L48:
            if (r10 == null) goto L50;
            this.nf.nf(r10.nf());     // Catch: Throwable -> L61
            this.nf.lej(r10.lej());     // Catch: Throwable -> L61
        L50:
            if (r10 != null) goto L52;
        L54:
            this.nf.nf();     // Catch: Throwable -> L61
            if (this.nf.sh() < r3.lej(this.nf.wc())) goto L57;
            lej.qam(this.qam).lej(this.nf);     // Catch: Throwable -> L61
            this.nf.nf();     // Catch: Throwable -> L61
        L58:
            r3.qam(false, this.nf.qgq(), System.currentTimeMillis() - r4, this.nf);     // Catch: Throwable -> L61
            return;
        L57:
            lej.qam(this.qam).nf(this.nf);     // Catch: Throwable -> L61
            goto L58
        L52:
            if (r10.nf() != 8848) goto L54;
            r10.lej();     // Catch: Throwable -> L61
            lej.qam(this.qam).lej(this.nf);     // Catch: Throwable -> L61
            goto L58
        L46:
            if (r10.qam() == false) goto L48;
            lej.qam(this.qam).lej(this.nf);     // Catch: Throwable -> L61
            this.nf.nf();     // Catch: Throwable -> L61
            r3.qam(true, 200, System.currentTimeMillis() - r4, this.nf);     // Catch: Throwable -> L61
            return;
        L42:
            r10 = null;
            goto L43
        L70:
            return;
        L69:
            return;
        }

        private qam(lej r3, sh r4, String r5, Map<String, String> r6) {
            this.qam = r3;
            super("AdsStats");
            this.nf = r4;
            this.lej = r5;
            this.sh = r6;
        }
    }

    public lej(Context r3, jdl r4) {
        this.qam = r3;
        this.nf = r4;
    }

    private static Random lej() {
        if (Build.VERSION.SDK_INT < 26) goto L9;
        return a.a();
    L7:
        return new SecureRandom();
    L9:
        return new SecureRandom();
    }

    static /* synthetic */ Random nf() {
        return lej();
    }

    static /* synthetic */ jdl qam(lej r3) {
        return r3.nf;
    }

    static /* synthetic */ void qam(lej r3, List r4, String r5, boolean r6) {
        r3.qam(r4, r5, r6);
    }

    public Context qam() {
        Context r3 = this.qam;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return no.wc().jdl();
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.nf
    public void qam(String r12, List<String> r13, boolean r14, Map<String, String> r15, int r16, String r17) {
        com.bytedance.sdk.component.no.qam.jdl r3 = no.wc().qi();
        if (r3 != null) goto L5;
        return;
    L5:
        if (no.wc().jdl() != null) goto L7;
        return;
    L7:
        if (r3.sh() != null) goto L10;
        return;
    L10:
        if (r3.lej() == false) goto L25;
        if (r13 != null) goto L14;
        return;
    L14:
        if (r13.size() == 0) goto L23;
        Iterator<String> r18 = r13.iterator();
    L17:
        if (r18.hasNext() == false) goto L26;
        r3.sh().execute(new qam(this, new sh(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), r18.next(), r14, r16, r17), r12, r15, null));
        goto L17
    L26:
        return;
    L23:
        return;
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.nf
    public Runnable qam(final sh r3, final String r4, final Map<String, String> r5) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (TextUtils.isEmpty(r3.qam()) == false) goto L7;
        return null;
    L7:
        return new AnonymousClass1(this, r3, r4, r5);
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.nf
    public void qam(final String r4, final boolean r5) {
        com.bytedance.sdk.component.no.qam.jdl r3 = no.wc().qi();
        if (r3 != null) goto L5;
        return;
    L5:
        if (no.wc().jdl() != null) goto L8;
        return;
    L8:
        if (r3.lej() == false) goto L17;
        final String r6 = "trackFailedUrls";
        com.bytedance.sdk.component.no.qam.jdl.jdl r7 = new AnonymousClass2(this, r6, r4, r5);
        r7.qam(1);
        if (r3.sh() == null) goto L15;
        r3.sh().execute(r7);
        return;
    L15:
        return;
    }

    private void qam(List<sh> r9, String r10, boolean r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.size() == 0) goto L19;
        com.bytedance.sdk.component.no.qam.jdl r3 = no.wc().qi();
        Iterator<sh> r12 = r9.iterator();
    L7:
        if (r12.hasNext() == false) goto L20;
        sh r4 = r12.next();
        if (r3 != null) goto L11;
    L13:
        String r5 = r10;
    L14:
        r10 = r5;
        goto L7
    L11:
        if (r3.sh() == null) goto L13;
        r4.qam(r11);
        r5 = r10;
        qam r6 = new qam(this, r4, r5, null, null);
        r3.sh().execute(r6);
        goto L14
    L20:
        return;
    }
}
