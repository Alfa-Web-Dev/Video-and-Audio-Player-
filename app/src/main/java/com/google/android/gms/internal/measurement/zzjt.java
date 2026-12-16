package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjt {
    private final SimpleArrayMap zza;

    zzjt(SimpleArrayMap r3) {
        this.zza = r3;
    }

    public final String zza(Uri r3, String r4, String r5, String r6) {
        if (r3 == null) goto L5;
        SimpleArrayMap r7 = (SimpleArrayMap) this.zza.get(r3.toString());
    L6:
        if (r7 != null) goto L9;
        return null;
    L9:
        return (String) r7.get("".concat(r6));
    L5:
        r7 = null;
        goto L6
    }
}
