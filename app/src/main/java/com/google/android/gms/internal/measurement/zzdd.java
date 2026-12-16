package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
@SafeParcelable.Reserved({4, 5, 6})
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final long zza;

    @SafeParcelable.Field(id = 2)
    public final long zzb;

    @SafeParcelable.Field(id = 3)
    public final boolean zzc;

    @Nullable
    @SafeParcelable.Field(id = 7)
    public final Bundle zzd;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final String zze;

    static {
        CREATOR = new zzde();
    }

    @SafeParcelable.Constructor
    public zzdd(@SafeParcelable.Param(id = 1) long r3, @SafeParcelable.Param(id = 2) long r4, @SafeParcelable.Param(id = 3) boolean r5, @Nullable @SafeParcelable.Param(id = 7) Bundle r6, @Nullable @SafeParcelable.Param(id = 8) String r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        long r3 = this.zza;
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 1, r3);
        SafeParcelWriter.writeLong(r4, 2, this.zzb);
        SafeParcelWriter.writeBoolean(r4, 3, this.zzc);
        SafeParcelWriter.writeBundle(r4, 7, this.zzd, false);
        SafeParcelWriter.writeString(r4, 8, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
