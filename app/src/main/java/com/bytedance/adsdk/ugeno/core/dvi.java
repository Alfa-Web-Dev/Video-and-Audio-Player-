package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class dvi {
    private com.bytedance.adsdk.ugeno.jdl.rmk jdl;
    private JSONObject lej;
    private JSONObject nf;
    private Set<String> no;
    private Context qam;
    private Map<String, Object> sh;
    private String wc;

    public dvi() {
    }

    public Set<String> jdl() {
        return this.no;
    }

    public com.bytedance.adsdk.ugeno.jdl.rmk lej() {
        return this.jdl;
    }

    public void nf(JSONObject r3) {
        this.lej = r3;
    }

    public void qam(Context r3) {
        this.qam = r3;
    }

    public String sh() {
        return this.wc;
    }

    public Map<String, Object> nf() {
        return this.sh;
    }

    public void qam(JSONObject r3) {
        this.nf = r3;
    }

    public JSONObject qam() {
        return this.lej;
    }

    public void qam(Map<String, Object> r3) {
        this.sh = r3;
    }
}
