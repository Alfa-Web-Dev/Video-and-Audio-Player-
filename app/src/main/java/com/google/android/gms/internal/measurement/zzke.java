package com.google.android.gms.internal.measurement;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzke extends zzkm {
    zzke(zzkg r7, String r8, Double r9, boolean r10) {
        super(r7, "measurement.test.double_flag", r9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    @Nullable
    final /* synthetic */ Object zza(Object r5) {
        if ((r5 instanceof Double) == false) goto L7;
        return (Double) r5;
    L7:
        if ((r5 instanceof Float) == false) goto L11;
        return Double.valueOf(((Float) r5).doubleValue());
    L11:
        if ((r5 instanceof String) == true) goto L17;
    L14:
        String r3 = this.zzb;
        String r6 = r5.toString();
        StringBuilder r4 = new StringBuilder((r3.length() + 27) + r6.length());
        r4.append("Invalid double value for ");
        r4.append(r3);
        r4.append(": ");
        r4.append(r6);
        Log.e("PhenotypeFlag", r4.toString());
        return null;
    L17:
        return Double.valueOf(Double.parseDouble((String) r5));
    }
}
