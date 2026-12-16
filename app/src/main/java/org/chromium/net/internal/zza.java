package org.chromium.net.internal;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
final class zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f98562a;

    zza(int r3, String r4, int r5, int r6, int r7) {
        this.f98562a = new ArrayList(1);
    }

    final synchronized boolean a(int r3, String r4, int r5, int r6, int r7, int r8) {
        monitor-enter(this);
        List r9 = this.f98562a;     // Catch: Throwable -> L13
        if (r9.size() < 256) goto L9;
        monitor-exit(this);
        return false;
    L9:
        r9.add(Integer.valueOf(r5));     // Catch: Throwable -> L13
        monitor-exit(this);
        return true;
    L13:
        th = move-exception;
        throw th;
    }
}
