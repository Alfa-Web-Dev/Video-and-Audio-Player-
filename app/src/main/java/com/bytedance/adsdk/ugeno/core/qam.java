package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private long jdl;
    private List<C0038qam> lej;
    private float nf;
    private String qam;
    private long sh;
    private String wc;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.qam$qam, reason: collision with other inner class name */
    public static class C0038qam {
        private String jdl;
        private String lej;
        private float nf;
        private String nih;
        private float no;
        private long qam;
        private float[] qgq;
        private long sh;
        private float wc;
        private String xi;

        public C0038qam() {
        }

        public String jdl() {
            return this.jdl;
        }

        public String lej() {
            return this.lej;
        }

        public float nf() {
            return this.nf;
        }

        public String nih() {
            return this.nih;
        }

        public float no() {
            return this.no;
        }

        public long qam() {
            return this.qam;
        }

        public float[] qgq() {
            return this.qgq;
        }

        public long sh() {
            return this.sh;
        }

        public float wc() {
            return this.wc;
        }

        public String xi() {
            return this.xi;
        }

        public void lej(float r3) {
            this.no = r3;
        }

        public void nf(long r3) {
            this.sh = r3;
        }

        public void qam(long r3) {
            this.qam = r3;
        }

        public void sh(String r3) {
            this.xi = r3;
        }

        public void lej(String r3) {
            this.nih = r3;
        }

        public void nf(String r3) {
            this.jdl = r3;
        }

        public void qam(float r3) {
            this.nf = r3;
        }

        public void nf(float r3) {
            this.wc = r3;
        }

        public void qam(String r3) {
            this.lej = r3;
        }

        public void qam(float[] r3) {
            this.qgq = r3;
        }

        public static C0038qam qam(JSONObject r9, com.bytedance.adsdk.ugeno.nf.lej r10) {
            Context r3 = null;
            if (r9 != null) goto L5;
            return null;
        L5:
            C0038qam r4 = new C0038qam();
            r4.qam(r9.optLong(TypedValues.TransitionType.S_DURATION));
            String r5 = r9.optString("loop");
            if (TextUtils.equals("infinite", r5) == false) goto L46;
            r4.qam(-1.0f);
        L11:
            r4.qam(r9.optString("loopMode"));
            r4.nf(r9.optString("type"));
            if (TextUtils.equals(r4.jdl(), "ripple") == false) goto L14;
            r4.lej(r9.optString("rippleColor"));
        L14:
            View r6 = r10.dvi();
            if (r6 == null) goto L18;
            r3 = r6.getContext();
        L18:
            if (TextUtils.equals(r4.jdl(), "backgroundColor") == false) goto L21;
            String r7 = com.bytedance.adsdk.ugeno.sh.nf.qam(r9.optString("valueTo"), r10.oe());
            int r8 = com.bytedance.adsdk.ugeno.qgq.qam.qam(r9.optString("valueFrom"));
            int r11 = com.bytedance.adsdk.ugeno.qgq.qam.qam(r7);
            r4.nf(r8);
            r4.lej(r11);
        L29:
            r4.sh(r9.optString("interpolator"));
            String r12 = com.bytedance.adsdk.ugeno.sh.nf.qam(r9.optString("startDelay"), r10.oe());
            Log.d(AbstractID3v1Tag.TAG, "createAnimationModel: ");
            r4.nf(com.bytedance.adsdk.ugeno.qgq.lej.qam(r12, 0));
            JSONArray r13 = r9.optJSONArray("values");
            if (r13 != null) goto L32;
        L45:
            return r4;
        L32:
            if (r13.length() <= 0) goto L45;
            float[] r14 = new float[r13.length()];
            int r15 = 0;
            if (TextUtils.equals(r4.jdl(), "translateX") == false) goto L36;
        L37:
            if (r3 != null) goto L39;
        L42:
            if (r15 >= r13.length()) goto L44;
            r14[r15] = (float) qam.qam(r13.optString(r15), r10.oe());
            r15 = r15 + 1;
        L44:
            r4.qam(r14);
        L39:
            if (r15 >= r13.length()) goto L44;
            r14[r15] = com.bytedance.adsdk.ugeno.qgq.qgq.qam(r3, (float) qam.qam(r13.optString(r15), r10.oe()));
            r15 = r15 + 1;
            goto L39
        L36:
            if (TextUtils.equals(r4.jdl(), "translateY") == false) goto L42;
        L21:
            if (TextUtils.equals(r4.jdl(), "translateX") == false) goto L23;
        L24:
            if (r3 != null) goto L48;
        L28:
            r4.nf((float) r9.optDouble("valueFrom"));
            r4.lej((float) r9.optDouble("valueTo"));
            goto L29
        L48:
            float r16 = com.bytedance.adsdk.ugeno.qgq.qgq.qam(r3, (float) r9.optDouble("valueFrom"));     // Catch: Exception -> L27
            float r17 = com.bytedance.adsdk.ugeno.qgq.qgq.qam(r3, (float) r9.optDouble("valueTo"));     // Catch: Exception -> L27
            r4.nf(r16);     // Catch: Exception -> L27
            r4.lej(r17);     // Catch: Exception -> L27
        L27:
            Log.e("animation", "animation ");
            goto L29
        L23:
            if (TextUtils.equals(r4.jdl(), "translateY") == false) goto L28;
        L46:
            r4.qam(Float.parseFloat(r5));     // Catch: NumberFormatException -> L10
        L10:
            r4.qam(0.0f);
            goto L11
        }
    }

    public qam() {
    }

    public long jdl() {
        return this.jdl;
    }

    public List<C0038qam> lej() {
        return this.lej;
    }

    public float nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public long sh() {
        return this.sh;
    }

    public String wc() {
        return this.wc;
    }

    public void nf(long r3) {
        this.jdl = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void nf(String r3) {
        this.wc = r3;
    }

    public void qam(float r3) {
        this.nf = r3;
    }

    public void qam(List<C0038qam> r3) {
        this.lej = r3;
    }

    public void qam(long r3) {
        this.sh = r3;
    }

    public static qam qam(String r3, com.bytedance.adsdk.ugeno.nf.lej r4) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return null;
    L8:
        return qam(new JSONObject(r3), r4);
    L7:
        return null;
    }

    public static qam qam(JSONObject r3, com.bytedance.adsdk.ugeno.nf.lej r4) {
        return qam(r3, null, r4);
    }

    public static qam qam(JSONObject r6, JSONObject r7, com.bytedance.adsdk.ugeno.nf.lej r8) {
        if (r6 != null) goto L5;
        return null;
    L5:
        qam r3 = new qam();
        r3.qam(r6.optString("ordering"));
        String r4 = r6.optString("loop");
        if (TextUtils.equals("infinite", r4) == false) goto L22;
        r3.qam(-1.0f);
    L11:
        r3.qam(r6.optLong(TypedValues.TransitionType.S_DURATION, 0));
        r3.nf(com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r6.optString("startDelay"), r8.oe()), 0));
        r3.nf(r6.optString("loopMode"));
        JSONArray r9 = r6.optJSONArray("animators");
        if (r9 == null) goto L21;
        ArrayList r5 = new ArrayList();
        int r10 = 0;
    L15:
        if (r10 >= r9.length()) goto L20;
        JSONObject r11 = r9.optJSONObject(r10);
        if (r7 == null) goto L19;
        com.bytedance.adsdk.ugeno.qgq.nf.qam(r7, r11);
    L19:
        r5.add(C0038qam.qam(r11, r8));
        r10 = r10 + 1;
        goto L15
    L20:
        r3.qam(r5);
    L21:
        return r3;
    L22:
        r3.qam(Float.parseFloat(r4));     // Catch: NumberFormatException -> L10
    L10:
        r3.qam(0.0f);
        goto L11
    }

    public static double qam(Object r3, JSONObject r4) {
        if ((r3 instanceof String) == false) goto L7;
        return com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam((String) r3, r4), 0.0d);
    L7:
        if ((r3 instanceof Double) == false) goto L11;
        return ((Double) r3).doubleValue();
    L11:
        if ((r3 instanceof Long) == false) goto L15;
        return ((Double) r3).doubleValue();
    L15:
        if ((r3 instanceof Integer) == true) goto L17;
        return 0.0d;
    L17:
        return ((Double) r3).doubleValue();
    }
}
