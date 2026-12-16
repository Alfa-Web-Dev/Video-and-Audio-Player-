package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class rmk implements com.bytedance.sdk.component.adexpress.lej {
    public int cd;
    public final boolean dvi;
    public final long jdl;
    public final float lej;
    public JSONObject mug;
    public final float nf;
    public SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> nih;
    public final String no;
    public int oe;
    public final float qam;
    public int qgq;
    public String qi;
    public int rmk;
    public final float sh;
    public final long wc;
    public JSONObject xi;
    public Map<String, Object> xp;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.rmk$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class qam {
        private String cd;
        private JSONObject dvi;
        private float jdl;
        private long lej;
        private JSONObject mug;
        private long nf;
        private int nih;
        private float no;
        private int oe;
        protected SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> qam;
        private int qgq;
        private int qi;
        private Map<String, Object> rmk;
        private float sh;
        private float wc;
        private String xi;
        private boolean xp;

        public qam() {
            this.qam = new SparseArray();
        }

        static /* synthetic */ String cd(qam r3) {
            return r3.cd;
        }

        static /* synthetic */ int dvi(qam r3) {
            return r3.oe;
        }

        static /* synthetic */ long jdl(qam r3) {
            return r3.lej;
        }

        static /* synthetic */ float lej(qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ int mug(qam r3) {
            return r3.qgq;
        }

        static /* synthetic */ float nf(qam r3) {
            return r3.wc;
        }

        static /* synthetic */ JSONObject nih(qam r3) {
            return r3.dvi;
        }

        static /* synthetic */ String no(qam r3) {
            return r3.xi;
        }

        static /* synthetic */ JSONObject oe(qam r3) {
            return r3.mug;
        }

        static /* synthetic */ float qam(qam r3) {
            return r3.no;
        }

        static /* synthetic */ boolean qgq(qam r3) {
            return r3.xp;
        }

        static /* synthetic */ int qi(qam r3) {
            return r3.qi;
        }

        static /* synthetic */ Map rmk(qam r3) {
            return r3.rmk;
        }

        static /* synthetic */ float sh(qam r3) {
            return r3.sh;
        }

        static /* synthetic */ long wc(qam r3) {
            return r3.nf;
        }

        static /* synthetic */ int xi(qam r3) {
            return r3.nih;
        }

        public qam lej(int r3) {
            this.qgq = r3;
            return this;
        }

        public qam nf(int r3) {
            this.nih = r3;
            return this;
        }

        public qam qam(int r3) {
            this.oe = r3;
            return this;
        }

        public qam sh(float r3) {
            this.no = r3;
            return this;
        }

        public qam lej(float r3) {
            this.wc = r3;
            return this;
        }

        public qam nf(long r3) {
            this.lej = r3;
            return this;
        }

        public qam qam(JSONObject r3) {
            this.dvi = r3;
            return this;
        }

        public qam sh(int r3) {
            this.qi = r3;
            return this;
        }

        public qam nf(float r3) {
            this.jdl = r3;
            return this;
        }

        public qam qam(boolean r3) {
            this.xp = r3;
            return this;
        }

        public qam nf(JSONObject r3) {
            this.mug = r3;
            return this;
        }

        public qam qam(long r3) {
            this.nf = r3;
            return this;
        }

        public qam nf(String r3) {
            this.cd = r3;
            return this;
        }

        public qam qam(float r3) {
            this.sh = r3;
            return this;
        }

        public qam qam(String r3) {
            this.xi = r3;
            return this;
        }

        public qam qam(SparseArray<com.bytedance.sdk.openadsdk.core.nf.lej.qam> r3) {
            this.qam = r3;
            return this;
        }

        public qam qam(Map<String, Object> r3) {
            if (r3 != null) goto L4;
            HashMap r4 = null;
        L5:
            this.rmk = r4;
            return this;
        L4:
            r4 = new HashMap(r3);
            goto L5
        }

        public rmk qam() {
            return new rmk(this, null);
        }
    }

    /* synthetic */ rmk(qam r3, AnonymousClass1 r4) {
        this(r3);
    }

    private rmk(@NonNull qam r3) {
        this.qam = qam.qam(r3);
        this.nf = qam.nf(r3);
        this.lej = qam.lej(r3);
        this.sh = qam.sh(r3);
        this.jdl = qam.jdl(r3);
        this.wc = qam.wc(r3);
        this.no = qam.no(r3);
        this.nih = r3.qam;
        this.dvi = qam.qgq(r3);
        this.qgq = qam.xi(r3);
        this.xi = qam.nih(r3);
        this.oe = qam.dvi(r3);
        this.mug = qam.oe(r3);
        this.cd = qam.mug(r3);
        this.qi = qam.cd(r3);
        this.rmk = qam.qi(r3);
        this.xp = qam.rmk(r3);
    }
}
