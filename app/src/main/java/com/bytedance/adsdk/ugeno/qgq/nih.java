package com.bytedance.adsdk.ugeno.qgq;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class nih implements Runnable {
    private WeakReference<Runnable> qam;

    public nih(Runnable r3) {
        this.qam = new WeakReference(r3);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable r3 = this.qam.get();
        if (r3 == null) goto L6;
        r3.run();
        return;
    }
}
