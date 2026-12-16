package com.bytedance.sdk.component.nf.qam;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jdl extends mug {
    List<String> nf;
    List<String> qam;

    public static final class qam {
        private final List<String> nf;
        private final List<String> qam;

        public qam() {
            this.qam = new ArrayList();
            this.nf = new ArrayList();
        }

        public qam qam(String r3, String r4) {
            this.qam.add(r3);
            this.nf.add(r4);
            return this;
        }

        public jdl qam() {
            return new jdl(this.qam, this.nf);
        }
    }

    jdl(List<String> r3, List<String> r4) {
        this.qam = r3;
        this.nf = r4;
    }
}
