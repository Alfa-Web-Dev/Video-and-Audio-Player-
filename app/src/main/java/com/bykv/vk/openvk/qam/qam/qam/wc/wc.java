package com.bykv.vk.openvk.qam.qam.qam.wc;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class wc implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f25970a;

    public wc(SurfaceHolder.Callback r3) {
        this.f25970a = new WeakReference(r3);
    }

    public SurfaceHolder.Callback a() {
        return (SurfaceHolder.Callback) this.f25970a.get();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        SurfaceHolder.Callback r7 = (SurfaceHolder.Callback) this.f25970a.get();
        if (r7 == null) goto L6;
        r7.surfaceChanged(r3, r4, r5, r6);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r3) {
        SurfaceHolder.Callback r4 = (SurfaceHolder.Callback) this.f25970a.get();
        if (r4 == null) goto L6;
        r4.surfaceCreated(r3);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r3) {
        SurfaceHolder.Callback r4 = (SurfaceHolder.Callback) this.f25970a.get();
        if (r4 == null) goto L6;
        r4.surfaceDestroyed(r3);
        return;
    }
}
