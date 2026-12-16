package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class wc extends jgs {
    private bb qam;

    public wc(Context r3, int r4, int r5, int r6, JSONObject r7) {
        super(r3);
        qam(r3, r4, r5, r6, r7);
    }

    private void qam(Context r8, int r9, int r10, int r11, JSONObject r12) {
        bb r3 = new bb(r8, com.bytedance.sdk.component.adexpress.lej.qam.lej(r8), r9, r10, r11, r12);
        this.qam = r3;
        addView(r3);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-2, -2);
        r13.addRule(14);
        r13.addRule(12);
        this.qam.setLayoutParams(r13);
    }

    public bb getShakeView() {
        return this.qam;
    }

    public void setShakeText(String r3) {
        if (this.qam != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        this.qam.setShakeText("");
        return;
    L9:
        this.qam.setShakeText(r3);
    }
}
