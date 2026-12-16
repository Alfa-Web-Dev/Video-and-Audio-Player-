package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.Supplier;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzjn extends zzkh {
    private final Context zza;

    @Nullable
    private final Supplier zzb;

    zzjn(Context r3, @Nullable Supplier r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzkh) == false) goto L18;
        zzkh r6 = (zzkh) r5;
        if (this.zza.equals(r6.zza()) == false) goto L18;
        Supplier r3 = this.zzb;
        if (r3 != null) goto L15;
        if (r6.zzb() != null) goto L18;
    L17:
        return true;
    L15:
        if (r3.equals(r6.zzb()) == true) goto L17;
    L18:
        return false;
    }

    public final int hashCode() {
        int r3 = this.zza.hashCode() ^ 1000003;
        Supplier r4 = this.zzb;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return (r3 * 1000003) ^ r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        String r3 = this.zza.toString();
        int r4 = r3.length();
        String r5 = String.valueOf(this.zzb);
        int r6 = r4 + 45;
        StringBuilder r7 = new StringBuilder((r6 + r5.length()) + 1);
        r7.append("FlagsContext{context=");
        r7.append(r3);
        r7.append(", hermeticFileOverrides=");
        r7.append(r5);
        r7.append("}");
        return r7.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    @Nullable
    final Supplier zzb() {
        return this.zzb;
    }
}
