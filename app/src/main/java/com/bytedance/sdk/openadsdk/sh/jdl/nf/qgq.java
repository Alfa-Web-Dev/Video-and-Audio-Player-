package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qgq extends lej {
    private long lej;
    private long nf;
    private final com.bykv.vk.openvk.qam.qam.qam.lej.lej qam;
    private int sh;

    public qgq(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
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
        r5.put("video_start_duration", this.nf);     // Catch: Throwable -> L6
        r5.put("video_cache_size", this.lej);     // Catch: Throwable -> L6
        r5.put("is_auto_play", this.sh);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokTOwaN6tRdNYgA==", "WuopoQyWesiOZdVXiRK0", 54);
        vpf.lej("FeedPlayModel", th.getMessage());
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(qam r5) {
        if (this.qam.szh() == false) goto L15;
        String r3 = this.qam.jdl();
        String r4 = this.qam.xp();
        File r6 = com.bykv.vk.openvk.qam.qam.nf.sh.nf.b(r3, r4);
        File r7 = com.bykv.vk.openvk.qam.qam.nf.sh.nf.a(r3, r4);
        if (r7.exists() == false) goto L7;
        r6 = r7;
    L7:
        int r8 = com.bykv.vk.openvk.qam.qam.qam.no.sh.a(r6);
        r5.sh().put("moov_box_pos", r8);     // Catch: JSONException -> L10
        return;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokTOwaN6tRdNYgA==", "WesrmhG5W8KQRcVJqQelJk8=", 74);
        return;
    }
}
