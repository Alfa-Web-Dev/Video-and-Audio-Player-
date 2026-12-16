package com.mbridge.msdk.preload.listenter;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class a implements PreloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WeakReference<PreloadListener> f55220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55222c;

    public a(PreloadListener r3) {
        this.f55221b = 0;
        this.f55222c = false;
        if (r3 == null) goto L6;
        this.f55220a = new WeakReference(r3);
        return;
    }

    public boolean a() {
        return this.f55222c;
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public void onPreloadFaild(String r3) {
        WeakReference<PreloadListener> r4 = this.f55220a;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.get() == null) goto L9;
        this.f55220a.get().onPreloadFaild(r3);
        return;
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public void onPreloadSucceed() {
        WeakReference<PreloadListener> r3 = this.f55220a;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.get() == null) goto L9;
        this.f55220a.get().onPreloadSucceed();
        return;
    }

    public void a(boolean r3) {
        this.f55222c = r3;
    }
}
