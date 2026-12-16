package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzl implements DynamiteModule.VersionPolicy {
    zzl() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r6 = new DynamiteModule.VersionPolicy.SelectionResult();
        r6.localVersion = r5.zzb(r3, r4);
        int r7 = 1;
        int r8 = r5.zza(r3, r4, true);
        r6.remoteVersion = r8;
        int r9 = r6.localVersion;
        if (r9 != 0) goto L7;
        r9 = 0;
        if (r8 != 0) goto L7;
        r7 = 0;
    L10:
        r6.selection = r7;
        return r6;
    L7:
        if (r8 >= r9) goto L10;
        r7 = -1;
        goto L10
    }
}
