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
import com.google.android.gms.internal.location.zzeo;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "LastLocationRequestCreator")
@SafeParcelable.Reserved({4})
public final class LastLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getMaxUpdateAgeMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.location.Granularity.GRANULARITY_PERMISSION_LEVEL", getter = "getGranularity", id = 2)
    private final int zzb;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", id = 3)
    private final boolean zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getImpersonation", id = 5)
    private final com.google.android.gms.internal.location.zze zzd;

    public static final class Builder {
        private long zza;
        private int zzb;
        private final boolean zzc;

        @Nullable
        private final com.google.android.gms.internal.location.zze zzd;

        public Builder() {
            this.zza = Long.MAX_VALUE;
            this.zzb = 0;
            this.zzc = false;
            this.zzd = null;
        }

        @NonNull
        public LastLocationRequest build() {
            return new LastLocationRequest(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder setGranularity(int r3) {
            zzq.zza(r3);
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setMaxUpdateAgeMillis(long r3) {
            if (r3 <= 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "maxUpdateAgeMillis must be greater than 0");
            this.zza = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        public Builder(@NonNull LastLocationRequest r3) {
            this.zza = r3.getMaxUpdateAgeMillis();
            this.zzb = r3.getGranularity();
            this.zzc = r3.zza();
            this.zzd = r3.zzb();
        }
    }

    static {
        CREATOR = new zzaa();
    }

    @SafeParcelable.Constructor
    LastLocationRequest(@SafeParcelable.Param(id = 1) long r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) boolean r5, @Nullable @SafeParcelable.Param(id = 5) com.google.android.gms.internal.location.zze r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof LastLocationRequest) == true) goto L5;
        return false;
    L5:
        LastLocationRequest r8 = (LastLocationRequest) r7;
        if (this.zza == r8.zza) goto L8;
    L15:
        return false;
    L8:
        if (this.zzb != r8.zzb) goto L15;
        if (this.zzc != r8.zzc) goto L15;
        if (Objects.equal(this.zzd, r8.zzd) == false) goto L15;
        return true;
    }

    @Pure
    public int getGranularity() {
        return this.zzb;
    }

    @Pure
    public long getMaxUpdateAgeMillis() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Integer.valueOf(this.zzb), Boolean.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("LastLocationRequest[");
        if (this.zza == Long.MAX_VALUE) goto L6;
        r3.append("maxAge=");
        zzeo.zzc(this.zza, r3);
    L6:
        if (this.zzb == 0) goto L9;
        r3.append(", ");
        r3.append(zzq.zzb(this.zzb));
    L9:
        if (this.zzc == false) goto L12;
        r3.append(", bypass");
    L12:
        if (this.zzd == null) goto L14;
        r3.append(", impersonation=");
        r3.append(this.zzd);
    L14:
        r3.append(']');
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeLong(r5, 1, getMaxUpdateAgeMillis());
        SafeParcelWriter.writeInt(r5, 2, getGranularity());
        SafeParcelWriter.writeBoolean(r5, 3, this.zzc);
        SafeParcelWriter.writeParcelable(r5, 5, this.zzd, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @Pure
    public final boolean zza() {
        return this.zzc;
    }

    @Nullable
    @Pure
    public final com.google.android.gms.internal.location.zze zzb() {
        return this.zzd;
    }
}
