package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzc implements DynamiteModule.VersionPolicy {
    zzc() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) {
        DynamiteModule.VersionPolicy.SelectionResult r6 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r7 = r5.zzb(r3, r4);
        r6.localVersion = r7;
        if (r7 == 0) goto L5;
        int r8 = -1;
    L6:
        r6.selection = r8;
        return r6;
    L5:
        r8 = 0;
        goto L6
    }
}
