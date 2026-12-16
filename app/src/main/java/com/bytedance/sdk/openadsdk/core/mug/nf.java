package com.bytedance.sdk.openadsdk.core.mug;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf extends lej {
    private long dvi;
    private long nih;

    public nf(int r10, int r11, long r12, long r14, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r16, com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf r17, String r18, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r19, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r20, String r21) {
        super(r10, r11, r16, r17, r18, r19, r20, r21);
        this.nih = r12;
        this.dvi = r14;
        this.xi = "icon_click";
    }

    public static nf qam(JSONObject r18) {
        lej r3 = lej.nf(r18);
        if (r3 != null) goto L6;
        return null;
    L6:
        long r8 = r18.optLong("offset", -1);
        long r10 = r18.optLong(TypedValues.TransitionType.S_DURATION, -1);
        return new nf(r3.qam, r3.nf, r8, r10, r3.lej, r3.sh, r3.jdl, r3.wc, r3.no, r3.qgq);
    }
}
