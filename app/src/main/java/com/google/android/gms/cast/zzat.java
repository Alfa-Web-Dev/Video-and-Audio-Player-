package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "EqualizerBandSettingsCreator")
@SafeParcelable.Reserved({1})
public final class zzat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzat> CREATOR = null;

    @SafeParcelable.Field(getter = "getFrequency", id = 2)
    private final float zza;

    @SafeParcelable.Field(getter = "getQFactor", id = 3)
    private final float zzb;

    @SafeParcelable.Field(getter = "getGainDb", id = 4)
    private final float zzc;

    static {
        CREATOR = new zzau();
    }

    @SafeParcelable.Constructor
    public zzat(@SafeParcelable.Param(id = 2) float r3, @SafeParcelable.Param(id = 3) float r4, @SafeParcelable.Param(id = 4) float r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzat) == true) goto L8;
        return false;
    L8:
        zzat r6 = (zzat) r5;
        if (this.zza == r6.zza) goto L11;
    L15:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L15;
        if (this.zzc != r6.zzc) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Float.valueOf(this.zza), Float.valueOf(this.zzb), Float.valueOf(this.zzc)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeFloat(r3, 2, this.zza);
        SafeParcelWriter.writeFloat(r3, 3, this.zzb);
        SafeParcelWriter.writeFloat(r3, 4, this.zzc);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
