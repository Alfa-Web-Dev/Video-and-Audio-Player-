package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class PAGRequest {
    private Bundle lej;
    private Map<String, Object> nf;
    private String qam;

    public PAGRequest() {
        this.lej = null;
    }

    public final void addNetworkExtrasBundle(Class<?> r3, Bundle r4) {
        if (this.lej != null) goto L5;
        this.lej = new Bundle();
    L5:
        this.lej.putBundle(r3.getName(), r4);
    }

    public String getAdString() {
        return this.qam;
    }

    public Map<String, Object> getExtraInfo() {
        return this.nf;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.lej;
    }

    public void setAdString(String r3) {
        this.qam = r3;
    }

    public void setExtraInfo(Map<String, Object> r3) {
        this.nf = r3;
    }
}
