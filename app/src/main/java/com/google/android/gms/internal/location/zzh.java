package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DeviceOrientationRequestInternalCreator")
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = null;
    static final List zza = null;
    static final DeviceOrientationRequest zzb = null;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequestInternal.DEFAULT_DEVICE_ORIENTATION_REQUEST", id = 1)
    final DeviceOrientationRequest zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequestInternal.DEFAULT_CLIENTS", id = 2)
    final List zzd;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 3)
    final String zze;

    static {
        zza = Collections.EMPTY_LIST;
        zzb = new DeviceOrientationRequest.Builder(20000).build();
        CREATOR = new zzi();
    }

    @SafeParcelable.Constructor
    zzh(@SafeParcelable.Param(id = 1) DeviceOrientationRequest r3, @SafeParcelable.Param(id = 2) List r4, @SafeParcelable.Param(id = 3) String r5) {
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzh) == true) goto L5;
        return false;
    L5:
        zzh r5 = (zzh) r4;
        if (Objects.equal(this.zzc, r5.zzc) == true) goto L8;
    L13:
        return false;
    L8:
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L13;
        if (Objects.equal(this.zze, r5.zze) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }

    public final String toString() {
        String r3 = String.valueOf(this.zzc);
        String r4 = String.valueOf(this.zzd);
        int r5 = r3.length();
        int r6 = r4.length();
        String r7 = this.zze;
        int r8 = ((r5 + 68) + r6) + 7;
        StringBuilder r9 = new StringBuilder((r8 + String.valueOf(r7).length()) + 2);
        r9.append("DeviceOrientationRequestInternal[deviceOrientationRequest=");
        r9.append(r3);
        r9.append(", clients=");
        r9.append(r4);
        r9.append(", tag='");
        r9.append(r7);
        r9.append("']");
        return r9.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zzc, r6, false);
        SafeParcelWriter.writeTypedList(r5, 2, this.zzd, false);
        SafeParcelWriter.writeString(r5, 3, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
