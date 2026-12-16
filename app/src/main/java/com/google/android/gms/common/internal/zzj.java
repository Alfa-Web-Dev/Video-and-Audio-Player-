package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ConnectionInfoCreator")
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    Bundle zza;

    @SafeParcelable.Field(id = 2)
    Feature[] zzb;

    @SafeParcelable.Field(defaultValue = "0", id = 3)
    int zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    ConnectionTelemetryConfiguration zzd;

    static {
        CREATOR = new zzk();
    }

    public zzj() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeBundle(r5, 1, this.zza, false);
        SafeParcelWriter.writeTypedArray(r5, 2, this.zzb, r6, false);
        SafeParcelWriter.writeInt(r5, 3, this.zzc);
        SafeParcelWriter.writeParcelable(r5, 4, this.zzd, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @SafeParcelable.Constructor
    zzj(@SafeParcelable.Param(id = 1) Bundle r3, @SafeParcelable.Param(id = 2) Feature[] r4, @SafeParcelable.Param(id = 3) int r5, @Nullable @SafeParcelable.Param(id = 4) ConnectionTelemetryConfiguration r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }
}
