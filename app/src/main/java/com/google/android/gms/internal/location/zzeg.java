package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationRequestInternalCreator")
@SafeParcelable.Reserved({2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1000})
@Deprecated
public final class zzeg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeg> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 1)
    LocationRequest zza;

    static {
        CREATOR = new zzeh();
    }

    @SafeParcelable.Constructor
    zzeg(@SafeParcelable.Param(id = 1) LocationRequest r3, @Nullable @SafeParcelable.RemovedParam(defaultValueUnchecked = "null", id = 5) List r4, @SafeParcelable.RemovedParam(defaultValue = "false", id = 8) boolean r5, @SafeParcelable.RemovedParam(defaultValue = "false", id = 9) boolean r6, @SafeParcelable.RemovedParam(defaultValue = "false", id = 11) boolean r7, @SafeParcelable.RemovedParam(defaultValue = "false", id = 12) boolean r8, @Nullable @SafeParcelable.RemovedParam(defaultValueUnchecked = "null", id = 13) String r9, @SafeParcelable.RemovedParam(defaultValueUnchecked = "Long.MAX_VALUE", id = 14) long r10) {
        LocationRequest.Builder r11 = new LocationRequest.Builder(r3);
        if (r4 == null) goto L13;
        if (r4.isEmpty() == false) goto L7;
        WorkSource r12 = null;
    L11:
        r11.zzc(r12);
        goto L13
    L7:
        r12 = new WorkSource();
        Iterator r13 = r4.iterator();
    L9:
        if (r13.hasNext() == false) goto L11;
        ClientIdentity r14 = (ClientIdentity) r13.next();
        WorkSourceUtil.add(r12, r14.uid, r14.packageName);
    L13:
        if (r5 == false) goto L15;
        r11.setGranularity(1);
    L15:
        if (r6 == false) goto L17;
        r11.zza(2);
    L17:
        if (r7 == false) goto L19;
        r11.zzb(true);
    L19:
        if (r8 == false) goto L22;
        r11.setWaitForAccurateLocation(true);
    L22:
        if (r10 == Long.MAX_VALUE) goto L24;
        r11.setMaxUpdateAgeMillis(r10);
    L24:
        this.zza = r11.build();
    }

    @Deprecated
    public static zzeg zza(@Nullable String r10, LocationRequest r11) {
        return new zzeg(r11, null, false, false, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(@Nullable Object r3) {
        if ((r3 instanceof zzeg) == true) goto L5;
        return false;
    L5:
        return Objects.equal(this.zza, ((zzeg) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zza, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
