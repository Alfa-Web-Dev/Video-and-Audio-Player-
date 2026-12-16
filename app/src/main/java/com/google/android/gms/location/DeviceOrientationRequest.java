package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.zzer;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "DeviceOrientationRequestCreator")
@SafeParcelable.Reserved({1, 3, 4, 5})
public final class DeviceOrientationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DeviceOrientationRequest> CREATOR = null;
    public static final long OUTPUT_PERIOD_DEFAULT = 20000;
    public static final long OUTPUT_PERIOD_FAST = 5000;
    public static final long OUTPUT_PERIOD_MEDIUM = 10000;

    @SafeParcelable.Field(getter = "getSamplingPeriodMicros", id = 2)
    private final long zza;

    @SafeParcelable.Field(defaultValueUnchecked = "false", getter = "isVelocityEnabled", id = 6)
    private final boolean zzb;

    public static final class Builder {
        private long zza;
        private final boolean zzb;

        public Builder(long r3) {
            this.zzb = false;
            setSamplingPeriodMicros(r3);
        }

        @NonNull
        public DeviceOrientationRequest build() {
            return new DeviceOrientationRequest(this.zza, this.zzb);
        }

        @NonNull
        public Builder setSamplingPeriodMicros(long r5) {
            boolean r3 = false;
            if (r5 >= 0) goto L5;
        L7:
            StringBuilder r4 = new StringBuilder(String.valueOf(r5).length() + 102);
            r4.append("Invalid interval: ");
            r4.append(r5);
            r4.append(" should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.");
            zzer.zzb(r3, r4.toString());
            this.zza = r5;
            return this;
        L5:
            if (r5 >= Long.MAX_VALUE) goto L7;
            r3 = true;
            goto L7
        }

        public Builder(@NonNull DeviceOrientationRequest r3) {
            this.zza = r3.zza();
            this.zzb = r3.zzb();
        }
    }

    static {
        CREATOR = new zzn();
    }

    @SafeParcelable.Constructor
    DeviceOrientationRequest(@SafeParcelable.Param(id = 2) long r3, @SafeParcelable.Param(id = 6) boolean r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof DeviceOrientationRequest) == true) goto L8;
        return false;
    L8:
        DeviceOrientationRequest r9 = (DeviceOrientationRequest) r8;
        if (this.zza == r9.zza) goto L11;
    L13:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L13;
        return true;
    }

    @Pure
    public long getSamplingPeriodMicros() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Boolean.valueOf(this.zzb)});
    }

    @NonNull
    public String toString() {
        long r3 = this.zza;
        int r4 = String.valueOf(r3).length();
        if (true == this.zzb) goto L5;
        String r5 = "";
    L6:
        StringBuilder r6 = new StringBuilder(((r4 + 46) + r5.length()) + 1);
        r6.append("DeviceOrientationRequest[samplingPeriodMicros=");
        r6.append(r3);
        r6.append(r5);
        r6.append("]");
        return r6.toString();
    L5:
        r5 = ", withVelocity";
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 2, getSamplingPeriodMicros());
        SafeParcelWriter.writeBoolean(r4, 6, this.zzb);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    final /* synthetic */ long zza() {
        return this.zza;
    }

    final /* synthetic */ boolean zzb() {
        return this.zzb;
    }
}
