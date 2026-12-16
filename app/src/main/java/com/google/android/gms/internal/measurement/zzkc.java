package com.google.android.gms.internal.measurement;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzkc extends zzkm {
    zzkc(zzkg r7, String r8, Long r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    @Nullable
    final /* synthetic */ Object zza(Object r5) {
        if ((r5 instanceof Long) == false) goto L7;
        return (Long) r5;
    L7:
        if ((r5 instanceof String) == true) goto L13;
    L10:
        String r3 = this.zzb;
        String r6 = r5.toString();
        StringBuilder r4 = new StringBuilder((r3.length() + 25) + r6.length());
        r4.append("Invalid long value for ");
        r4.append(r3);
        r4.append(": ");
        r4.append(r6);
        Log.e("PhenotypeFlag", r4.toString());
        return null;
    L13:
        return Long.valueOf(Long.parseLong((String) r5));
    }
}
