package com.google.android.play.core.splitinstall.internal;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class zzaq implements zzar {
    zzaq() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzar
    public final boolean a(Object r8, File r9, File r10) {
        return new File((String) zzbk.g(r8.getClass(), "optimizedPathFor", String.class, File.class, r9, File.class, r10)).exists();
    }
}
