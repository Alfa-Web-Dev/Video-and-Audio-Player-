package org.chromium.base;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes7.dex */
final class zzt extends zzv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StrictMode.ThreadPolicy f97684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StrictMode.VmPolicy f97685b;

    private zzt(StrictMode.ThreadPolicy r3, StrictMode.VmPolicy r4) {
        this.f97684a = r3;
        this.f97685b = r4;
    }

    @Override // org.chromium.base.zzv, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        StrictMode.ThreadPolicy r3 = this.f97684a;
        if (r3 == null) goto L5;
        StrictMode.setThreadPolicy(r3);
    L5:
        StrictMode.VmPolicy r4 = this.f97685b;
        if (r4 == null) goto L8;
        StrictMode.setVmPolicy(r4);
    L8:
        TraceEvent.d("StrictModeContext", hashCode());
    }

    /* synthetic */ zzt(StrictMode.ThreadPolicy r3, zzu r4) {
        this(r3, null);
    }

    /* synthetic */ zzt(StrictMode.VmPolicy r3, zzu r4) {
        this(null, r3);
    }
}
