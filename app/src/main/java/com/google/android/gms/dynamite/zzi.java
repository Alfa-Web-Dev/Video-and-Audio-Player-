package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzi implements DynamiteModule.VersionPolicy {
    zzi() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r6 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r7 = 0;
        int r8 = r5.zza(r3, r4, false);
        r6.remoteVersion = r8;
        if (r8 == 0) goto L6;
        r7 = 1;
    L6:
        r6.selection = r7;
        return r6;
    }
}
