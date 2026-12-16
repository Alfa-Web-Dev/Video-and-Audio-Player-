package com.bykv.vk.openvk.qam.qam.qam.wc;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends jdl implements SurfaceHolder.Callback, nf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ArrayList f25964d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f25965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private wc f25966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private nf.qam f25967c;

    static {
        f25964d = new ArrayList();
    }

    public lej(Context r3) {
        super(r3);
        b();
    }

    private void b() {
        wc r3 = new wc(this);
        this.f25966b = r3;
        f25964d.add(r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public void a(qam r4) {
        this.f25965a = new WeakReference(r4);
        SurfaceHolder r5 = getHolder();
        r5.setFormat(-3);
        Iterator r3 = f25964d.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        wc r6 = (wc) r3.next();
        if (r6 == null) goto L4;
        if (r6.a() != null) goto L4;
        r5.removeCallback(r6);
        r3.remove();
        goto L4
    L10:
        r5.addCallback(this.f25966b);
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public View getView() {
        return this;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int r3) {
        super.onWindowVisibilityChanged(r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public void qam(int r3, int r4) {
        ViewGroup.LayoutParams r5 = getLayoutParams();
        r5.height = r4;
        r5.width = r3;
        setLayoutParams(r5);
    }

    public void setWindowVisibilityChangedListener(nf.qam r3) {
        this.f25967c = r3;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        WeakReference r7 = this.f25965a;
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.get() == null) goto L9;
        ((qam) this.f25965a.get()).qam(r3, r4, r5, r6);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r3) {
        WeakReference r4 = this.f25965a;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.get() == null) goto L9;
        ((qam) this.f25965a.get()).qam(r3);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r3) {
        WeakReference r4 = this.f25965a;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.get() == null) goto L9;
        ((qam) this.f25965a.get()).nf(r3);
        return;
    }
}
