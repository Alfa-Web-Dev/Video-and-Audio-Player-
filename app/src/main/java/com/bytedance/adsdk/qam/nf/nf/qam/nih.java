package com.bytedance.adsdk.qam.nf.nf.qam;

import com.bytedance.adsdk.qam.sks;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nih implements com.bytedance.adsdk.qam.nf.nf.qam {
    private com.bytedance.adsdk.qam.nf.qam.qam lej;
    private String nf;
    private com.bytedance.adsdk.qam.nf.nf.qam[] qam;
    private boolean sh;

    public nih(String r3) {
        this.nf = r3;
    }

    public boolean lej() {
        return this.sh;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.nf);
        r3.append("(");
        com.bytedance.adsdk.qam.nf.nf.qam[] r4 = this.qam;
        if (r4 != null) goto L5;
    L10:
        r3.append(")");
        return r3.toString();
    L5:
        if (r4.length <= 0) goto L10;
        int r5 = 0;
    L7:
        com.bytedance.adsdk.qam.nf.nf.qam[] r6 = this.qam;
        if (r5 >= r6.length) goto L10;
        r3.append(r6[r5].nf());
        r3.append(",");
        r5 = r5 + 1;
        goto L7
    }

    public void qam(com.bytedance.adsdk.qam.nf.nf.qam[] r3) {
        this.qam = r3;
    }

    public void qam(boolean r3) {
        this.sh = r3;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r5) {
        com.bytedance.adsdk.qam.nf.qam.qam r3 = new com.bytedance.adsdk.qam.nf.qam.qam();
        this.lej = r3;
        r3.qam(this.nf);
        Object[] r4 = new Object[this.qam.length];
        int r6 = 0;
    L3:
        com.bytedance.adsdk.qam.nf.nf.qam[] r7 = this.qam;
        if (r6 >= r7.length) goto L9;
        com.bytedance.adsdk.qam.nf.nf.qam r8 = r7[r6];
        if (r8 == null) goto L8;
        r4[r6] = r8.qam(r5);
    L8:
        r6 = r6 + 1;
        goto L3
    L9:
        this.lej.qam(r4);
        return sks.qam(this.nf).qam(r5.get("default_key"), r4);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return com.bytedance.adsdk.qam.nf.sh.nf.qam;
    }
}
