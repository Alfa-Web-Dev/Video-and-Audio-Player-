package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class bb implements com.bytedance.adsdk.qam.nf.nf.nf {
    private com.bytedance.adsdk.qam.nf.nf.qam lej;
    private com.bytedance.adsdk.qam.nf.nf.qam nf;
    private com.bytedance.adsdk.qam.nf.nf.qam qam;

    public bb() {
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.nf
    public void lej(com.bytedance.adsdk.qam.nf.nf.qam r3) {
        this.lej = r3;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.nf
    public void nf(com.bytedance.adsdk.qam.nf.nf.qam r3) {
        this.nf = r3;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        if (qam(this.qam.qam(r3)) == true) goto L7;
        return this.lej.qam(r3);
    L7:
        return this.nf.qam(r3);
    }

    public String toString() {
        return nf();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        return this.qam.nf() + "?" + this.nf.nf() + ":" + this.lej.nf();
    }

    private boolean qam(Object r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if ((r8 instanceof String) == false) goto L12;
        if (((String) r8).isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    L12:
        if ((r8 instanceof Boolean) == false) goto L16;
        return ((Boolean) r8).booleanValue();
    L16:
        if ((r8 instanceof Number) == true) goto L18;
    L20:
        return false;
    L18:
        if (((Number) r8).doubleValue() == 0.0d) goto L20;
        return true;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return com.bytedance.adsdk.qam.nf.sh.wc.qam;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.nf
    public void qam(com.bytedance.adsdk.qam.nf.nf.qam r3) {
        this.qam = r3;
    }
}
