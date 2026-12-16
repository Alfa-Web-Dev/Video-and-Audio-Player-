package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public String zza;

    @SafeParcelable.Field(id = 3)
    public String zzb;

    @SafeParcelable.Field(id = 4)
    public zzpl zzc;

    @SafeParcelable.Field(id = 5)
    public long zzd;

    @SafeParcelable.Field(id = 6)
    public boolean zze;

    @Nullable
    @SafeParcelable.Field(id = 7)
    public String zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final zzbg zzg;

    @SafeParcelable.Field(id = 9)
    public long zzh;

    @Nullable
    @SafeParcelable.Field(id = 10)
    public zzbg zzi;

    @SafeParcelable.Field(id = 11)
    public final long zzj;

    @Nullable
    @SafeParcelable.Field(id = 12)
    public final zzbg zzk;

    static {
        CREATOR = new zzai();
    }

    zzah(zzah r3) {
        Preconditions.checkNotNull(r3);
        this.zza = r3.zza;
        this.zzb = r3.zzb;
        this.zzc = r3.zzc;
        this.zzd = r3.zzd;
        this.zze = r3.zze;
        this.zzf = r3.zzf;
        this.zzg = r3.zzg;
        this.zzh = r3.zzh;
        this.zzi = r3.zzi;
        this.zzj = r3.zzj;
        this.zzk = r3.zzk;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r3 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeString(r7, 2, this.zza, false);
        SafeParcelWriter.writeString(r7, 3, this.zzb, false);
        SafeParcelWriter.writeParcelable(r7, 4, this.zzc, r8, false);
        SafeParcelWriter.writeLong(r7, 5, this.zzd);
        SafeParcelWriter.writeBoolean(r7, 6, this.zze);
        SafeParcelWriter.writeString(r7, 7, this.zzf, false);
        SafeParcelWriter.writeParcelable(r7, 8, this.zzg, r8, false);
        SafeParcelWriter.writeLong(r7, 9, this.zzh);
        SafeParcelWriter.writeParcelable(r7, 10, this.zzi, r8, false);
        SafeParcelWriter.writeLong(r7, 11, this.zzj);
        SafeParcelWriter.writeParcelable(r7, 12, this.zzk, r8, false);
        SafeParcelWriter.finishObjectHeader(r7, r3);
    }

    @SafeParcelable.Constructor
    zzah(@Nullable @SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) zzpl r5, @SafeParcelable.Param(id = 5) long r6, @SafeParcelable.Param(id = 6) boolean r7, @Nullable @SafeParcelable.Param(id = 7) String r8, @Nullable @SafeParcelable.Param(id = 8) zzbg r9, @SafeParcelable.Param(id = 9) long r10, @Nullable @SafeParcelable.Param(id = 10) zzbg r11, @SafeParcelable.Param(id = 11) long r12, @Nullable @SafeParcelable.Param(id = 12) zzbg r14) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r14;
    }
}
