package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.internal.location.zzeo;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "CurrentLocationRequestCreator")
@SafeParcelable.Reserved({8})
public final class CurrentLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getMaxUpdateAgeMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(defaultValueUnchecked = "Granularity.GRANULARITY_PERMISSION_LEVEL", getter = "getGranularity", id = 2)
    private final int zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "Priority.PRIORITY_BALANCED_POWER_ACCURACY", getter = "getPriority", id = 3)
    private final int zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getDurationMillis", id = 4)
    private final long zzd;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", id = 5)
    private final boolean zze;

    @SafeParcelable.Field(defaultValueUnchecked = "ThrottleBehavior.THROTTLE_BACKGROUND", getter = "getThrottleBehavior", id = 7)
    private final int zzf;

    @SafeParcelable.Field(defaultValueUnchecked = "new android.os.WorkSource()", getter = "getWorkSource", id = 6)
    private final WorkSource zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getImpersonation", id = 9)
    private final com.google.android.gms.internal.location.zze zzh;

    public static final class Builder {
        private long zza;
        private int zzb;
        private int zzc;
        private long zzd;
        private final boolean zze;
        private final int zzf;

        @Nullable
        private final WorkSource zzg;

        @Nullable
        private final com.google.android.gms.internal.location.zze zzh;

        public Builder() {
            this.zza = 10000;
            this.zzb = 0;
            this.zzc = 102;
            this.zzd = Long.MAX_VALUE;
            this.zze = false;
            this.zzf = 0;
            this.zzg = null;
            this.zzh = null;
        }

        @NonNull
        public CurrentLocationRequest build() {
            long r3 = this.zza;
            int r4 = this.zzb;
            int r5 = this.zzc;
            long r6 = this.zzd;
            WorkSource r9 = new WorkSource(this.zzg);
            return new CurrentLocationRequest(r3, r4, r5, r6, this.zze, this.zzf, r9, this.zzh);
        }

        @NonNull
        public Builder setDurationMillis(long r3) {
            if (r3 <= 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "durationMillis must be greater than 0");
            this.zzd = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setGranularity(int r3) {
            zzq.zza(r3);
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setMaxUpdateAgeMillis(long r3) {
            if (r3 < 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "maxUpdateAgeMillis must be greater than or equal to 0");
            this.zza = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setPriority(int r3) {
            zzan.zza(r3);
            this.zzc = r3;
            return this;
        }

        public Builder(@NonNull CurrentLocationRequest r3) {
            this.zza = r3.getMaxUpdateAgeMillis();
            this.zzb = r3.getGranularity();
            this.zzc = r3.getPriority();
            this.zzd = r3.getDurationMillis();
            this.zze = r3.zza();
            this.zzf = r3.zzb();
            this.zzg = new WorkSource(r3.zzc());
            this.zzh = r3.zzd();
        }
    }

    static {
        CREATOR = new zzj();
    }

    @SafeParcelable.Constructor
    CurrentLocationRequest(@SafeParcelable.Param(id = 1) long r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) int r5, @SafeParcelable.Param(id = 4) long r6, @SafeParcelable.Param(id = 5) boolean r7, @SafeParcelable.Param(id = 7) int r8, @SafeParcelable.Param(id = 6) WorkSource r9, @Nullable @SafeParcelable.Param(id = 9) com.google.android.gms.internal.location.zze r10) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof CurrentLocationRequest) == true) goto L5;
        return false;
    L5:
        CurrentLocationRequest r8 = (CurrentLocationRequest) r7;
        if (this.zza == r8.zza) goto L8;
    L23:
        return false;
    L8:
        if (this.zzb != r8.zzb) goto L23;
        if (this.zzc != r8.zzc) goto L23;
        if (this.zzd != r8.zzd) goto L23;
        if (this.zze != r8.zze) goto L23;
        if (this.zzf != r8.zzf) goto L23;
        if (Objects.equal(this.zzg, r8.zzg) == false) goto L23;
        if (Objects.equal(this.zzh, r8.zzh) == false) goto L23;
        return true;
    }

    @Pure
    public long getDurationMillis() {
        return this.zzd;
    }

    @Pure
    public int getGranularity() {
        return this.zzb;
    }

    @Pure
    public long getMaxUpdateAgeMillis() {
        return this.zza;
    }

    @Pure
    public int getPriority() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Long.valueOf(this.zzd)});
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("CurrentLocationRequest[");
        r3.append(zzan.zzb(this.zzc));
        if (this.zza == Long.MAX_VALUE) goto L6;
        r3.append(", maxAge=");
        zzeo.zzc(this.zza, r3);
    L6:
        if (this.zzd == Long.MAX_VALUE) goto L9;
        r3.append(", duration=");
        r3.append(this.zzd);
        r3.append("ms");
    L9:
        if (this.zzb == 0) goto L12;
        r3.append(", ");
        r3.append(zzq.zzb(this.zzb));
    L12:
        if (this.zze == false) goto L15;
        r3.append(", bypass");
    L15:
        if (this.zzf == 0) goto L18;
        r3.append(", ");
        r3.append(zzar.zzb(this.zzf));
    L18:
        if (WorkSourceUtil.isEmpty(this.zzg) == true) goto L21;
        r3.append(", workSource=");
        r3.append(this.zzg);
    L21:
        if (this.zzh == null) goto L23;
        r3.append(", impersonation=");
        r3.append(this.zzh);
    L23:
        r3.append(']');
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeLong(r5, 1, getMaxUpdateAgeMillis());
        SafeParcelWriter.writeInt(r5, 2, getGranularity());
        SafeParcelWriter.writeInt(r5, 3, getPriority());
        SafeParcelWriter.writeLong(r5, 4, getDurationMillis());
        SafeParcelWriter.writeBoolean(r5, 5, this.zze);
        SafeParcelWriter.writeParcelable(r5, 6, this.zzg, r6, false);
        SafeParcelWriter.writeInt(r5, 7, this.zzf);
        SafeParcelWriter.writeParcelable(r5, 9, this.zzh, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @Pure
    public final boolean zza() {
        return this.zze;
    }

    @Pure
    public final int zzb() {
        return this.zzf;
    }

    @NonNull
    @Pure
    public final WorkSource zzc() {
        return this.zzg;
    }

    @Nullable
    @Pure
    public final com.google.android.gms.internal.location.zze zzd() {
        return this.zzh;
    }
}
