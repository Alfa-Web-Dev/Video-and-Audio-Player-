package com.bytedance.sdk.openadsdk.sh.qam;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.GraphResponse;
import com.facebook.internal.NativeProtocol;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class dvi implements com.bytedance.sdk.openadsdk.rmk.nf {
    private final boolean nf;
    private final com.bytedance.sdk.component.no.qam.wc.sh qam;

    public dvi(boolean r3, com.bytedance.sdk.component.no.qam.wc.sh r4) {
        this.qam = r4;
        this.nf = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.rmk.nf
    @Nullable
    public com.bytedance.sdk.openadsdk.rmk.qam.lej qam() throws Exception {
        if (this.qam != null) goto L6;
        return null;
    L6:
        JSONObject r3 = new JSONObject();
        r3.put(GraphResponse.SUCCESS_KEY, this.nf);
        r3.put("url", this.qam.nf());
        int r4 = this.qam.sh();
        int r5 = 0;
        if (r4 > 0) goto L9;
        r4 = 0;
    L9:
        r3.put("retry_times", r4);
        r3.put("ad_id", this.qam.wc());
        r3.put("track_type", this.qam.jdl());
        if (this.nf == true) goto L12;
        int r6 = 4;
    L19:
        r3.put("upload_scene", r6);
        String r7 = this.qam.no();
        if (TextUtils.isEmpty(r7) == true) goto L25;
        JSONArray r8 = new JSONArray();
        String[] r9 = r7.split(",");
        int r10 = r9.length;
        int r11 = 0;
    L22:
        if (r11 >= r10) goto L24;
        r8.put(r9[r11]);
        r11 = r11 + 1;
        goto L22
    L24:
        r3.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, r8);
    L25:
        String r12 = this.qam.xi();
        if (TextUtils.isEmpty(r12) == true) goto L31;
        JSONArray r13 = new JSONArray();
        String[] r14 = r12.split(",");
        int r15 = r14.length;
    L28:
        if (r5 >= r15) goto L30;
        r13.put(r14[r5]);
        r5 = r5 + 1;
        goto L28
    L30:
        r3.put("error_msg", r13);
    L31:
        r3.put("use_new_upload", this.qam.oe());
        return com.bytedance.sdk.openadsdk.rmk.qam.sh.nf().qam("track_link_result").nf(r3.toString());
    L12:
        if (this.qam.nih() == false) goto L15;
        r6 = 3;
        goto L19
    L15:
        if (this.qam.sh() > 0) goto L17;
        r6 = 1;
        goto L19
    L17:
        r6 = 2;
        goto L19
    }
}
