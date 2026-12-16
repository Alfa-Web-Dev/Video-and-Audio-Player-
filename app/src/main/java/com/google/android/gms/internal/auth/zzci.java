package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.SimpleArrayMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzci {
    private final SimpleArrayMap zza;

    zzci(SimpleArrayMap r3) {
        this.zza = r3;
    }

    @Nullable
    public final String zza(@Nullable Uri r3, @Nullable String r4, @Nullable String r5, String r6) {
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
