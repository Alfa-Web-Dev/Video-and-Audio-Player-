package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzaz implements zzan {
    zzaz() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void a(ClassLoader r3, Set r4) {
        zzay.c(r3, r4, new zzaw());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean b(ClassLoader r3, File r4, File r5, boolean r6) {
        return zzay.d(r3, r4, r5, r6, "zip");
    }
}
