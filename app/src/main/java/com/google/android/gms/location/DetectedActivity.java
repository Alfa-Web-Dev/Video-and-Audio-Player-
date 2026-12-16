package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "DetectedActivityCreator")
@SafeParcelable.Reserved({1000})
public class DetectedActivity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DetectedActivity> CREATOR = null;
    public static final int IN_VEHICLE = 0;
    public static final int ON_BICYCLE = 1;
    public static final int ON_FOOT = 2;
    public static final int RUNNING = 8;
    public static final int STILL = 3;
    public static final int TILTING = 5;
    public static final int UNKNOWN = 4;
    public static final int WALKING = 7;

    @NonNull
    public static final Comparator zza = null;

    @SafeParcelable.Field(id = 1)
    final int zzb;

    @SafeParcelable.Field(id = 2)
    final int zzc;

    static {
        zza = new zzk();
        CREATOR = new zzl();
    }

    @SafeParcelable.Constructor
    public DetectedActivity(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4) {
        this.zzb = r3;
        this.zzc = r4;
    }

    @ShowFirstParty
    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof DetectedActivity) == false) goto L10;
        DetectedActivity r5 = (DetectedActivity) r4;
        if (this.zzb != r5.zzb) goto L10;
        if (this.zzc != r5.zzc) goto L10;
        return true;
    L10:
        return false;
    }

    public int getConfidence() {
        return this.zzc;
    }

    public int getType() {
        int r3 = this.zzb;
        if (r3 > 22) goto L7;
        if (r3 < 0) goto L9;
        return r3;
    L9:
        return 4;
    L7:
        return 4;
    }

    @ShowFirstParty
    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        int r3 = getType();
        if (r3 == 0) goto L31;
        if (r3 != 1) goto L6;
        String r4 = "ON_BICYCLE";
    L32:
        int r5 = this.zzc;
        int r6 = String.valueOf(r4).length();
        StringBuilder r7 = new StringBuilder(((r6 + 36) + String.valueOf(r5).length()) + 1);
        r7.append("DetectedActivity [type=");
        r7.append(r4);
        r7.append(", confidence=");
        r7.append(r5);
        r7.append("]");
        return r7.toString();
    L6:
        if (r3 != 2) goto L8;
        r4 = "ON_FOOT";
        goto L32
    L8:
        if (r3 != 3) goto L10;
        r4 = "STILL";
        goto L32
    L10:
        if (r3 != 4) goto L12;
        r4 = "UNKNOWN";
        goto L32
    L12:
        if (r3 != 5) goto L14;
        r4 = "TILTING";
        goto L32
    L14:
        if (r3 != 7) goto L16;
        r4 = "WALKING";
        goto L32
    L16:
        if (r3 != 8) goto L18;
        r4 = "RUNNING";
        goto L32
    L18:
        if (r3 != 16) goto L20;
        r4 = "IN_ROAD_VEHICLE";
        goto L32
    L20:
        if (r3 == 17) goto L22;
        r4 = Integer.toString(r3);
        goto L32
    L22:
        r4 = "IN_RAIL_VEHICLE";
        goto L32
    L31:
        r4 = "IN_VEHICLE";
        goto L32
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        Preconditions.checkNotNull(r3);
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, this.zzb);
        SafeParcelWriter.writeInt(r3, 2, this.zzc);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
