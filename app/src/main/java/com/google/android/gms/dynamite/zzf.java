package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzf implements DynamiteModule.VersionPolicy.IVersions {
    zzf() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.IVersions
    public final int zza(Context r3, String r4, boolean r5) throws DynamiteModule.LoadingException {
        return DynamiteModule.zza(r3, r4, r5);
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.IVersions
    public final int zzb(Context r3, String r4) {
        return DynamiteModule.getLocalVersion(r3, r4);
    }
}
