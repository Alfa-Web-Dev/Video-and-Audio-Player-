package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oe extends lej {
    private boolean jdl;
    private long lej;
    private long nf;
    private String qam;
    private long sh;

    public oe() {
    }

    public void lej(long r3) {
        this.sh = r3;
    }

    public void nf(long r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void qam(long r3) {
        this.nf = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("preload_url", this.qam);     // Catch: Throwable -> L6
        r5.put("preload_size", this.nf);     // Catch: Throwable -> L6
        r5.put("load_time", this.lej);     // Catch: Throwable -> L6
        r5.put("local_cache", this.sh);     // Catch: Throwable -> L6
        r5.put("use_global_cache", this.jdl);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "d+EskTW1bcKPecJejxSzO3bhKZAP", "WuopoQyWesiOZdVXiRK0", 65);
        vpf.lej("LoadVideoSuccessModel", th.getMessage());
    }

    public void qam(boolean r3) {
        this.jdl = r3;
    }
}
