package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nih extends lej {
    private String jdl;
    private long lej;
    private long nf;
    private String qam;
    private int sh;
    private String wc;

    public nih() {
    }

    public void lej(String r3) {
        this.wc = r3;
    }

    public void nf(long r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void nf(String r3) {
        this.jdl = r3;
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
        r5.put("preload_url", this.qam);     // Catch: Throwable -> L6
        r5.put("preload_size", this.nf);     // Catch: Throwable -> L6
        r5.put("load_time", this.lej);     // Catch: Throwable -> L6
        r5.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, this.sh);     // Catch: Throwable -> L6
        r5.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, this.jdl);     // Catch: Throwable -> L6
        r5.put("error_message_server", this.wc);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "d+EskTW1bcKPb8VPgwONJ1/rIQ==", "WuopoQyWesiOZdVXiRK0", 57);
        vpf.lej("LoadVideoErrorModel", th.getMessage());
    }
}
