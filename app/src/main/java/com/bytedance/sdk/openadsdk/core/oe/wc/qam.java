package com.bytedance.sdk.openadsdk.core.oe.wc;

import com.bytedance.adsdk.ugeno.core.qz;
import com.bytedance.sdk.component.adexpress.nf.mug;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends mug {
    private boolean jdl;
    private float lej;
    private qz nf;
    private JSONObject qam;
    private float sh;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.oe.wc.qam$qam, reason: collision with other inner class name */
    public static class C0116qam extends mug.qam {
        private boolean jdl;
        private float lej;
        private qz nf;
        private JSONObject qam;
        private float sh;

        public C0116qam() {
        }

        static /* synthetic */ boolean jdl(C0116qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ float lej(C0116qam r3) {
            return r3.lej;
        }

        static /* synthetic */ qz nf(C0116qam r3) {
            return r3.nf;
        }

        static /* synthetic */ float sh(C0116qam r3) {
            return r3.sh;
        }

        public C0116qam no(boolean r3) {
            this.jdl = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.nf.mug.qam
        public /* synthetic */ mug qam() {
            return nf();
        }

        static /* synthetic */ JSONObject qam(C0116qam r3) {
            return r3.qam;
        }

        public C0116qam nf(float r3) {
            this.sh = r3;
            return this;
        }

        public qam nf() {
            return new qam(this);
        }

        public C0116qam qam(JSONObject r3) {
            this.qam = r3;
            return this;
        }

        public C0116qam qam(qz r3) {
            this.nf = r3;
            return this;
        }

        public C0116qam qam(float r3) {
            this.lej = r3;
            return this;
        }
    }

    public qam(C0116qam r3) {
        super(r3);
        this.qam = C0116qam.qam(r3);
        this.nf = C0116qam.nf(r3);
        this.lej = C0116qam.lej(r3);
        this.sh = C0116qam.sh(r3);
        this.jdl = C0116qam.jdl(r3);
    }

    public qz fj() {
        return this.nf;
    }

    public float fko() {
        return this.sh;
    }

    public JSONObject kk() {
        return this.qam;
    }

    public boolean ouv() {
        return this.jdl;
    }

    public float ssv() {
        return this.lej;
    }
}
