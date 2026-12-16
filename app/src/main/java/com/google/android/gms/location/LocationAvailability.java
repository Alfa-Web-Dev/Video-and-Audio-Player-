package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "LocationAvailabilityCreator")
@SafeParcelable.Reserved({1000})
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = null;

    @NonNull
    public static final LocationAvailability zza = null;

    @NonNull
    public static final LocationAvailability zzb = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNSUCCESSFUL", id = 4)
    final int zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", getter = "getCellStatus", id = 1)
    private final int zzd;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", getter = "getWifiStatus", id = 2)
    private final int zze;

    @SafeParcelable.Field(defaultValueUnchecked = "0", getter = "getElapsedRealtimeNs", id = 3)
    private final long zzf;

    @SafeParcelable.Field(getter = "getBatchedStatus", id = 5)
    private final zzal[] zzg;

    static {
        zza = new LocationAvailability(0, 1, 1, 0, null, true);
        zzb = new LocationAvailability(1000, 1, 1, 0, null, false);
        CREATOR = new zzab();
    }

    @SafeParcelable.Constructor
    LocationAvailability(@SafeParcelable.Param(id = 4) int r3, @SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) int r5, @SafeParcelable.Param(id = 3) long r6, @SafeParcelable.Param(id = 5) zzal[] r7, @SafeParcelable.Param(id = 6) boolean r8) {
        int r9 = 1000;
        if (r3 >= 1000) goto L5;
        r9 = 0;
    L5:
        this.zzc = r9;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Nullable
    public static LocationAvailability extractLocationAvailability(@NonNull Intent r3) {
        if (hasLocationAvailability(r3) == true) goto L8;
        return null;
    L8:
        return (LocationAvailability) r3.getParcelableExtra("com.google.android.gms.location.EXTRA_LOCATION_AVAILABILITY");
    L7:
        return null;
    }

    @EnsuresNonNullIf
    public static boolean hasLocationAvailability(@Nullable Intent r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_AVAILABILITY") == false) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof LocationAvailability) == false) goto L16;
        LocationAvailability r8 = (LocationAvailability) r7;
        if (this.zzd != r8.zzd) goto L16;
        if (this.zze != r8.zze) goto L16;
        if (this.zzf != r8.zzf) goto L16;
        if (this.zzc != r8.zzc) goto L16;
        if (Arrays.equals(this.zzg, r8.zzg) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzc)});
    }

    public boolean isLocationAvailable() {
        if (this.zzc >= 1000) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    public String toString() {
        boolean r3 = isLocationAvailable();
        StringBuilder r4 = new StringBuilder(String.valueOf(r3).length() + 22);
        r4.append("LocationAvailability[");
        r4.append(r3);
        r4.append("]");
        return r4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = this.zzd;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeInt(r5, 2, this.zze);
        SafeParcelWriter.writeLong(r5, 3, this.zzf);
        SafeParcelWriter.writeInt(r5, 4, this.zzc);
        SafeParcelWriter.writeTypedArray(r5, 5, this.zzg, r6, false);
        SafeParcelWriter.writeBoolean(r5, 6, isLocationAvailable());
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }
}
