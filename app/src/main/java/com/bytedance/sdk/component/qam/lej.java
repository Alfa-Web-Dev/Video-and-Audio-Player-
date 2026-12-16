package com.bytedance.sdk.component.qam;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lej<P, R> extends com.bytedance.sdk.component.qam.nf<P, R> {
    private jdl lej;
    private qam nf;
    private boolean qam;

    public interface nf {
        lej qam();
    }

    interface qam {
        void qam(Object r3);

        void qam(Throwable r3);
    }

    public lej() {
        this.qam = true;
    }

    private boolean wc() {
        if (this.qam == true) goto L6;
        qgq.qam(new IllegalStateException("Jsb async call already finished: " + qam() + ", hashcode: " + hashCode()));
        return false;
    L6:
        return true;
    }

    void jdl() {
        sh();
    }

    protected final void lej() {
        qam(null);
    }

    @Override // com.bytedance.sdk.component.qam.nf
    public /* bridge */ /* synthetic */ String qam() {
        return super.qam();
    }

    protected abstract void qam(P r3, jdl r4) throws Exception;

    protected void sh() {
        this.qam = false;
        this.lej = null;
    }

    protected final void qam(R r3) {
        if (wc() == false) goto L6;
        this.nf.qam(r3);
        sh();
        return;
    }

    protected final void qam(Throwable r3) {
        if (wc() == false) goto L6;
        this.nf.qam(r3);
        sh();
        return;
    }

    void qam(P r3, jdl r4, qam r5) throws Exception {
        this.lej = r4;
        this.nf = r5;
        qam(r3, r4);
    }
}
