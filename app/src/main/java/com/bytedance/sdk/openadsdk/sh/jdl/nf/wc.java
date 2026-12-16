package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.vpf;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wc extends lej {
    private long lej;
    private long nf;
    private final com.bykv.vk.openvk.qam.qam.qam.lej.lej qam;
    private int sh;

    public wc(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        this.sh = 0;
        this.qam = r3;
    }

    public void nf(long r3) {
        this.lej = r3;
    }

    public void qam(long r3) {
        this.nf = r3;
    }

    public void qam(int r3) {
        this.sh = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("total_duration", this.nf);     // Catch: Throwable -> L6
        r5.put("buffers_time", this.lej);     // Catch: Throwable -> L6
        r5.put("video_backup", this.sh);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokSyqbNWtRdNYgA==", "WuopoQyWesiOZdVXiRK0", 56);
        vpf.lej("FeedOverModel", th.getMessage());
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(qam r6) {
        super.qam(r6);
        JSONObject r7 = r6.sh();
        File r3 = new File(this.qam.jdl(), this.qam.xp());
        if (r3.exists() == false) goto L12;
        long r4 = SystemClock.elapsedRealtime();
        r7.put("level", com.bykv.vk.openvk.qam.qam.qam.no.sh.b(r3.getAbsolutePath()));     // Catch: JSONException -> L7
        r7.put("level_cost_time", SystemClock.elapsedRealtime() - r4);     // Catch: JSONException -> L7
        return;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokSyqbNWtRdNYgA==", "WesrmhG5W8KQRcVJqQelJk8=", 74);
        return;
    }
}
