package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzg implements DynamiteModule.VersionPolicy {
    zzg() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r4, String r5, DynamiteModule.VersionPolicy.IVersions r6) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r3 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r7 = r6.zza(r4, r5, true);
        r3.remoteVersion = r7;
        if (r7 == 0) goto L6;
        r3.selection = 1;
        return r3;
    L6:
        int r8 = r6.zzb(r4, r5);
        r3.localVersion = r8;
        if (r8 == 0) goto L9;
        r3.selection = -1;
    L9:
        return r3;
    }
}
