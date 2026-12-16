package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ActivityTransitionEventCreator")
@SafeParcelable.Reserved({1000})
public class ActivityTransitionEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = null;

    @SafeParcelable.Field(getter = "getActivityType", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getTransitionType", id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "getElapsedRealTimeNanos", id = 3)
    private final long zzc;

    static {
        CREATOR = new zzf();
    }

    @SafeParcelable.Constructor
    public ActivityTransitionEvent(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) long r5) {
        ActivityTransition.zza(r4);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ActivityTransitionEvent) == true) goto L8;
        return false;
    L8:
        ActivityTransitionEvent r9 = (ActivityTransitionEvent) r8;
        if (this.zza == r9.zza) goto L11;
    L15:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L15;
        if (this.zzc != r9.zzc) goto L15;
        return true;
    }

    public int getActivityType() {
        return this.zza;
    }

    public long getElapsedRealTimeNanos() {
        return this.zzc;
    }

    public int getTransitionType() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Long.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        int r4 = this.zza;
        StringBuilder r5 = new StringBuilder(String.valueOf(r4).length() + 13);
        r5.append("ActivityType ");
        r5.append(r4);
        r3.append(r5.toString());
        r3.append(" ");
        int r6 = this.zzb;
        StringBuilder r7 = new StringBuilder(String.valueOf(r6).length() + 15);
        r7.append("TransitionType ");
        r7.append(r6);
        r3.append(r7.toString());
        r3.append(" ");
        long r8 = this.zzc;
        StringBuilder r9 = new StringBuilder(String.valueOf(r8).length() + 21);
        r9.append("ElapsedRealTimeNanos ");
        r9.append(r8);
        r3.append(r9.toString());
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        Preconditions.checkNotNull(r4);
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, getActivityType());
        SafeParcelWriter.writeInt(r4, 2, getTransitionType());
        SafeParcelWriter.writeLong(r4, 3, getElapsedRealTimeNanos());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
