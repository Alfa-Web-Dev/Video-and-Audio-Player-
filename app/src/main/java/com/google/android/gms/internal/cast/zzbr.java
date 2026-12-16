package com.google.android.gms.internal.cast;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbr {
    public static PendingResult zza(Task r3, final zzbq r4, final zzbq r5) {
        final zzbp r6 = new zzbp(r5);
        r3.addOnSuccessListener(new zzbn(r6, r4)).addOnFailureListener(new zzbo(r6, r5));
        return r6;
    }
}
