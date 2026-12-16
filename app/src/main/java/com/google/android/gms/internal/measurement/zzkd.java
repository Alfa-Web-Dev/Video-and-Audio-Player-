package com.google.android.gms.internal.measurement;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzkd extends zzkm {
    zzkd(zzkg r7, String r8, Boolean r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    @Nullable
    final /* synthetic */ Object zza(Object r5) {
        if ((r5 instanceof Boolean) == false) goto L7;
        return (Boolean) r5;
    L7:
        if ((r5 instanceof String) == false) goto L16;
        String r3 = (String) r5;
        if (zzjg.zzc.matcher(r3).matches() == false) goto L13;
        return Boolean.TRUE;
    L13:
        if (zzjg.zzd.matcher(r3).matches() == false) goto L16;
        return Boolean.FALSE;
    L16:
        String r4 = this.zzb;
        String r6 = r5.toString();
        StringBuilder r7 = new StringBuilder((r4.length() + 28) + r6.length());
        r7.append("Invalid boolean value for ");
        r7.append(r4);
        r7.append(": ");
        r7.append(r6);
        Log.e("PhenotypeFlag", r7.toString());
        return null;
    }
}
