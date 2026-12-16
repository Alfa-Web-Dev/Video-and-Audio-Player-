package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.openadsdk.core.xp;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends nih {
    public qam() {
        super(new AnonymousClass1());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.nih
    protected String qam() {
        String r3 = "tt_set_apm.prop";     // Catch: Throwable -> L9
        if (xp.qam() != null) goto L6;
    L11:
        return r3;
    L6:
        if (jgs.qam(xp.qam()) == true) goto L11;
        return "tt_set_apm_" + jgs.lej(xp.qam()) + ".prop";
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "et4Apgaofc6OTcQ=", "XOs5uQy/aMumQ9tYohCtLQ==", 38);
        return "tt_set_apm";
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.jdl
    public void qam(JSONObject r6) {
        jdl.qam r3 = nf();
        if (r6.has("apm_url") == false) goto L6;
        r3.qam("apm_url", r6.optString("apm_url"));
    L6:
        if (r6.has("perf_con") == true) goto L17;
    L15:
        r3.qam();
        jdl();
        return;
    L17:
        JSONObject r7 = r6.optJSONObject("perf_con");     // Catch: Exception -> L13
        if (r7 == null) goto L15;
        if (r7.has("perf_con_apm") == false) goto L15;
        r3.qam("perf_con_apm", r7.optInt("perf_con_apm"));     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "et4Apgaofc6OTcQ=", "SO87kDC5e9GFWPNcmBA=", 63);
        goto L15
    }
}
