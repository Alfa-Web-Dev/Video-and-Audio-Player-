package com.loopj.android.http;

import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class RequestHandle {
    private final WeakReference<AsyncHttpRequest> request;

    public RequestHandle(AsyncHttpRequest r3) {
        this.request = new WeakReference(r3);
    }

    public boolean cancel(final boolean r4) {
        final AsyncHttpRequest r3 = this.request.get();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        new Thread(new AnonymousClass1(this, r3, r4)).start();
        return true;
    L9:
        return r3.cancel(r4);
    }

    public Object getTag() {
        AsyncHttpRequest r3 = this.request.get();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getTag();
    }

    public boolean isCancelled() {
        AsyncHttpRequest r3 = this.request.get();
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isCancelled() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean isFinished() {
        AsyncHttpRequest r3 = this.request.get();
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isDone() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public RequestHandle setTag(Object r3) {
        AsyncHttpRequest r4 = this.request.get();
        if (r4 == null) goto L5;
        r4.setRequestTag(r3);
    L5:
        return this;
    }

    public boolean shouldBeGarbageCollected() {
        if (isCancelled() == false) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        this.request.clear();
    L11:
        return r3;
    L5:
        if (isFinished() == true) goto L8;
        r3 = false;
        goto L9
    }
}
