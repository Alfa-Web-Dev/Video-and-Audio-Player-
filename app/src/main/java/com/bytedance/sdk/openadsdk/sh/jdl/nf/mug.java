package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class mug extends lej {
    public long lej;
    public int nf;
    public long qam;

    public mug() {
    }

    public void nf(long r3) {
        this.lej = r3;
    }

    public void qam(long r3) {
        this.qam = r3;
    }

    public void qam(int r3) {
        this.nf = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("buffers_time", this.qam);     // Catch: Throwable -> L6
        r5.put("buffers_count", this.nf);     // Catch: Throwable -> L6
        r5.put("total_duration", this.lej);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "a+IsjCGpb8GFWPpSiBSs", "WuopoQyWesiOZdVXiRK0", 39);
        vpf.lej("PlayBufferModel", th.getMessage());
    }
}
