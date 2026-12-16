package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class bb extends qz {
    private TextView qam;

    public bb(@NonNull Context r3, View r4, int r5, int r6, int r7, JSONObject r8) {
        super(r3, r4, r5, r6, r7, r8);
    }

    @Override // com.bytedance.sdk.component.adexpress.wc.qz
    protected void qam(Context r3, View r4) {
        addView(r4);
        this.qam = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.wc.qz
    public void setShakeText(String r5) {
        if (this.qam != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L14;
        this.qam.setText(r5);
        return;
    L14:
        int r6 = com.bytedance.sdk.component.utils.ev.nf(this.qam.getContext(), "tt_splash_default_click_shake");     // Catch: Exception -> L9
        this.qam.setText(r6);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "aOYsngafZc6DQeFUiQY=", "SOs5pgu9YsK0T89J", 42);
        e.getMessage();
    }
}
