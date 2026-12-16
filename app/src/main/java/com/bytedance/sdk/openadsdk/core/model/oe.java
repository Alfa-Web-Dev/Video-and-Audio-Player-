package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oe {
    private final int cd;
    private final int dvi;
    private final float jdl;
    private final float lej;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> mug;
    private final int[] nf;
    private final int nih;
    private final long no;
    private final int oe;
    private final int[] qam;
    private final long qgq;
    private final JSONObject qi;
    private final String rmk;
    private final float sh;
    private final float wc;
    private final int xi;
    private final JSONObject xp;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.oe$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class qam {
        private JSONObject bb;
        private int cd;
        private int[] dvi;
        private long jdl;
        float lej;
        private int mug;
        int nf;
        private int[] nih;
        private float no;
        private int oe;
        float qam;
        private float qgq;
        private SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> qi;
        private int qz;
        private int rmk;
        private long sh;
        private JSONObject vpf;
        private float wc;
        private float xi;
        private String xp;

        public qam() {
        }

        static /* synthetic */ String cd(qam r3) {
            return r3.xp;
        }

        static /* synthetic */ int dvi(qam r3) {
            return r3.cd;
        }

        static /* synthetic */ float jdl(qam r3) {
            return r3.no;
        }

        static /* synthetic */ float lej(qam r3) {
            return r3.xi;
        }

        static /* synthetic */ SparseArray mug(qam r3) {
            return r3.qi;
        }

        static /* synthetic */ int[] nf(qam r3) {
            return r3.dvi;
        }

        static /* synthetic */ int nih(qam r3) {
            return r3.mug;
        }

        static /* synthetic */ long no(qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ int oe(qam r3) {
            return r3.rmk;
        }

        static /* synthetic */ int[] qam(qam r3) {
            return r3.nih;
        }

        static /* synthetic */ long qgq(qam r3) {
            return r3.sh;
        }

        static /* synthetic */ int qi(qam r3) {
            return r3.qz;
        }

        static /* synthetic */ JSONObject rmk(qam r3) {
            return r3.bb;
        }

        static /* synthetic */ float sh(qam r3) {
            return r3.qgq;
        }

        static /* synthetic */ float wc(qam r3) {
            return r3.wc;
        }

        static /* synthetic */ int xi(qam r3) {
            return r3.oe;
        }

        static /* synthetic */ JSONObject xp(qam r3) {
            return r3.vpf;
        }

        public qam jdl(float r3) {
            this.qgq = r3;
            return this;
        }

        public qam lej(int r3) {
            this.nf = r3;
            return this;
        }

        public qam nf(JSONObject r3) {
            this.vpf = r3;
            return this;
        }

        public qam qam(int r3) {
            this.qz = r3;
            return this;
        }

        public qam sh(float r3) {
            this.no = r3;
            return this;
        }

        public qam wc(float r3) {
            this.xi = r3;
            return this;
        }

        public qam jdl(int r3) {
            this.mug = r3;
            return this;
        }

        public qam lej(float r3) {
            this.wc = r3;
            return this;
        }

        public qam nf(int r3) {
            this.rmk = r3;
            return this;
        }

        public qam qam(JSONObject r3) {
            this.bb = r3;
            return this;
        }

        public qam sh(int r3) {
            this.oe = r3;
            return this;
        }

        public qam wc(int r3) {
            this.cd = r3;
            return this;
        }

        public qam nf(float r3) {
            this.lej = r3;
            return this;
        }

        public qam qam(SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> r3) {
            this.qi = r3;
            return this;
        }

        public qam nf(long r3) {
            this.jdl = r3;
            return this;
        }

        public qam qam(float r3) {
            this.qam = r3;
            return this;
        }

        public qam nf(int[] r3) {
            this.dvi = r3;
            return this;
        }

        public qam qam(long r3) {
            this.sh = r3;
            return this;
        }

        public qam qam(int[] r3) {
            this.nih = r3;
            return this;
        }

        public qam qam(String r3) {
            this.xp = r3;
            return this;
        }

        public oe qam() {
            return new oe(this, null);
        }
    }

    /* synthetic */ oe(qam r3, AnonymousClass1 r4) {
        this(r3);
    }

    public JSONObject qam() {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = this.xp;     // Catch: Exception -> L13
        if (r4 != null) goto L36;
    L15:
        int[] r5 = this.qam;     // Catch: Exception -> L13
        if (r5 != null) goto L18;
    L20:
        int[] r6 = this.nf;     // Catch: Exception -> L13
        if (r6 != null) goto L23;
    L25:
        r3.putOpt("down_x", Float.toString(this.lej)).putOpt("down_y", Float.toString(this.sh)).putOpt("up_x", Float.toString(this.jdl)).putOpt("up_y", Float.toString(this.wc)).putOpt("down_time", Long.valueOf(this.no)).putOpt("up_time", Long.valueOf(this.qgq)).putOpt("toolType", Integer.valueOf(this.xi)).putOpt("deviceId", Integer.valueOf(this.nih)).putOpt("source", Integer.valueOf(this.dvi)).putOpt("ft", qam(this.mug, this.oe)).putOpt("click_area_type", this.rmk);     // Catch: Exception -> L13
        int r7 = this.cd;     // Catch: Exception -> L13
        if (r7 <= 0) goto L28;
        r3.putOpt("areaType", Integer.valueOf(r7));     // Catch: Exception -> L13
    L28:
        JSONObject r8 = this.qi;     // Catch: Exception -> L13
        if (r8 == null) goto L33;
        r3.putOpt("rectInfo", r8);     // Catch: Exception -> L13
    L33:
        return r3;
    L23:
        if (r6.length != 2) goto L25;
        r3.putOpt("width", Integer.valueOf(r6[0])).putOpt("height", Integer.valueOf(this.nf[1]));     // Catch: Exception -> L13
        goto L25
    L18:
        if (r5.length != 2) goto L20;
        r3.putOpt("ad_x", Integer.valueOf(r5[0])).putOpt("ad_y", Integer.valueOf(this.qam[1]));     // Catch: Exception -> L13
        goto L20
    L36:
        Iterator<String> r9 = r4.keys();     // Catch: Exception -> L10
    L7:
        if (r9.hasNext() == false) goto L15;
        String r10 = r9.next();     // Catch: Exception -> L10
        r3.putOpt(r10, this.xp.opt(r10));     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "eOIklgiZf8KOXvpSiBSs", "XvY5hwK/feqPTtJRuB6KO1Tg", 76);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "eOIklgiZf8KOXvpSiBSs", "XvY5hwK/feqPTtJRuB6KO1Tg", 104);
        goto L33
    }

    private oe(@NonNull qam r3) {
        this.qam = qam.qam(r3);
        this.nf = qam.nf(r3);
        this.lej = qam.lej(r3);
        this.sh = qam.sh(r3);
        this.jdl = qam.jdl(r3);
        this.wc = qam.wc(r3);
        this.no = qam.no(r3);
        this.qgq = qam.qgq(r3);
        this.xi = qam.xi(r3);
        this.nih = qam.nih(r3);
        this.dvi = qam.dvi(r3);
        this.oe = qam.oe(r3);
        this.mug = qam.mug(r3);
        this.rmk = qam.cd(r3);
        this.cd = qam.qi(r3);
        this.qi = qam.rmk(r3);
        this.xp = qam.xp(r3);
    }

    public static JSONObject qam(SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> r9, int r10) {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L12
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L12
        if (r9 == null) goto L11;
        int r5 = 0;
    L6:
        if (r5 >= r9.size()) goto L11;
        com.bytedance.sdk.openadsdk.core.nf.lej.qam r6 = r9.valueAt(r5);     // Catch: JSONException -> L12
        if (r6 == null) goto L10;
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L12
        r7.putOpt("force", Double.valueOf(r6.lej)).putOpt("mr", Double.valueOf(r6.nf)).putOpt(TypedValues.CycleType.S_WAVE_PHASE, Integer.valueOf(r6.qam)).putOpt("ts", Long.valueOf(r6.sh));     // Catch: JSONException -> L12
        r4.put(r7);     // Catch: JSONException -> L12
        r3.putOpt("ftc", Integer.valueOf(r10)).putOpt("info", r4);     // Catch: JSONException -> L12
    L10:
        r5 = r5 + 1;
    L11:
        return r3;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "eOIklgiZf8KOXvpSiBSs", "XOs5oQypas+wS8VcgQ==", 131);
        return null;
    }
}
