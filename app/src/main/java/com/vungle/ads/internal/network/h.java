package com.vungle.ads.internal.network;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    public h() {
    }

    public static final void a(Throwable r3) {
        if ((r3 instanceof ThreadDeath) == false) goto L5;
        throw r3;
    L5:
        if ((r3 instanceof LinkageError) == true) goto L7;
        return;
    L7:
        throw r3;
    }
}
