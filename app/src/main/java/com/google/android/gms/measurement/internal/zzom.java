package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "UploadBatchParcelCreator")
public final class zzom extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzom> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final long zza;

    @SafeParcelable.Field(id = 2)
    public byte[] zzb;

    @SafeParcelable.Field(id = 3)
    public final String zzc;

    @SafeParcelable.Field(id = 4)
    public final Bundle zzd;

    @SafeParcelable.Field(id = 5)
    public final int zze;

    @SafeParcelable.Field(id = 6)
    public final long zzf;

    @SafeParcelable.Field(id = 7)
    public String zzg;

    static {
        CREATOR = new zzon();
    }

    @SafeParcelable.Constructor
    zzom(@SafeParcelable.Param(id = 1) long r3, @SafeParcelable.Param(id = 2) byte[] r4, @SafeParcelable.Param(id = 3) String r5, @SafeParcelable.Param(id = 4) Bundle r6, @SafeParcelable.Param(id = 5) int r7, @SafeParcelable.Param(id = 6) long r8, @SafeParcelable.Param(id = 7) String r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        long r3 = this.zza;
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeLong(r6, 1, r3);
        SafeParcelWriter.writeByteArray(r6, 2, this.zzb, false);
        SafeParcelWriter.writeString(r6, 3, this.zzc, false);
        SafeParcelWriter.writeBundle(r6, 4, this.zzd, false);
        SafeParcelWriter.writeInt(r6, 5, this.zze);
        SafeParcelWriter.writeLong(r6, 6, this.zzf);
        SafeParcelWriter.writeString(r6, 7, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }
}
