package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sh extends lej {
    public int lej;
    public long nf;
    public long qam;
    public int sh;

    public sh() {
        this.sh = 0;
    }

    public void nf(long r3) {
        this.nf = r3;
    }

    public void qam(long r3) {
        this.qam = r3;
    }

    public void nf(int r3) {
        this.sh = r3;
    }

    public void qam(int r3) {
        this.lej = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("total_duration", this.qam);     // Catch: Throwable -> L6
        r5.put("buffers_time", this.nf);     // Catch: Throwable -> L6
        r5.put("break_reason", this.lej);     // Catch: Throwable -> L6
        r5.put("video_backup", this.sh);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokSGubMaLZ9hZiR0=", "WuopoQyWesiOZdVXiRK0", 45);
        vpf.lej("FeedBreakModel", th.getMessage());
    }
}
