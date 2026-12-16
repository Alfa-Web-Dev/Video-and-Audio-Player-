package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzm implements DynamiteModule.VersionPolicy {
    zzm() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r5, String r6, DynamiteModule.VersionPolicy.IVersions r7) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r3 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r4 = r7.zzb(r5, r6);
        r3.localVersion = r4;
        int r8 = 1;
        int r9 = 0;
        if (r4 == 0) goto L5;
        int r10 = r7.zza(r5, r6, false);
        r3.remoteVersion = r10;
    L6:
        int r11 = r3.localVersion;
        if (r11 != 0) goto L10;
        if (r10 != 0) goto L11;
        r8 = 0;
    L14:
        r3.selection = r8;
        return r3;
    L11:
        if (r10 >= r9) goto L14;
        r8 = -1;
        goto L14
    L10:
        r9 = r11;
        goto L11
    L5:
        r10 = r7.zza(r5, r6, true);
        r3.remoteVersion = r10;
        goto L6
    }
}
