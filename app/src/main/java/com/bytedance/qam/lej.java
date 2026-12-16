package com.bytedance.qam;

import android.content.Context;
import androidx.media3.common.C;
import com.bytedance.qam.qam.no;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class lej {

    public static abstract class jdl {
        private int dvi;
        private qam jdl;
        private final String lej;
        private final HashSet<String> nf;
        private int nih;
        private sh no;
        private boolean oe;
        private final HashMap<Class<? extends com.bytedance.qam.qam>, com.bytedance.qam.nf<? extends com.bytedance.qam.qam>> qam;
        private boolean qgq;
        private boolean sh;
        private boolean wc;
        private long xi;

        public jdl(String r3) {
            this.qam = new HashMap();
            this.nf = new HashSet();
            this.xi = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.nih = 2;
            this.oe = false;
            this.lej = r3;
        }

        public final qam jdl() {
            return this.jdl;
        }

        public int lej() {
            return this.dvi;
        }

        public sh nf() {
            return this.no;
        }

        public boolean nih() {
            return this.oe;
        }

        public final boolean no() {
            return this.wc;
        }

        public final jdl qam(sh r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.no = r3;
            return this;
        }

        public abstract boolean qam();

        public long qgq() {
            return this.xi;
        }

        public final String sh() {
            return this.lej;
        }

        public final HashMap<Class<? extends com.bytedance.qam.qam>, com.bytedance.qam.nf<? extends com.bytedance.qam.qam>> wc() {
            return this.qam;
        }

        public int xi() {
            return this.nih;
        }

        public final jdl lej(boolean r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.qgq = r3;
            return this;
        }

        public final void nf(boolean r3) {
            this.sh = r3;
        }

        public jdl sh(boolean r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.oe = r3;
            return this;
        }

        public void nf(int r3) {
            if (this.sh == false) goto L5;
            return;
        L5:
            this.dvi = r3;
        }

        public final jdl qam(qam r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.jdl = r3;
            return this;
        }

        public final jdl qam(Class<? extends com.bytedance.qam.qam> r3, com.bytedance.qam.nf<? extends com.bytedance.qam.qam> r4) {
            if (this.sh == true) goto L11;
            if (r3 == null) goto L11;
            if (r4 == null) goto L11;
            String r5 = r4.jdl();
            if (this.nf.contains(r5) == true) goto L11;
            this.nf.add(r5);
            this.qam.put(r3, r4);
        L11:
            return this;
        }

        public final jdl qam(boolean r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.wc = r3;
            return this;
        }

        public jdl qam(long r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.xi = r3;
            return this;
        }

        public jdl qam(int r3) {
            if (this.sh == false) goto L5;
            return this;
        L5:
            this.nih = r3;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.qam.lej$lej, reason: collision with other inner class name */
    public interface InterfaceC0051lej {
        long qam();

        void qam(String r3);
    }

    public interface nf<T extends com.bytedance.qam.qam> {
        void a(ArrayList r3, boolean r4);
    }

    public interface qam {
        byte[] nf(byte[] r3, int r4);

        byte[] qam(byte[] r3, int r4);
    }

    public interface sh {
        ExecutorService qam();
    }

    public static com.bytedance.qam.sh a(Context r3, jdl r4) {
        no.b(r3);
        return new com.bytedance.qam.qam.nf(r3, r4);
    }

    public static void b(boolean r3) {
        com.bytedance.qam.qam.qam.a(r3);
    }
}
