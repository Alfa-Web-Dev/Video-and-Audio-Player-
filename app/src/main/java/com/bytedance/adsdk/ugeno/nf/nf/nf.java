package com.bytedance.adsdk.ugeno.nf.nf;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bytedance.adsdk.ugeno.qgq.qgq;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class nf {
    private final List<sh> nf;
    private final lej qam;

    public static final class lej {
        public final int jdl;
        public final String lej;
        public final String nf;
        public final C0040nf nih;
        public final C0040nf no;
        public final String qam;
        public final C0040nf qgq;
        public final int sh;
        public final int wc;
        public final C0040nf xi;

        private lej(String r3, String r4, String r5, C0040nf r6, C0040nf r7, C0040nf r8, C0040nf r9) {
            this.qam = r3;
            this.nf = r4;
            this.lej = r5;
            this.sh = nf.qam(r3);
            this.jdl = nf.nf(r4);
            this.wc = nf.sh(r5);
            this.no = r6;
            this.qgq = r7;
            this.xi = r8;
            this.nih = r9;
        }

        static lej qam(JSONObject r10) {
            if (r10 == null) goto L4;
            String r3 = r10.optString("emitterShape", "point");
            String r4 = r10.optString("emitterMode", "points");
            String r5 = r10.optString("renderMode", "unordered");
            JSONObject r6 = r10.optJSONObject("emitterPosition");
            Object r7 = null;
            if (r6 == null) goto L8;
            Object r8 = r6.opt("x");
        L9:
            C0040nf r9 = C0040nf.qam(r8, new C0040nf(0.5f, true));
            if (r6 == null) goto L12;
            Object r11 = r6.opt("y");
        L13:
            C0040nf r12 = C0040nf.qam(r11, new C0040nf(0.0f, true));
            JSONObject r13 = r10.optJSONObject("emitterSize");
            if (r13 == null) goto L16;
            Object r14 = r13.opt("w");
        L17:
            C0040nf r15 = C0040nf.qam(r14, new C0040nf(1.0f, true));
            if (r13 == null) goto L21;
            r7 = r13.opt(CmcdData.STREAMING_FORMAT_HLS);
        L21:
            return new lej(r3, r4, r5, r9, r12, r15, C0040nf.qam(r7, new C0040nf(1.0f, true)));
        L16:
            r14 = null;
            goto L17
        L12:
            r11 = null;
            goto L13
        L8:
            r8 = null;
            goto L9
        L4:
            return qam();
        }

        private static lej qam() {
            return new lej("point", "points", "unordered", new C0040nf(0.5f, true), new C0040nf(0.0f, true), new C0040nf(1.0f, true), new C0040nf(1.0f, true));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.nf.nf.nf$nf, reason: collision with other inner class name */
    public static final class C0040nf {
        public final boolean nf;
        public final float qam;

        public C0040nf(float r3, boolean r4) {
            this.qam = r3;
            this.nf = r4;
        }

        static C0040nf qam(Object r3, C0040nf r4) {
            if (r3 != null) goto L5;
        L17:
            return r4;
        L5:
            if ((r3 instanceof Number) == true) goto L7;
            String r5 = r3.toString().trim();
            if (TextUtils.isEmpty(r5) == true) goto L17;
            if (r5.endsWith("%") == false) goto L16;
            return new C0040nf(Float.parseFloat(r5.substring(0, r5.length() - 1)) / 100.0f, true);
        L16:
            return new C0040nf(Float.parseFloat(r5), false);
        L7:
            return new C0040nf(((Number) r3).floatValue(), false);
        }

        public float qam(float r3) {
            if (this.nf == false) goto L7;
            return r3 * this.qam;
        L7:
            return this.qam;
        }
    }

    public static final class qam {
        public final int jdl;
        public final float lej;
        public final int nf;
        public final String qam;
        public final float sh;

        private qam(String r3, float r4, float r5, int r6) {
            this.qam = r3;
            this.nf = nf.lej(r3);
            this.lej = r4;
            this.sh = r5;
            this.jdl = r6;
        }

        static qam qam(Context r7, JSONObject r8) {
            if (r8 != null) goto L7;
            return new qam(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE, qgq.qam(r7, 6.0f), qgq.qam(r7, 6.0f), -1);
        L7:
            return new qam(r8.optString("shape", TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE), qgq.qam(r7, (float) r8.optDouble("width", 6.0d)), qgq.qam(r7, (float) r8.optDouble("height", 6.0d)), com.bytedance.adsdk.ugeno.qgq.qam.qam(r8.optString("color", "#FFFFFF"), -1));
        }
    }

    public static final class sh {
        public final float dvi;
        public final float jdl;
        public final float lej;
        public final float nf;
        public final float nih;
        public final float no;
        public final qam oe;
        public final String qam;
        public final float qgq;
        public final float sh;
        public final float wc;
        public final float xi;

        private sh(String r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10, float r11, float r12, float r13, qam r14) {
            this.qam = r3;
            this.nf = r4;
            this.lej = r5;
            this.sh = r6;
            this.jdl = r7;
            this.wc = r8;
            this.no = r9;
            this.qgq = r10;
            this.xi = r11;
            this.nih = r12;
            this.dvi = r13;
            this.oe = r14;
        }

        static sh qam(Context r16, JSONObject r17) {
            return new sh(r17.optString("name", ""), (float) r17.optDouble("birthRate", 1.0d), (float) r17.optDouble("lifetime", 1.0d), (float) r17.optDouble("lifetimeRange", 0.0d), (float) r17.optDouble("scale", 1.0d), (float) r17.optDouble("scaleRange", 0.0d), (float) r17.optDouble("velocity", 0.0d), (float) r17.optDouble("velocityRange", 0.0d), (float) r17.optDouble("emissionRange", 0.0d), (float) r17.optDouble("alphaRange", 0.0d), (float) r17.optDouble("alphaSpeed", 0.0d), qam.qam(r16, r17.optJSONObject(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT)));
        }
    }

    private nf(lej r3, List<sh> r4) {
        this.qam = r3;
        this.nf = r4;
    }

    static int lej(String r3) {
        if ("rect".equals(r3) == false) goto L7;
        return 1;
    L7:
        if ("star".equals(r3) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    static int nf(String r3) {
        if ("outline".equals(r3) == false) goto L7;
        return 1;
    L7:
        if ("surface".equals(r3) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    static int qam(String r3) {
        if ("line".equals(r3) == false) goto L7;
        return 1;
    L7:
        if ("rectangle".equals(r3) == false) goto L11;
        return 2;
    L11:
        if (TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE.equals(r3) == false) goto L15;
        return 3;
    L15:
        if ("sphere".equals(r3) == false) goto L18;
        return 4;
    L18:
        return 0;
    }

    static int sh(String r3) {
        if ("additive".equals(r3) == false) goto L7;
        return 1;
    L7:
        if ("backToFront".equals(r3) == false) goto L9;
        return 3;
    L9:
        if ("oldestFirst".equals(r3) == false) goto L12;
        return 3;
    L12:
        if ("oldestLast".equals(r3) == false) goto L15;
        return 4;
    L15:
        return 0;
    }

    public boolean lej() {
        List<sh> r3 = this.nf;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public List<sh> nf() {
        return this.nf;
    }

    public lej qam() {
        return this.qam;
    }

    public static nf qam(Context r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return null;
    L8:
        return qam(r3, new JSONObject(r4));
    L7:
        return null;
    }

    public static nf qam(Context r3, JSONObject r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        lej r5 = lej.qam(r4.optJSONObject("layer"));
        List<sh> r6 = qam(r3, r4.optJSONArray("particles"));
        if (r6.isEmpty() == false) goto L9;
        return null;
    L9:
        return new nf(r5, r6);
    }

    private static List<sh> qam(Context r3, JSONArray r4) {
        if (r4 == null) goto L15;
        if (r4.length() == 0) goto L15;
        ArrayList r5 = new ArrayList(r4.length());
        int r6 = 0;
    L8:
        if (r6 >= r4.length()) goto L13;
        JSONObject r7 = r4.optJSONObject(r6);
        if (r7 == null) goto L12;
        r5.add(sh.qam(r3, r7));
    L12:
        r6 = r6 + 1;
        goto L8
    L13:
        return r5;
    L15:
        return Collections.EMPTY_LIST;
    }
}
