package com.bytedance.sdk.component.xi.qam;

import com.bytedance.sdk.component.xi.qam.lej;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class sh<T extends lej> {
    private BlockingQueue<T> nf;
    private int qam;

    private sh(int r3) {
        this.nf = new LinkedBlockingQueue();
        this.qam = r3;
    }

    public static sh qam(int r3) {
        return new sh(r3);
    }

    public T qam() {
        return this.nf.poll();
    }

    public boolean qam(T r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        r4.qam();
        if (this.nf.size() < this.qam) goto L9;
        return false;
    L9:
        return this.nf.offer(r4);
    }
}
