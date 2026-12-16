package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzbd implements zzan {
    zzbd() {
    }

    static void c(ClassLoader r3, Set r4) {
        zzay.c(r3, r4, new zzbb());
    }

    static boolean d(ClassLoader r7, File r8, File r9, boolean r10) {
        return zzat.e(r7, r8, r9, r10, new zzav(), "path", new zzbc());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void a(ClassLoader r3, Set r4) {
        c(r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean b(ClassLoader r3, File r4, File r5, boolean r6) {
        return d(r3, r4, r5, r6);
    }
}
