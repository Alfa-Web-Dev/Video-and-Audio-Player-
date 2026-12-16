package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "EqualizerSettingsCreator")
@SafeParcelable.Reserved({1})
public final class zzav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getLowShelf", id = 2)
    private final zzat zza;

    @Nullable
    @SafeParcelable.Field(getter = "getHighShelf", id = 3)
    private final zzat zzb;

    static {
        CREATOR = new zzaw();
    }

    @SafeParcelable.Constructor
    public zzav(@Nullable @SafeParcelable.Param(id = 2) zzat r3, @Nullable @SafeParcelable.Param(id = 3) zzat r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzav) == true) goto L8;
        return false;
    L8:
        zzav r6 = (zzav) r5;
        if (CastUtils.zze(this.zza, r6.zza) == true) goto L11;
    L13:
        return false;
    L11:
        if (CastUtils.zze(this.zzb, r6.zzb) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, this.zza, r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzb, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
