package com.bytedance.sdk.openadsdk.ev;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private qam jdl;
    private long lej;
    private qgq nf;
    private ScheduledExecutorService qam;
    private int sh;

    public interface qam {
    }

    public nf(qgq r3, int r4) {
        this.qam = null;
        this.lej = 0;
        this.nf = r3;
        this.sh = r4;
    }

    static /* synthetic */ qam jdl(nf r3) {
        return r3.jdl;
    }

    static /* synthetic */ ScheduledExecutorService lej(nf r3) {
        return r3.qam;
    }

    static /* synthetic */ int nf(nf r3) {
        return r3.sh;
    }

    static /* synthetic */ long qam(nf r3) {
        return r3.lej;
    }

    static /* synthetic */ qgq sh(nf r3) {
        return r3.nf;
    }

    public boolean nf() {
        ScheduledExecutorService r3 = this.qam;
        if (r3 != null) goto L5;
        return true;
    L5:
        return r3.isShutdown();
    }

    public void qam(long r3) {
        this.lej = r3;
    }

    public void qam(int r9) {
        ScheduledExecutorService r3 = Executors.newScheduledThreadPool(1);
        this.qam = r3;
        r3.scheduleAtFixedRate(new AnonymousClass1(this), 0, r9, TimeUnit.MILLISECONDS);
    }

    public void qam() {
        ScheduledExecutorService r3 = this.qam;
        if (r3 == null) goto L6;
        r3.shutdown();
        return;
    }
}
