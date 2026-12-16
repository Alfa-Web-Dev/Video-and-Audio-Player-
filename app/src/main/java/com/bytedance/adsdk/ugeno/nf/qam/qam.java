package com.bytedance.adsdk.ugeno.nf.qam;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.adsdk.ugeno.qgq.qgq;
import com.google.android.gms.cast.CastStatusCodes;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private com.bytedance.adsdk.ugeno.qgq.qam.C0046qam jdl;
    private int lej;
    private com.bytedance.adsdk.ugeno.qgq.qam.C0046qam nf;
    private float no;
    private com.bytedance.adsdk.ugeno.qgq.qam.C0046qam qam;
    private int qgq;
    private int sh;
    private float wc;
    private nf xi;

    public qam() {
    }

    public void lej() {
        nf r3 = this.xi;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.lej() == false) goto L9;
        this.xi.qam();
        return;
    }

    public void nf(String r3) {
        JSONObject r4 = new JSONObject(r3);     // Catch: JSONException -> L8
        String r5 = r4.optString("gradient", null);     // Catch: JSONException -> L8
        if (r5 != null) goto L5;
        return;
    L5:
        if (com.bytedance.adsdk.ugeno.qgq.qam.lej(r5) == false) goto L12;
        this.nf = com.bytedance.adsdk.ugeno.qgq.qam.nf(r5);     // Catch: JSONException -> L8
        this.lej = r4.optInt(TypedValues.TransitionType.S_DURATION, CastStatusCodes.ERROR_SERVICE_CREATION_FAILED);     // Catch: JSONException -> L8
        this.sh = r4.optInt("playCount", -1);     // Catch: JSONException -> L8
        return;
    L12:
        return;
    }

    public void qam(String r3) {
        if (com.bytedance.adsdk.ugeno.qgq.qam.lej(r3) == false) goto L6;
        this.qam = com.bytedance.adsdk.ugeno.qgq.qam.nf(r3);
        return;
    }

    public void sh() {
        nf r3 = this.xi;
        if (r3 == null) goto L6;
        r3.nf();
        return;
    }

    public void qam(String r4, Context r5) {
        JSONObject r3 = new JSONObject(r4);     // Catch: JSONException -> L8
        String r6 = r3.optString("gradient", null);     // Catch: JSONException -> L8
        if (r6 != null) goto L5;
        return;
    L5:
        if (com.bytedance.adsdk.ugeno.qgq.qam.lej(r6) == false) goto L12;
        this.jdl = com.bytedance.adsdk.ugeno.qgq.qam.nf(r6);     // Catch: JSONException -> L8
        this.wc = qgq.qam(r5, (float) r3.optDouble("width", 76.0d));     // Catch: JSONException -> L8
        this.no = (float) r3.optDouble("opacity", 0.9d);     // Catch: JSONException -> L8
        this.qgq = r3.optInt("steps", 24);     // Catch: JSONException -> L8
        return;
    L12:
        return;
    }

    public boolean nf() {
        if (this.qam == null) goto L5;
        return true;
    L5:
        if (this.nf == null) goto L7;
        return true;
    L7:
        if (this.jdl != null) goto L14;
        return false;
    L14:
        return true;
    }

    public boolean qam() {
        if (this.qam == null) goto L5;
        return true;
    L5:
        if (this.nf != null) goto L11;
        return false;
    L11:
        return true;
    }

    public void qam(View r21, Drawable r22, float r23, float[] r24) {
        if (qam() == true) goto L5;
    L7:
        boolean r3 = false;
    L8:
        com.bytedance.adsdk.ugeno.qgq.qam.C0046qam r4 = this.jdl;
        if (r4 == null) goto L11;
        boolean r14 = true;
    L12:
        float[] r5 = null;
        if (r3 == true) goto L17;
        if (r14 == true) goto L17;
        this.xi = null;
        r21.setBackground(r22);
        return;
    L17:
        if (r3 == false) goto L23;
        com.bytedance.adsdk.ugeno.qgq.qam.C0046qam r6 = this.nf;
        if (r6 == null) goto L22;
        int[] r7 = r6.nf;
        float[] r8 = r6.lej;
    L21:
        float[] r9 = r8;
        int[] r10 = r7;
    L24:
        if (r14 == false) goto L26;
        int[] r18 = r4.nf;
    L27:
        if (r14 == false) goto L29;
        r5 = r4.lej;
    L29:
        float[] r19 = r5;
        if (this.nf == null) goto L32;
        boolean r11 = true;
    L33:
        nf r12 = new nf(r22, r10, r9, r23, r24, r11, this.lej, this.sh, r14, this.wc, this.no, this.qgq, r18, r19);
        this.xi = r12;
        r21.setBackground(r12);
        return;
    L32:
        r11 = false;
        goto L33
    L26:
        r18 = null;
        goto L27
    L22:
        com.bytedance.adsdk.ugeno.qgq.qam.C0046qam r13 = this.qam;
        r7 = r13.nf;
        r8 = r13.lej;
        goto L21
    L23:
        r10 = null;
        r9 = null;
        goto L24
    L11:
        r14 = false;
        goto L12
    L5:
        if (r23 <= 0.0f) goto L7;
        r3 = true;
        goto L8
    }
}
