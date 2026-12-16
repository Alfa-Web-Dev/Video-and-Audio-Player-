package com.bytedance.sdk.component.nf.qam.qam.qam;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends com.bytedance.sdk.component.nf.qam.sh {
    public static volatile nih qam;
    private List<com.bytedance.sdk.component.nf.qam.nf> lej;
    private List<com.bytedance.sdk.component.nf.qam.nf> nf;
    private ExecutorService sh;

    public qam(ExecutorService r3) {
        this.nf = new CopyOnWriteArrayList();
        this.lej = new CopyOnWriteArrayList();
        this.sh = r3;
    }

    public boolean jdl() {
        if (qam != null) goto L5;
        return false;
    L5:
        if (qam.qam() == null) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public List<com.bytedance.sdk.component.nf.qam.nf> lej() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public ExecutorService nf() {
        if (qam == null) goto L5;
        ExecutorService r3 = qam.qam();
    L6:
        if (r3 == null) goto L9;
        return r3;
    L9:
        return this.sh;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public int qam() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public List<com.bytedance.sdk.component.nf.qam.nf> sh() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public void qam(int r3) {
    }

    public static void qam(nih r3) {
        qam = r3;
    }
}
