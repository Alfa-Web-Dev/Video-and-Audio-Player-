package org.chromium.net.impl;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzbk implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CronetUploadDataStream f98055a;

    zzbk(CronetUploadDataStream r3) {
        Objects.requireNonNull(r3);
        this.f98055a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CronetUploadDataStream r3 = this.f98055a;     // Catch: Exception -> L4
        CronetUploadDataStream.i(r3);     // Catch: Exception -> L4
        CronetUploadDataStream.g(r3).close();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("cn_".concat(String.valueOf(CronetUploadDataStream.d())), "Exception thrown when closing", e);
    }
}
