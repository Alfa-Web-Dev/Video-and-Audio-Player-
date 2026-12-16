package com.google.android.gms.cast;

import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzw {
    private final String zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final Collection zzc;

    /* synthetic */ zzw(String r3, String r4, Collection r5, boolean r6, boolean r7, zzv r8) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    static /* bridge */ /* synthetic */ String zza(zzw r5) {
        StringBuilder r3 = new StringBuilder(r5.zza);
        String r4 = r5.zzb;
        if (r4 == null) goto L9;
        String r6 = r4.toUpperCase(Locale.ROOT);
        if (r6.matches("[A-F0-9]+") == false) goto L8;
        r3.append("/");
        r3.append(r6);
        goto L9
    L8:
        throw new IllegalArgumentException("Invalid application ID: ".concat(String.valueOf(r5.zzb)));
    L9:
        Collection r7 = r5.zzc;
        if (r7 == null) goto L26;
        if (r7.isEmpty() == true) goto L24;
        if (r5.zzb != null) goto L16;
        r3.append("/");
    L16:
        r3.append("/");
        Iterator r8 = r5.zzc.iterator();
        boolean r9 = true;
    L18:
        if (r8.hasNext() == false) goto L26;
        String r10 = (String) r8.next();
        CastUtils.throwIfInvalidNamespace(r10);
        if (r9 == true) goto L22;
        r3.append(",");
    L22:
        r3.append(CastUtils.zzc(r10));
        r9 = false;
        goto L18
    L24:
        throw new IllegalArgumentException("Must specify at least one namespace");
    L26:
        if (r5.zzb != null) goto L31;
        if (r5.zzc != null) goto L31;
        r3.append("/");
    L31:
        if (r5.zzc != null) goto L33;
        r3.append("/");
    L33:
        r3.append("//ALLOW_IPV6");
        return r3.toString();
    }
}
