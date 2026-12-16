package com.bytedance.sdk.component.qgq;

import android.os.Bundle;
import com.bytedance.sdk.component.nf.qam.dvi;
import com.bytedance.sdk.component.nf.qam.qam.qam.jdl;
import com.bytedance.sdk.component.nf.qam.qgq;
import com.bytedance.sdk.openadsdk.qz.sh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static lej nf;
    private static jdl qam;
    private dvi lej;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qgq.qam$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface lej {
        boolean nf();

        void qam(String r3, String r4, String r5, int r6, String r7, boolean r8, int r9, int r10);

        boolean qam();
    }

    public interface nf {
        void lej(sh r3);

        void nf(sh r3);

        void qam(sh r3);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qgq.qam$qam, reason: collision with other inner class name */
    public static final class C0067qam {
        final List<qgq> jdl;
        int lej;
        int nf;
        private Bundle no;
        int qam;
        nf sh;
        private Set<String> wc;

        public C0067qam() {
            this.jdl = new ArrayList();
            this.qam = 10000;
            this.nf = 10000;
            this.lej = 10000;
        }

        static /* synthetic */ Set nf(C0067qam r3) {
            return r3.wc;
        }

        public C0067qam lej(long r3, TimeUnit r4) {
            this.lej = qam("timeout", r3, r4);
            return this;
        }

        public C0067qam qam(boolean r3) {
            return this;
        }

        static /* synthetic */ Bundle qam(C0067qam r3) {
            return r3.no;
        }

        public C0067qam nf(long r3, TimeUnit r4) {
            this.nf = qam("timeout", r3, r4);
            return this;
        }

        public C0067qam qam(long r3, TimeUnit r4) {
            this.qam = qam("timeout", r3, r4);
            return this;
        }

        public C0067qam qam(qgq r3) {
            this.jdl.add(r3);
            return this;
        }

        public C0067qam qam(nf r3) {
            this.sh = r3;
            return this;
        }

        private static int qam(String r5, long r6, TimeUnit r8) {
            if (r6 < 0) goto L20;
            if (r8 == null) goto L18;
            long r7 = r8.toMillis(r6);
            if (r7 > 2147483647L) goto L16;
            if (r7 != 0) goto L14;
            if (r6 <= 0) goto L14;
            throw new IllegalArgumentException(r5 + " too small.");
        L14:
            return (int) r7;
        L16:
            throw new IllegalArgumentException(r5 + " too large.");
        L18:
            throw new NullPointerException("unit == null");
        L20:
            throw new IllegalArgumentException(r5 + " < 0");
        }

        public qam qam() {
            return new qam(this, null);
        }
    }

    /* synthetic */ qam(C0067qam r3, AnonymousClass1 r4) {
        this(r3);
    }

    public static boolean jdl() {
        jdl r3 = qam;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.qam();
    }

    public static boolean no() {
        lej r3 = nf;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.nf();
    }

    public static void qam() {
        com.bytedance.sdk.component.qgq.lej.sh.qam(com.bytedance.sdk.component.qgq.lej.sh.qam.qam);
    }

    public static boolean wc() {
        lej r3 = nf;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.qam();
    }

    public com.bytedance.sdk.component.qgq.nf.nf lej() {
        return new com.bytedance.sdk.component.qgq.nf.nf(this.lej);
    }

    public com.bytedance.sdk.component.qgq.nf.sh nf() {
        return new com.bytedance.sdk.component.qgq.nf.sh(this.lej);
    }

    public dvi qgq() {
        return this.lej;
    }

    public com.bytedance.sdk.component.qgq.nf.qam sh() {
        return new com.bytedance.sdk.component.qgq.nf.qam(this.lej);
    }

    private qam(C0067qam r5) {
        dvi.qam r3 = new dvi.qam();
        long r4 = r5.qam;
        TimeUnit r6 = TimeUnit.MILLISECONDS;
        dvi.qam r7 = r3.qam(r4, r6).lej(r5.lej, r6).nf(r5.nf, r6);
        List<qgq> r8 = r5.jdl;
        if (r8 == null) goto L11;
        if (r8.size() <= 0) goto L11;
        Iterator<qgq> r9 = r5.jdl.iterator();
    L8:
        if (r9.hasNext() == false) goto L11;
        r7.qam(r9.next());
    L11:
        if (C0067qam.qam(r5) == null) goto L13;
        C0067qam.qam(r5);
    L13:
        C0067qam.nf(r5);
        r7.qam(r5.sh);
        this.lej = r7.qam();
    }

    public static void qam(jdl r3) {
        qam = r3;
    }

    public static void qam(String r9, String r10, String r11, int r12, String r13, boolean r14, int r15, int r16) {
        lej r3 = nf;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.qam(r9, r10, r11, r12, r13, r14, r15, r16);
    }

    public static void qam(lej r3) {
        nf = r3;
    }
}
