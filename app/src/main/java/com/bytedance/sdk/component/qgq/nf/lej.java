package com.bytedance.sdk.component.qgq.nf;

import android.text.TextUtils;
import com.bytedance.sdk.component.nf.qam.dvi;
import com.bytedance.sdk.component.nf.qam.oe;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lej {
    private long dvi;
    String jdl;
    protected dvi lej;
    private List<String> nf;
    protected boolean nih;
    protected final Map<String, String> no;
    private String qam;
    protected String qgq;
    protected String sh;
    int wc;
    protected com.bytedance.sdk.openadsdk.qz.sh xi;

    public lej(dvi r5) {
        this.sh = null;
        this.no = new HashMap();
        this.qgq = null;
        this.qam = null;
        this.dvi = 30000;
        this.nih = false;
        this.lej = r5;
        sh(UUID.randomUUID().toString());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "B+cjnBfi", 93);
        th.getMessage();
    }

    public final com.bytedance.sdk.component.qgq.nf jdl() {
        no();
        com.bytedance.sdk.component.qgq.nf r3 = qam();     // Catch: Throwable -> L13
        if (r3 != null) goto L17;
    L11:
        xi();     // Catch: Throwable -> L9
        return r3;
    L17:
    L9:
        th = th;
    L15:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "XvYolhaobA==", 169);
        xi();
        return r3;
    L6:
        if (r3.wc() == false) goto L11;
        qgq();     // Catch: Throwable -> L9
        return r3;
    L13:
        th = th;
        r3 = null;
        goto L15
    }

    public String lej() {
        return this.qam;
    }

    public void nf(String r3) {
        this.jdl = r3;
    }

    protected void no() {
        if (this.xi == null) goto L19;
        dvi r3 = this.lej;     // Catch: Throwable -> L11
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.qam() == null) goto L18;
        this.lej.qam().qam(this.xi);     // Catch: Throwable -> L11
        return;
    L18:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "SesumhG4WtOBWMM=", 289);
        return;
    }

    public abstract com.bytedance.sdk.component.qgq.nf qam();

    public abstract void qam(com.bytedance.sdk.component.qgq.qam.qam r3);

    public void qam(com.bytedance.sdk.openadsdk.qz.sh r3) {
        this.xi = r3;
    }

    protected void qgq() {
        if (this.xi == null) goto L19;
        dvi r3 = this.lej;     // Catch: Throwable -> L11
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.qam() == null) goto L18;
        this.lej.qam().nf(this.xi);     // Catch: Throwable -> L11
        return;
    L18:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "SesumhG4WtKDSdJOnw==", 304);
        return;
    }

    public void sh(Map<String, String> r4) {
        if (r4 == null) goto L7;
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L5:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<String, String> r3 = r5.next();
        this.no.put(r3.getKey(), r3.getValue());
        goto L5
    L9:
        return;
    }

    public String wc() {
        return this.qgq;
    }

    protected void xi() {
        if (this.xi == null) goto L19;
        dvi r3 = this.lej;     // Catch: Throwable -> L11
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.qam() == null) goto L18;
        this.lej.qam().lej(this.xi);     // Catch: Throwable -> L11
        return;
    L18:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "SesumhG4T8aJRg==", 318);
        return;
    }

    public void lej(String r3) {
        this.qgq = r3;
    }

    public void nf(String r3, String r4) {
        this.no.put(r3, r4);
    }

    public void qam(List<String> r3) {
        this.nf = r3;
    }

    public void nf() {
        if (this.sh == null) goto L27;
        dvi r3 = this.lej;
        if (r3 == null) goto L40;
        com.bytedance.sdk.component.nf.qam.sh r4 = r3.nf();
        monitor-enter(r4);
        Iterator<com.bytedance.sdk.component.nf.qam.nf> r5 = r4.lej().iterator();     // Catch: Throwable -> L15
    L11:
        if (r5.hasNext() == false) goto L17;
        com.bytedance.sdk.component.nf.qam.nf r6 = r5.next();     // Catch: Throwable -> L15
        if (this.sh.equals(r6.qam().lej()) == false) goto L11;
        r6.lej();     // Catch: Throwable -> L15
        goto L11
    L17:
        Iterator<com.bytedance.sdk.component.nf.qam.nf> r7 = r4.sh().iterator();     // Catch: Throwable -> L15
    L19:
        if (r7.hasNext() == false) goto L23;
        com.bytedance.sdk.component.nf.qam.nf r8 = r7.next();     // Catch: Throwable -> L15
        if (this.sh.equals(r8.qam().lej()) == false) goto L19;
        r8.lej();     // Catch: Throwable -> L15
        goto L19
    L23:
        monitor-exit(r4);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L40:
        return;
    }

    public void qam(long r3, TimeUnit r4) {
        this.dvi = r4.toMillis(r3);
    }

    public void sh(String r3) {
        this.sh = r3;
    }

    protected void qam(oe.qam r3) {
        if (com.bytedance.sdk.component.qgq.qam.wc() == false) goto L11;
        List<String> r4 = this.nf;
        if (r4 != null) goto L7;
    L9:
        r3.qam(this.dvi);
        return;
    L7:
        if (r4.isEmpty() == true) goto L9;
        r3.qam(this.nf);
        goto L9
    }

    public String sh() {
        return this.sh;
    }

    protected void qam(String r3) {
        this.qam = r3;
    }

    public void qam(int r3) {
        this.wc = r3;
    }

    public final void nf(final com.bytedance.sdk.component.qgq.qam.qam r3) {
        no();
        qam(new AnonymousClass1(this, r3));
    }

    protected void nf(oe.qam r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.no.size() <= 0) goto L15;
        Iterator<Map.Entry<String, String>> r3 = this.no.entrySet().iterator();
    L8:
        if (r3.hasNext() == false) goto L22;
        Map.Entry<String, String> r4 = r3.next();
        String r6 = r4.getKey();
        if (TextUtils.isEmpty(r6) == true) goto L8;
        String r7 = r4.getValue();
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        r5.nf(r6, r7);
        goto L8
    L22:
        return;
    }
}
