package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
public final class zzpl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpl> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @SafeParcelable.Field(id = 3)
    public final long zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final Long zzd;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final String zze;

    @SafeParcelable.Field(id = 7)
    public final String zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final Double zzg;

    static {
        CREATOR = new zzpm();
    }

    @SafeParcelable.Constructor
    zzpl(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) long r5, @Nullable @SafeParcelable.Param(id = 4) Long r6, @SafeParcelable.Param(id = 5) Float r7, @Nullable @SafeParcelable.Param(id = 6) String r8, @SafeParcelable.Param(id = 7) String r9, @Nullable @SafeParcelable.Param(id = 8) Double r10) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        if (r3 != 1) goto L7;
        if (r7 == null) goto L6;
        r10 = Double.valueOf(r7.doubleValue());
        goto L7
    L6:
        r10 = null;
    L7:
        this.zzg = r10;
        this.zze = r8;
        this.zzf = r9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        zzpm.zza(this, r3, r4);
    }

    @Nullable
    public final Object zza() {
        Long r3 = this.zzd;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Double r4 = this.zzg;
        if (r4 == null) goto L8;
        return r4;
    L8:
        String r5 = this.zze;
        if (r5 == null) goto L11;
        return r5;
    L11:
        return null;
    }

    zzpl(zzpn r7) {
        this(r7.zzc, r7.zzd, r7.zze, r7.zzb);
    }

    zzpl(String r3, long r4, @Nullable Object r5, String r6) {
        Preconditions.checkNotEmpty(r3);
        this.zza = 2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzf = r6;
        if (r5 != null) goto L7;
        this.zzd = null;
        this.zzg = null;
        this.zze = null;
        return;
    L7:
        if ((r5 instanceof Long) == false) goto L11;
        this.zzd = (Long) r5;
        this.zzg = null;
        this.zze = null;
        return;
    L11:
        if ((r5 instanceof String) == false) goto L15;
        this.zzd = null;
        this.zzg = null;
        this.zze = (String) r5;
        return;
    L15:
        if ((r5 instanceof Double) == false) goto L19;
        this.zzd = null;
        this.zzg = (Double) r5;
        this.zze = null;
        return;
    L19:
        throw new IllegalArgumentException("User attribute given of un-supported type");
    }
}
