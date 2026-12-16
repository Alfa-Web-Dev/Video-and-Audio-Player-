package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CastEurekaInfoCreator")
@SafeParcelable.Reserved({1})
public final class zzz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzz> CREATOR = null;

    @SafeParcelable.Field(getter = "getVersion", id = 2)
    private final int zza;

    @SafeParcelable.Field(getter = "getMultizoneSupported", id = 3)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "getVirtualRemoteSupported", id = 4)
    private final boolean zzc;

    static {
        CREATOR = new zzaa();
    }

    @SafeParcelable.Constructor
    zzz(@SafeParcelable.Param(id = 2) int r3, @SafeParcelable.Param(id = 3) boolean r4, @SafeParcelable.Param(id = 4) boolean r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzz) == true) goto L8;
        return false;
    L8:
        zzz r6 = (zzz) r5;
        if (this.zza == r6.zza) goto L11;
    L15:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L15;
        if (this.zzc != r6.zzc) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Boolean.valueOf(this.zzb), Boolean.valueOf(this.zzc)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 2, this.zza);
        SafeParcelWriter.writeBoolean(r3, 3, this.zzb);
        SafeParcelWriter.writeBoolean(r3, 4, this.zzc);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
