package com.bytedance.sdk.openadsdk.component.reward.lej.nf;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.xb;

/* JADX INFO: loaded from: classes3.dex */
public class nf implements xb.qam {
    private boolean jdl;
    private long lej;
    private qam nf;
    private int no;
    private Handler qam;
    private int qgq;
    private long sh;
    private boolean wc;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.lej.nf.nf$nf, reason: collision with other inner class name */
    public static final enum EnumC0088nf extends Enum<EnumC0088nf> {
        public static final EnumC0088nf lej = null;
        public static final EnumC0088nf nf = null;
        public static final EnumC0088nf qam = null;
        private static final /* synthetic */ EnumC0088nf[] sh = null;

        static {
            EnumC0088nf r3 = new EnumC0088nf("NORMAL", 0);
            qam = r3;
            EnumC0088nf r4 = new EnumC0088nf("TIMEOUT", 1);
            nf = r4;
            EnumC0088nf r5 = new EnumC0088nf("DISCONNECTED", 2);
            lej = r5;
            sh = new EnumC0088nf[]{r3, r4, r5};
        }

        private EnumC0088nf(String r3, int r4) {
            super(r3, r4);
        }

        public static EnumC0088nf valueOf(String r3) {
            return (EnumC0088nf) Enum.valueOf(EnumC0088nf.class, r3);
        }

        public static EnumC0088nf[] values() {
            return (EnumC0088nf[]) sh.clone();
        }
    }

    public interface qam {
        void qam();

        void qam(EnumC0088nf r3);
    }

    public nf() {
        this.qam = new xb(this);
        this.jdl = false;
        this.wc = false;
        this.no = 10000;
        this.qgq = 10000;
    }

    private void lej() {
        if (this.jdl == true) goto L5;
        return;
    L5:
        if (this.nf == null) goto L10;
        this.lej = System.currentTimeMillis();
        this.wc = true;
        this.nf.qam();
        this.qam.removeMessages(2);
        this.qam.sendEmptyMessageDelayed(2, this.qgq);
        this.qam.removeMessages(1);
        this.qam.sendEmptyMessageDelayed(1, this.no);
        return;
    }

    private void sh() {
        if (this.jdl == true) goto L5;
        return;
    L5:
        if (this.wc == true) goto L8;
        return;
    L8:
        if ((System.currentTimeMillis() - this.lej) < this.no) goto L15;
        this.wc = false;
        qam r3 = this.nf;
        if (r3 == null) goto L12;
        r3.qam(EnumC0088nf.nf);
    L12:
        qam();
        return;
    }

    public void nf(int r3) {
        this.qgq = r3;
    }

    public void qam(int r3) {
        this.no = r3;
    }

    public void nf() {
        if (this.jdl == true) goto L5;
        return;
    L5:
        if (this.wc == false) goto L13;
        this.sh = System.currentTimeMillis();
        this.wc = false;
        this.qam.removeMessages(2);
        qam r3 = this.nf;
        if (r3 == null) goto L12;
        r3.qam(EnumC0088nf.qam);
        return;
    L12:
        return;
    }

    public void qam(qam r3) {
        if (this.jdl == true) goto L10;
        this.nf = r3;
        this.jdl = true;
        this.wc = false;
        this.qam.sendEmptyMessage(1);
        if (r3 == null) goto L9;
        r3.qam(EnumC0088nf.qam);
        return;
    L9:
        return;
    }

    public void qam() {
        this.jdl = false;
        this.wc = false;
        this.qam.removeMessages(1);
        this.qam.removeMessages(2);
        this.nf = null;
    }

    @Override // com.bytedance.sdk.component.utils.xb.qam
    public void qam(Message r3) {
        int r4 = r3.what;
        if (r4 != 1) goto L5;
        lej();
        return;
    L5:
        if (r4 == 2) goto L7;
        return;
    L7:
        sh();
    }
}
