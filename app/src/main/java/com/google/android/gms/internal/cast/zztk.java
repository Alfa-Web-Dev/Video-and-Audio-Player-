package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zztk {
    zztk() {
    }

    public static final int zza(int r3, Object r4, Object r5) {
        zztj r6 = (zztj) r4;
        zzti r7 = (zzti) r5;
        if (r6.isEmpty() == true) goto L11;
        Iterator r8 = r6.entrySet().iterator();
        if (r8.hasNext() == true) goto L9;
        return 0;
    L9:
        Map.Entry r9 = (Map.Entry) r8.next();
        r9.getKey();
        r9.getValue();
        throw null;
    L11:
        return 0;
    }
}
