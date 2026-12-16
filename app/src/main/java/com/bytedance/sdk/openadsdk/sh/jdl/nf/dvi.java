package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class dvi extends lej {
    private final long nf;
    private final String qam;

    public dvi(String r3, long r4) {
        this.qam = r3;
        this.nf = r4;
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("preload_url", this.qam);     // Catch: Throwable -> L6
        r5.put("preload_size", this.nf);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "d+EskTW1bcKPecNcngWNJ1/rIQ==", "WuopoQyWesiOZdVXiRK0", 29);
        vpf.lej("LoadVideoStartModel", th.getMessage());
    }
}
