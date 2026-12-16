package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzbg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbg> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final zzbe zzb;

    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @SafeParcelable.Field(id = 5)
    public final long zzd;

    static {
        CREATOR = new zzbh();
    }

    zzbg(zzbg r3, long r4) {
        Preconditions.checkNotNull(r3);
        this.zza = r3.zza;
        this.zzb = r3.zzb;
        this.zzc = r3.zzc;
        this.zzd = r4;
    }

    public final String toString() {
        String r3 = String.valueOf(this.zzb);
        String r4 = this.zzc;
        int r5 = String.valueOf(r4).length();
        String r6 = this.zza;
        int r7 = String.valueOf(r6).length();
        int r8 = ((r5 + 13) + r7) + 8;
        StringBuilder r9 = new StringBuilder(r8 + r3.length());
        r9.append("origin=");
        r9.append(r4);
        r9.append(",name=");
        r9.append(r6);
        r9.append(",params=");
        r9.append(r3);
        return r9.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        zzbh.zza(this, r3, r4);
    }

    @SafeParcelable.Constructor
    public zzbg(@SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) zzbe r4, @SafeParcelable.Param(id = 4) String r5, @SafeParcelable.Param(id = 5) long r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }
}
