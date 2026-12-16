package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzh implements DynamiteModule.VersionPolicy {
    zzh() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r6 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r7 = r5.zzb(r3, r4);
        r6.localVersion = r7;
        if (r7 == 0) goto L6;
        r6.selection = -1;
        return r6;
    L6:
        int r8 = r5.zza(r3, r4, true);
        r6.remoteVersion = r8;
        if (r8 == 0) goto L9;
        r6.selection = 1;
    L9:
        return r6;
    }
}
