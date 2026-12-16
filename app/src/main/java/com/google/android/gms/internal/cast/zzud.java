package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzud extends zzun {
    zzud(int r3) {
        super(r3, null);
    }

    @Override // com.google.android.gms.internal.cast.zzun
    public final void zza() {
        if (zzj() == true) goto L17;
        int r3 = 0;
    L6:
        if (r3 >= zzb()) goto L11;
        Map.Entry r4 = zzg(r3);
        if (((zzsa) r4.getKey()).zzc() == false) goto L10;
        r4.setValue(Collections.unmodifiableList((List) r4.getValue()));
    L10:
        r3 = r3 + 1;
        goto L6
    L11:
        Iterator r5 = zzc().iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        Map.Entry r6 = (Map.Entry) r5.next();
        if (((zzsa) r6.getKey()).zzc() == false) goto L13;
        r6.setValue(Collections.unmodifiableList((List) r6.getValue()));
    L17:
        super.zza();
    }
}
