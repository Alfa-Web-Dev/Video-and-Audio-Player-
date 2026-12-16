package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.zzcb;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbd implements zzcb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzcb f34894a;

    public zzbd(zzcb r3) {
        this.f34894a = r3;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final /* bridge */ /* synthetic */ Object zza() {
        Context r3 = ((zzad) this.f34894a).a();
        return new zzbc(r3, r3.getPackageName());
    }
}
