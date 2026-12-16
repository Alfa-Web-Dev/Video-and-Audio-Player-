package com.bytedance.sdk.openadsdk.sh.qam;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class oe {
    public static oe qam;
    private final Map<String, qam> lej;
    private qam nf;
    private volatile boolean sh;

    public static class qam {
        private final int nf;
        private final int qam;

        public qam(int r3, int r4) {
            if (r3 >= 0) goto L5;
        L7:
            r3 = 3;
        L8:
            this.qam = r3;
            if (r4 >= 10) goto L12;
            r4 = 30;
        L12:
            this.nf = r4;
            return;
        L5:
            if (r3 > 5) goto L7;
            goto L7
        }

        public int nf() {
            return this.nf;
        }

        public int qam() {
            return this.qam;
        }
    }

    static {
        qam = new oe();
    }

    public oe() {
        this.lej = new HashMap();
    }

    private int lej() {
        qam r3 = this.nf;
        if (r3 != null) goto L5;
        return 30;
    L5:
        return r3.nf();
    }

    private int nf() {
        qam r3 = this.nf;
        if (r3 != null) goto L5;
        return 3;
    L5:
        return r3.qam();
    }

    public void qam(qam r3) {
        this.nf = r3;
    }

    public void qam(String r3, qam r4) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        if (r4 == null) goto L8;
        this.lej.put(r3, r4);
        return;
    L8:
        return;
    }

    public int nf(String r3) {
        qam r4 = this.lej.get(r3);
        if (r4 != null) goto L7;
        return lej();
    L7:
        return r4.nf();
    }

    public int qam(String r3) {
        if (qam() == true) goto L6;
        return 4;
    L6:
        qam r4 = this.lej.get(r3);
        if (r4 != null) goto L11;
        return nf();
    L11:
        return r4.qam();
    }

    public boolean qam() {
        return this.sh;
    }

    public void qam(boolean r3) {
        this.sh = r3;
    }
}
