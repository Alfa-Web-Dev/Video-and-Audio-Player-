package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
class ResourceRecycler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f24834b;

    private static final class ResourceRecyclerCallback implements Handler.Callback {
        ResourceRecyclerCallback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3.what != 1) goto L6;
            ((Resource) r3.obj).recycle();
            return true;
        L6:
            return false;
        }
    }

    ResourceRecycler() {
        this.f24834b = new Handler(Looper.getMainLooper(), new ResourceRecyclerCallback());
    }

    synchronized void a(Resource r3, boolean r4) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f24833a == true) goto L10;
        if (r4 == true) goto L10;
        this.f24833a = true;     // Catch: Throwable -> L8
        r3.recycle();     // Catch: Throwable -> L8
        this.f24833a = false;     // Catch: Throwable -> L8
    L11:
        monitor-exit(this);
        return;
    L10:
        this.f24834b.obtainMessage(1, r3).sendToTarget();     // Catch: Throwable -> L8
        goto L11
    }
}
