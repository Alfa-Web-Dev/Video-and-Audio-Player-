package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DeviceStatusCreator")
@SafeParcelable.Reserved({1})
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = null;

    @SafeParcelable.Field(getter = "getVolume", id = 2)
    private double zza;

    @SafeParcelable.Field(getter = "getMuteState", id = 3)
    private boolean zzb;

    @SafeParcelable.Field(getter = "getActiveInputState", id = 4)
    private int zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getApplicationMetadata", id = 5)
    private ApplicationMetadata zzd;

    @SafeParcelable.Field(getter = "getStandbyState", id = 6)
    private int zze;

    @Nullable
    @SafeParcelable.Field(getter = "getEqualizerSettings", id = 7)
    private com.google.android.gms.cast.zzav zzf;

    @SafeParcelable.Field(getter = "getStepInterval", id = 8)
    private double zzg;

    static {
        CREATOR = new zzac();
    }

    public zzab() {
        this(Double.NaN, false, -1, null, -1, null, Double.NaN);
    }

    public final boolean equals(@Nullable Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzab) == true) goto L8;
        return false;
    L8:
        zzab r9 = (zzab) r8;
        if (this.zza == r9.zza) goto L11;
    L23:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L23;
        if (this.zzc != r9.zzc) goto L23;
        if (CastUtils.zze(this.zzd, r9.zzd) == false) goto L23;
        if (this.zze != r9.zze) goto L23;
        com.google.android.gms.cast.zzav r3 = this.zzf;
        if (CastUtils.zze(r3, r3) == false) goto L23;
        if (this.zzg != r9.zzg) goto L23;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Double.valueOf(this.zza), Boolean.valueOf(this.zzb), Integer.valueOf(this.zzc), this.zzd, Integer.valueOf(this.zze), this.zzf, Double.valueOf(this.zzg)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", new Object[]{Double.valueOf(this.zza)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeDouble(r5, 2, this.zza);
        SafeParcelWriter.writeBoolean(r5, 3, this.zzb);
        SafeParcelWriter.writeInt(r5, 4, this.zzc);
        SafeParcelWriter.writeParcelable(r5, 5, this.zzd, r6, false);
        SafeParcelWriter.writeInt(r5, 6, this.zze);
        SafeParcelWriter.writeParcelable(r5, 7, this.zzf, r6, false);
        SafeParcelWriter.writeDouble(r5, 8, this.zzg);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    public final double zza() {
        return this.zzg;
    }

    public final double zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zze;
    }

    @Nullable
    public final ApplicationMetadata zze() {
        return this.zzd;
    }

    @Nullable
    public final com.google.android.gms.cast.zzav zzf() {
        return this.zzf;
    }

    public final boolean zzg() {
        return this.zzb;
    }

    @SafeParcelable.Constructor
    zzab(@SafeParcelable.Param(id = 2) double r3, @SafeParcelable.Param(id = 3) boolean r4, @SafeParcelable.Param(id = 4) int r5, @Nullable @SafeParcelable.Param(id = 5) ApplicationMetadata r6, @SafeParcelable.Param(id = 6) int r7, @Nullable @SafeParcelable.Param(id = 7) com.google.android.gms.cast.zzav r8, @SafeParcelable.Param(id = 8) double r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
    }
}
