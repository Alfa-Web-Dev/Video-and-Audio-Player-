package com.bytedance.qam;

import com.bytedance.qam.qam.jdl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam<D> {
    private D jdl;
    private InterfaceC0052qam<D> lej;
    private final String nf;
    private final long qam;
    private int sh;
    private int wc;

    /* JADX INFO: renamed from: com.bytedance.qam.qam$qam, reason: collision with other inner class name */
    public interface InterfaceC0052qam<T> {
        Object qam();
    }

    public qam(String r3, InterfaceC0052qam r4) {
        this.nf = r3;
        this.lej = r4;
        this.qam = System.currentTimeMillis();
    }

    public int jdl() {
        return this.wc;
    }

    public D lej() {
        if (this.jdl != null) goto L8;
        InterfaceC0052qam<D> r3 = this.lej;
        if (r3 == null) goto L8;
        this.jdl = (D) r3.qam();
    L8:
        return this.jdl;
    }

    public int nf() {
        return this.sh;
    }

    public abstract int no();

    public long qam() {
        return this.qam;
    }

    public abstract byte[] sh();

    public String toString() {
        if (jdl.f25978a == false) goto L7;
        return "AppEvent{, createTime=" + this.qam + ", id=" + this.nf + ", uploadRetryCount=" + this.wc + '}';
    L7:
        return super.toString();
    }

    public String wc() {
        return this.nf;
    }

    public void nf(int r3) {
        this.wc = r3;
    }

    public void qam(int r3) {
        this.sh = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qam(String r3, Object r4) {
        this.nf = r3;
        this.jdl = r4;
        this.qam = System.currentTimeMillis();
    }
}
