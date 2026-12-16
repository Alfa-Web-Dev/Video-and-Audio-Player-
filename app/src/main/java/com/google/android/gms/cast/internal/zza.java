package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ApplicationStatusCreator")
@SafeParcelable.Reserved({1})
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getApplicationStatusText", id = 2)
    private final String zza;

    static {
        CREATOR = new zzb();
    }

    public zza() {
        this.zza = null;
    }

    public final boolean equals(@Nullable Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof zza) == true) goto L10;
        return false;
    L10:
        return CastUtils.zze(this.zza, ((zza) r3).zza);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zza});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @Nullable
    public final String zza() {
        return this.zza;
    }

    @SafeParcelable.Constructor
    zza(@Nullable @SafeParcelable.Param(id = 2) String r3) {
        this.zza = r3;
    }
}
