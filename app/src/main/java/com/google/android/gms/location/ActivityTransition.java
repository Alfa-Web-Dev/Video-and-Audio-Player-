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
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ActivityTransitionCreator")
@SafeParcelable.Reserved({1000})
public class ActivityTransition extends AbstractSafeParcelable {
    public static final int ACTIVITY_TRANSITION_ENTER = 0;
    public static final int ACTIVITY_TRANSITION_EXIT = 1;

    @NonNull
    public static final Parcelable.Creator<ActivityTransition> CREATOR = null;

    @SafeParcelable.Field(getter = "getActivityType", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getTransitionType", id = 2)
    private final int zzb;

    public static class Builder {
        private int zza;
        private int zzb;

        public Builder() {
            this.zza = -1;
            this.zzb = -1;
        }

        @NonNull
        public ActivityTransition build() {
            boolean r3 = false;
            if (this.zza == (-1)) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkState(r4, "Activity type not set.");
            if (this.zzb == (-1)) goto L9;
            r3 = true;
        L9:
            Preconditions.checkState(r3, "Activity transition type not set.");
            return new ActivityTransition(this.zza, this.zzb);
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setActivityTransition(int r3) {
            ActivityTransition.zza(r3);
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setActivityType(int r3) {
            this.zza = r3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SupportedActivityTransition {
    }

    static {
        CREATOR = new zze();
    }

    @SafeParcelable.Constructor
    ActivityTransition(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public static void zza(int r3) {
        boolean r4 = false;
        if (r3 >= 0) goto L5;
    L7:
        StringBuilder r5 = new StringBuilder(String.valueOf(r3).length() + 30);
        r5.append("Transition type ");
        r5.append(r3);
        r5.append(" is not valid.");
        Preconditions.checkArgument(r4, r5.toString());
        return;
    L5:
        if (r3 > 1) goto L7;
        r4 = true;
        goto L7
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityTransition) == true) goto L8;
        return false;
    L8:
        ActivityTransition r6 = (ActivityTransition) r5;
        if (this.zza == r6.zza) goto L11;
    L13:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L13;
        return true;
    }

    public int getActivityType() {
        return this.zza;
    }

    public int getTransitionType() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb)});
    }

    @NonNull
    public String toString() {
        int r3 = this.zza;
        int r4 = String.valueOf(r3).length();
        int r5 = this.zzb;
        int r6 = r4 + 52;
        StringBuilder r7 = new StringBuilder((r6 + String.valueOf(r5).length()) + 1);
        r7.append("ActivityTransition [mActivityType=");
        r7.append(r3);
        r7.append(", mTransitionType=");
        r7.append(r5);
        r7.append("]");
        return r7.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        Preconditions.checkNotNull(r3);
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, getActivityType());
        SafeParcelWriter.writeInt(r3, 2, getTransitionType());
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
