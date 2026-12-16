package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzcb;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class zzae implements zzcb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzcb f34857a;

    public zzae(zzcb r3) {
        this.f34857a = r3;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final /* bridge */ /* synthetic */ Object zza() {
        File r3 = (File) this.f34857a.zza();
        if (r3 != null) goto L7;
        return null;
    L7:
        return com.google.android.play.core.splitinstall.testing.zzaa.a(r3);
    }
}
