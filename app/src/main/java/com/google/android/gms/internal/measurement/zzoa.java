package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzoa extends zzoe {
    zzoa() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzoe
    public final void zza() {
        if (zzb() == true) goto L17;
        int r3 = 0;
    L6:
        if (r3 >= zzc()) goto L11;
        Map.Entry r4 = zzd(r3);
        if (((zzlv) ((zzob) r4).zza()).zzd() == false) goto L10;
        r4.setValue(Collections.unmodifiableList((List) r4.getValue()));
    L10:
        r3 = r3 + 1;
        goto L6
    L11:
        Iterator r5 = zze().iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        Map.Entry r6 = (Map.Entry) r5.next();
        if (((zzlv) r6.getKey()).zzd() == false) goto L13;
        r6.setValue(Collections.unmodifiableList((List) r6.getValue()));
    L17:
        super.zza();
    }
}
