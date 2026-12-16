package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class mug {
    private int lej;
    private String nf;
    private String qam;

    public mug() {
    }

    public int lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    @Nullable
    public JSONObject sh() {
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L4
        r3.put("u", this.qam);     // Catch: Exception -> L4
        r3.put("ft", this.lej);     // Catch: Exception -> L4
        r3.put("fu", this.nf);     // Catch: Exception -> L4
        return r3;
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "f+sohS+1Z8w=", "T+EHpiyS", 47);
        return null;
    }

    public void nf(String r3) {
        this.nf = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void qam(int r3) {
        this.lej = r3;
    }
}
