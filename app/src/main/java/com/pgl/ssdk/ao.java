package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class ao implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f58660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f58662c;

    public ao(Context r3, int r4, Object[] r5) {
        this.f58660a = r3;
        this.f58661b = r4;
        this.f58662c = r5;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f58661b != 222) goto L5;
        ak.a(this.f58660a).a();     // Catch: Throwable -> L11
    L5:
        byte[] r3 = (byte[]) com.pgl.ssdk.ces.a.meta(this.f58661b, this.f58660a, this.f58662c);     // Catch: Throwable -> L11
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.length <= 0) goto L15;
        new ap(this.f58660a, this.f58661b).a(1, 2, r3);     // Catch: Throwable -> L11
        return;
    L15:
        return;
    }
}
