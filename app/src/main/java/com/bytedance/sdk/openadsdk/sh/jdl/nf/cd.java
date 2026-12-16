package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.component.utils.vpf;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cd extends lej {
    private final String jdl;
    private final int lej;
    private long nf;
    private long qam;
    private final int sh;

    public cd(com.bykv.vk.openvk.qam.qam.qam.lej.qam r3) {
        this.lej = r3.c();
        this.sh = r3.b();
        this.jdl = r3.a();
    }

    public void nf(long r3) {
        this.nf = r3;
    }

    public void qam(long r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.sh.jdl.nf.lej
    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("buffers_time", this.qam);     // Catch: Throwable -> L6
        r5.put("total_duration", this.nf);     // Catch: Throwable -> L6
        r5.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, this.lej);     // Catch: Throwable -> L6
        r5.put("extra_error_code", this.sh);     // Catch: Throwable -> L6
        r5.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, this.jdl);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "a+IsjCaue8iSZ9hZiR0=", "WuopoQyWesiOZdVXiRK0", 49);
        vpf.lej("PlayErrorModel", th.getMessage());
    }
}
