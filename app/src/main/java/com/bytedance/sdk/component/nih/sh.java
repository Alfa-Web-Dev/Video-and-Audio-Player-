package com.bytedance.sdk.component.nih;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.vpf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends lej {
    private final qgq jdl;
    private final long lej;
    private final int nf;
    private String nih;
    private long no;
    private final View.OnTouchListener qam;
    private float qgq;
    private final Context sh;
    private View.OnTouchListener wc;
    private float xi;

    public sh(Context r3, View.OnTouchListener r4, int r5, long r6, qgq r8) {
        this.no = -1;
        this.sh = r3;
        this.qam = r4;
        this.nf = r5;
        this.lej = r6;
        this.jdl = r8;
    }

    private boolean qam(long r8) {
        long r3 = this.no;
        if (r3 != (-1)) goto L6;
        this.no = r8;
        return false;
    L6:
        int r4 = this.nf;
        if (r4 != 1) goto L14;
        if ((r8 - r3) > this.lej) goto L11;
        return true;
    L11:
        this.no = r8;
        return false;
    L14:
        if (r4 == 2) goto L16;
    L20:
        return false;
    L16:
        if ((r8 - r3) > this.lej) goto L19;
        this.no = r8;
        return true;
    L19:
        this.no = r8;
        goto L20
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r10, MotionEvent r11) {
        int r3 = r11.getAction();
        r11.getX();
        r11.getY();
        float r4 = r11.getX();
        float r5 = r11.getY();
        if (r3 != 0) goto L5;
        sh r6 = this;
        r6.qgq = r4;
        r6.xi = r5;
    L14:
        View.OnTouchListener r7 = r6.qam;
        if (r7 == null) goto L17;
        r7.onTouch(r10, r11);
    L17:
        View.OnTouchListener r8 = r6.wc;
        if (r8 == null) goto L20;
        r8.onTouch(r10, r11);
    L20:
        return false;
    L5:
        if (r3 == 1) goto L7;
        r6 = this;
        goto L14
    L7:
        r6 = this;
        if (r6.qam(r4, r5, this.qgq, this.xi, this.sh) == false) goto L14;
        if (qam(SystemClock.elapsedRealtime()) == false) goto L12;
        r11.setAction(3);
        qam(1, r4, r5);
        goto L14
    L12:
        qam(0, r4, r5);
        goto L14
    }

    private void qam(int r7, float r8, float r9) {
        JSONObject r4 = new JSONObject();
        JSONObject r5 = new JSONObject();
        r5.put("is_interceptor", r7);     // Catch: Throwable -> L5
        r5.put("click_x", r8);     // Catch: Throwable -> L5
        r5.put("click_y", r9);     // Catch: Throwable -> L5
        r4.put("lp_click_type", this.nf);     // Catch: Throwable -> L5
        r4.put("lp_click_interval", this.lej);     // Catch: Throwable -> L5
    L8:
        if (com.bytedance.sdk.component.nih.qam.qam.qam().nf() == null) goto L18;
        com.bytedance.sdk.component.nih.qam.nf r3 = com.bytedance.sdk.component.nih.qam.qam.qam().nf();
        qgq r10 = this.jdl;
        if (r10 == null) goto L13;
        com.bytedance.sdk.component.nih.nf.qam r11 = r10.getMaterialMeta();
    L14:
        r3.qam(r11, this.nih, "click_interval_intercept", r4, r5);
        return;
    L13:
        r11 = null;
        goto L14
    L18:
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "d/4OmQq/Yu6OXtJPmhCsHFT7Lp0vtXrThUTSTw==", "SOsjkS+sSsuJSdx0ggWlOljrPYEmqmzJlA==", 109);
        vpf.qam("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        goto L8
    }

    public void qam(String r3) {
        this.nih = r3;
    }

    @Override // com.bytedance.sdk.component.nih.lej
    public void qam(View.OnTouchListener r3) {
        this.wc = r3;
    }
}
