package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes2.dex */
public final class PreloadTarget<Z> extends CustomTarget<Z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f25524e = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RequestManager f25525d;

    static {
        f25524e = new Handler(Looper.getMainLooper(), new AnonymousClass1());
    }

    void a() {
        this.f25525d.n(this);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void d(Drawable r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void e(Object r3, Transition r4) {
        Request r5 = b();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isComplete() == false) goto L9;
        f25524e.obtainMessage(1, this).sendToTarget();
        return;
    }
}
