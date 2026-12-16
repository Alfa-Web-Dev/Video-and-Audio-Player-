package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "LocationResultCreator")
@SafeParcelable.Reserved({1000})
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = null;
    static final List zza = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationResult.DEFAULT_LOCATIONS", getter = "getLocations", id = 1)
    private final List zzb;

    static {
        zza = Collections.EMPTY_LIST;
        CREATOR = new zzag();
    }

    @SafeParcelable.Constructor
    LocationResult(@SafeParcelable.Param(id = 1) List r3) {
        this.zzb = r3;
    }

    @NonNull
    public static LocationResult create(@NonNull List<Location> r3) {
        if (r3 != null) goto L5;
        r3 = zza;
    L5:
        return new LocationResult(r3);
    }

    @Nullable
    public static LocationResult extractResult(@NonNull Intent r3) {
        if (hasResult(r3) == true) goto L6;
        return null;
    L6:
        LocationResult r4 = (LocationResult) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES", CREATOR);
        if (r4 == null) goto L9;
        return r4;
    L9:
        return (LocationResult) r3.getParcelableExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
    }

    public static boolean hasResult(@NonNull Intent r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT") == false) goto L8;
        return true;
    L8:
        if (r3.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES") == true) goto L13;
        return false;
    L13:
        return true;
    }

    public boolean equals(@Nullable Object r9) {
        if ((r9 instanceof LocationResult) == false) goto L31;
        LocationResult r10 = (LocationResult) r9;
        if (Build.VERSION.SDK_INT < 31) goto L9;
        return this.zzb.equals(r10.zzb);
    L9:
        if (this.zzb.size() == r10.zzb.size()) goto L11;
        return false;
    L11:
        Iterator r3 = this.zzb.iterator();
        Iterator r11 = r10.zzb.iterator();
    L13:
        if (r3.hasNext() == false) goto L29;
        Location r4 = (Location) r3.next();
        Location r5 = (Location) r11.next();
        if (Double.compare(r4.getLatitude(), r5.getLatitude()) != 0) goto L16;
        if (Double.compare(r4.getLongitude(), r5.getLongitude()) != 0) goto L19;
        if (r4.getTime() != r5.getTime()) goto L22;
        if (r4.getElapsedRealtimeNanos() != r5.getElapsedRealtimeNanos()) goto L25;
        if (Objects.equal(r4.getProvider(), r5.getProvider()) == true) goto L13;
        return false;
    L25:
        return false;
    L22:
        return false;
    L19:
        return false;
    L16:
        return false;
    L29:
        return true;
    L31:
        return false;
    }

    @Nullable
    public Location getLastLocation() {
        int r3 = this.zzb.size();
        if (r3 != 0) goto L7;
        return null;
    L7:
        return (Location) this.zzb.get(r3 - 1);
    }

    @NonNull
    public List<Location> getLocations() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb});
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder("LocationResult");
        int r4 = zzak.zza;
        List r5 = this.zzb;
        r3.ensureCapacity(r5.size() * 100);
        r3.append("[");
        Iterator r6 = r5.iterator();
        boolean r7 = false;
    L4:
        if (r6.hasNext() == false) goto L6;
        zzak.zza((Location) r6.next(), r3);
        r3.append(", ");
        r7 = true;
        goto L4
    L6:
        if (r7 == false) goto L8;
        r3.setLength(r3.length() - 2);
    L8:
        r3.append("]");
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, getLocations(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
