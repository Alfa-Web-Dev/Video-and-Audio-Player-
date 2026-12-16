package com.google.android.gms.internal.fido;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaj {
    private final String zza;
    private final zzah zzb;
    private zzah zzc;

    /* synthetic */ zzaj(String r3, zzai r4) {
        zzah r5 = new zzah(null);
        this.zzb = r5;
        this.zzc = r5;
        r3.getClass();
        this.zza = r3;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder(32);
        r3.append(this.zza);
        r3.append('{');
        zzah r4 = this.zzb.zzc;
        String r5 = "";
    L3:
        if (r4 == null) goto L13;
        Object r6 = r4.zzb;
        r3.append(r5);
        String r7 = r4.zza;
        if (r7 == null) goto L7;
        r3.append(r7);
        r3.append('=');
    L7:
        if (r6 != null) goto L9;
    L11:
        r3.append(r6);
    L12:
        r4 = r4.zzc;
        r5 = ", ";
        goto L3
    L9:
        if (r6.getClass().isArray() == false) goto L11;
        String r8 = Arrays.deepToString(new Object[]{r6});
        r3.append(r8, 1, r8.length() - 1);
        goto L12
    L13:
        r3.append('}');
        return r3.toString();
    }

    public final zzaj zza(String r3, int r4) {
        String r5 = String.valueOf(r4);
        zzaf r6 = new zzaf(null);
        this.zzc.zzc = r6;
        this.zzc = r6;
        r6.zzb = r5;
        r6.zza = "errorCode";
        return this;
    }

    public final zzaj zzb(String r3, @CheckForNull Object r4) {
        zzah r5 = new zzah(null);
        this.zzc.zzc = r5;
        this.zzc = r5;
        r5.zzb = r4;
        r5.zza = r3;
        return this;
    }
}
