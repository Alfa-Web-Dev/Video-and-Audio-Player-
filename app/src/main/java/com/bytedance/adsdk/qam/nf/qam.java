package com.bytedance.adsdk.qam.nf;

import com.bytedance.adsdk.qam.nf.lej.qam.jdl;
import com.bytedance.adsdk.qam.nf.lej.qam.lej;
import com.bytedance.adsdk.qam.nf.lej.qam.nf;
import com.bytedance.adsdk.qam.nf.lej.qam.nih;
import com.bytedance.adsdk.qam.nf.lej.qam.no;
import com.bytedance.adsdk.qam.nf.lej.qam.qgq;
import com.bytedance.adsdk.qam.nf.lej.qam.sh;
import com.bytedance.adsdk.qam.nf.lej.qam.wc;
import com.bytedance.adsdk.qam.nf.lej.qam.xi;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static final com.bytedance.adsdk.qam.nf.lej.qam qam = null;
    private String jdl;
    private com.bytedance.adsdk.qam.nf.nf.qam lej;
    private final com.bytedance.adsdk.qam.nf.lej.qam nf;
    private Deque<com.bytedance.adsdk.qam.nf.nf.qam> sh;

    static {
        int r3 = 8;
        wc[] r9 = {new nih(), new sh(), new xi(), new nf(), new jdl(), new com.bytedance.adsdk.qam.nf.lej.qam.qam(), new no(), new lej(), new qgq()};
        final com.bytedance.adsdk.qam.nf.lej.qam r4 = new AnonymousClass1();
    L3:
        if (r3 < 0) goto L5;
        final wc r5 = r9[r3];
        r3 = r3 - 1;
        r4 = new AnonymousClass2(r5, r4);
        goto L3
    L5:
        qam = r4;
    }

    private qam(String r3, com.bytedance.adsdk.qam.nf.lej.qam r4) {
        this.sh = new LinkedList();
        this.nf = r4;
        this.jdl = r3;
        qam();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new com.bytedance.adsdk.qam.qam.nf(r3, e);
    }

    public static qam qam(String r3) {
        return new qam(r3, qam);
    }

    private void qam() {
        int r3 = this.jdl.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        int r5 = this.nf.qam(this.jdl, r4, this.sh);
        if (r5 == r4) goto L8;
        r4 = r5;
        goto L3
    L8:
        throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.jdl.substring(0, r4));
    L9:
        ArrayList r6 = new ArrayList();
    L10:
        com.bytedance.adsdk.qam.nf.nf.qam r7 = this.sh.pollFirst();
        if (r7 == null) goto L13;
        r6.add(0, r7);
        goto L10
    L13:
        this.lej = com.bytedance.adsdk.qam.nf.jdl.nf.qam(r6, this.jdl, r4);
        this.sh = null;
    }

    public <T> T qam(JSONObject r3) {
        HashMap r4 = new HashMap();
        r4.put("default_key", r3);
        return (T) qam(r4);
    }

    public <T> T qam(Map<String, JSONObject> r3) {
        return (T) this.lej.qam(r3);
    }
}
