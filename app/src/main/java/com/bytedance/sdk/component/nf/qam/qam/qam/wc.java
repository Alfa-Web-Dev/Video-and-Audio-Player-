package com.bytedance.sdk.component.nf.qam.qam.qam;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class wc extends com.bytedance.sdk.component.nf.qam.sh {
    private List<com.bytedance.sdk.component.nf.qam.nf> lej;
    private List<com.bytedance.sdk.component.nf.qam.nf> nf;
    private ExecutorService qam;
    private AtomicInteger sh;

    public wc() {
        this.nf = new CopyOnWriteArrayList();
        this.lej = new CopyOnWriteArrayList();
        this.sh = new AtomicInteger(64);
        if (this.qam != null) goto L6;
        this.qam = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new SynchronousQueue(), new AnonymousClass1(this));
        return;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public List<com.bytedance.sdk.component.nf.qam.nf> lej() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public ExecutorService nf() {
        return this.qam;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public void qam(int r3) {
        this.sh.set(r3);
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public List<com.bytedance.sdk.component.nf.qam.nf> sh() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.nf.qam.sh
    public int qam() {
        return this.sh.get();
    }
}
