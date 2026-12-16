package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzbg implements zzan {
    zzbg() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void a(ClassLoader r3, Set r4) {
        zzbd.c(r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean b(ClassLoader r8, File r9, File r10, boolean r11) {
        return zzat.e(r8, r9, r10, r11, new zzav(), "path", new zzbf());
    }
}
