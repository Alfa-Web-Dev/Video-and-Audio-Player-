package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "LocationAvailabilityRequestCreator")
public final class zzad extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzad> CREATOR = null;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", id = 1)
    private final boolean zza;

    @Nullable
    @SafeParcelable.Field(getter = "getImpersonation", id = 2)
    private final com.google.android.gms.internal.location.zze zzb;

    static {
        CREATOR = new zzae();
    }

    @SafeParcelable.Constructor
    zzad(@SafeParcelable.Param(id = 1) boolean r3, @Nullable @SafeParcelable.Param(id = 2) com.google.android.gms.internal.location.zze r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof zzad) == true) goto L5;
        return false;
    L5:
        zzad r5 = (zzad) r4;
        if (this.zza == r5.zza) goto L8;
    L11:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.zza)});
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("LocationAvailabilityRequest[");
        if (this.zza == false) goto L6;
        r3.append("bypass, ");
    L6:
        if (this.zzb == null) goto L8;
        r3.append("impersonation=");
        r3.append(this.zzb);
        r3.append(", ");
    L8:
        r3.setLength(r3.length() - 2);
        r3.append(']');
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        boolean r3 = this.zza;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeBoolean(r5, 1, r3);
        SafeParcelWriter.writeParcelable(r5, 2, this.zzb, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }
}
