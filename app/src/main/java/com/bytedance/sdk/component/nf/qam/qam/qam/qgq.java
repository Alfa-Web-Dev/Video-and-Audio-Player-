package com.bytedance.sdk.component.nf.qam.qam.qam;

import android.text.TextUtils;
import com.bytedance.sdk.component.nf.qam.cd;
import com.bytedance.sdk.component.nf.qam.oe;
import com.bytedance.sdk.component.nf.qam.qi;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qgq extends cd {
    public static int nf = -2;
    public static int qam = -1;
    final int jdl;
    HttpURLConnection lej;
    String no;
    oe sh;
    String wc;

    static {
    }

    public qgq(HttpURLConnection r3, oe r4, int r5) {
        this.lej = r3;
        this.sh = r4;
        this.jdl = r5;
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        qi r3 = wc();     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.close();     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdI=", "WOIihgY=", 155);
    }

    public oe dvi() {
        return this.sh;
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public String jdl() throws IOException {
        if (TextUtils.isEmpty(this.wc) == true) goto L7;
        return this.wc;
    L7:
        return this.lej.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public int lej() {
        return this.jdl;
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public long nf() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public Map<String, List<String>> nih() {
        HttpURLConnection r3 = this.lej;
        if (r3 != null) goto L7;
        return new HashMap();
    L7:
        return r3.getHeaderFields();
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public com.bytedance.sdk.component.nf.qam.wc no() {
        if (this.lej == null) goto L5;
        ArrayList r3 = new ArrayList();
        Iterator<Map.Entry<String, List<String>>> r4 = this.lej.getHeaderFields().entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L18;
        Map.Entry<String, List<String>> r5 = r4.next();
        Iterator<String> r6 = r5.getValue().iterator();
    L11:
        if (r6.hasNext() == false) goto L8;
        String r7 = r6.next();
        if ("Content-Range".equalsIgnoreCase(r5.getKey()) == false) goto L16;
        if (lej() == 206) goto L11;
    L16:
        r3.add(r5.getKey());
        r3.add(r7);
        goto L11
    L18:
        return new com.bytedance.sdk.component.nf.qam.wc((String[]) r3.toArray(new String[r3.size()]));
    L5:
        return new com.bytedance.sdk.component.nf.qam.wc(new String[0]);
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public long qam() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public com.bytedance.sdk.component.nf.qam.nih qgq() {
        if (dvi() != null) goto L5;
        return null;
    L5:
        if (dvi().nf != null) goto L8;
        return null;
    L8:
        return new com.bytedance.sdk.component.nf.qam.nih(dvi().nf);
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public boolean sh() {
        int r3 = this.jdl;
        if (r3 >= 200) goto L5;
        return false;
    L5:
        if (r3 >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public qi wc() {
        oe r3 = this.sh;
        if (r3 == null) goto L7;
        com.bytedance.sdk.component.lej.qam.qam r4 = r3.nf;
        if (r4 == null) goto L7;
        r4.dvi();
    L7:
        xi r5 = null;
        HttpURLConnection r6 = this.lej;     // Catch: Throwable -> L23 Exception -> L25
        if (r6 != null) goto L16;
        oe r7 = this.sh;
        if (r7 == null) goto L15;
        com.bytedance.sdk.component.lej.qam.qam r8 = r7.nf;
        if (r8 == null) goto L15;
        r8.mug();
    L15:
        return null;
    L16:
        xi r9 = new xi(r6);     // Catch: Throwable -> L23 Exception -> L25
        oe r10 = this.sh;
        if (r10 == null) goto L22;
        com.bytedance.sdk.component.lej.qam.qam r11 = r10.nf;
        if (r11 == null) goto L22;
        r11.mug();
    L22:
        return r9;
    L23:
        th = move-exception;
        oe r12 = this.sh;
        if (r12 == null) goto L44;
        com.bytedance.sdk.component.lej.qam.qam r13 = r12.nf;
        if (r13 == null) goto L44;
        r13.mug();
    L44:
        throw th;
    L25:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdI=", "WeEpjA==", 100);     // Catch: Throwable -> L23
        HttpURLConnection r14 = this.lej;     // Catch: Throwable -> L30
        r5 = new xi(r14, r14.getErrorStream());     // Catch: Throwable -> L30
    L33:
        oe r15 = this.sh;
        if (r15 == null) goto L38;
        com.bytedance.sdk.component.lej.qam.qam r16 = r15.nf;
        if (r16 == null) goto L38;
        r16.mug();
    L38:
        return r5;
    L30:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdI=", "WeEpjA==", 103);     // Catch: Throwable -> L23
        th.getMessage();     // Catch: Throwable -> L23
        goto L33
    }

    @Override // com.bytedance.sdk.component.nf.qam.cd
    public String xi() {
        return this.no;
    }

    public void qam(String r3) {
        this.no = r3;
    }

    public qgq(int r3, String r4, oe r5) {
        this.wc = r4;
        this.sh = r5;
        this.jdl = r3;
    }

    public qgq(int r3, String r4, oe r5, String r6) {
        this.wc = r4;
        this.sh = r5;
        this.jdl = r3;
        this.no = r6;
    }
}
