package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class no implements com.bytedance.adsdk.qam.nf.nf.qam {
    private final Object qam;

    public no(String r3) {
        if (r3.equalsIgnoreCase("true") == false) goto L7;
        this.qam = Boolean.TRUE;
        return;
    L7:
        if (r3.equalsIgnoreCase("false") == false) goto L11;
        this.qam = Boolean.FALSE;
        return;
    L11:
        if (r3.equalsIgnoreCase("null") == false) goto L15;
        this.qam = null;
        return;
    L15:
        throw new IllegalArgumentException();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        Object r3 = this.qam;
        if (r3 != null) goto L5;
        return "NULL";
    L5:
        return r3.toString();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        return this.qam;
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.qam + "]";
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return com.bytedance.adsdk.qam.nf.sh.wc.dvi;
    }
}
