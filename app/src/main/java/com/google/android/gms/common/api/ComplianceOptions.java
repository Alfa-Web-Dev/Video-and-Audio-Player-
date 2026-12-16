package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "ComplianceOptionsCreator")
public final class ComplianceOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ComplianceOptions> CREATOR = null;

    @NonNull
    public static final ComplianceOptions zza = null;

    @SafeParcelable.Field(getter = "getCallerProductId", id = 1)
    private final int zzb;

    @SafeParcelable.Field(getter = "getDataOwnerProductId", id = 2)
    private final int zzc;

    @SafeParcelable.Field(getter = "getProcessingReason", id = 3)
    private final int zzd;

    @SafeParcelable.Field(defaultValue = "true", getter = "isUserData", id = 4)
    private final boolean zze;

    @KeepForSdk
    public static final class Builder {
        private int zza;
        private int zzb;
        private int zzc;
        private boolean zzd;

        public Builder() {
            this.zza = -1;
            this.zzb = -1;
            this.zzc = 0;
            this.zzd = true;
        }

        @NonNull
        @KeepForSdk
        public ComplianceOptions build() {
            return new ComplianceOptions(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        @KeepForSdk
        public Builder setCallerProductId(int r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setDataOwnerProductId(int r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setIsUserData(boolean r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setProcessingReason(int r3) {
            this.zzc = r3;
            return this;
        }
    }

    static {
        Builder r3 = newBuilder();
        r3.setCallerProductId(-1);
        r3.setDataOwnerProductId(-1);
        r3.setProcessingReason(0);
        r3.setIsUserData(true);
        zza = r3.build();
        CREATOR = new zzc();
    }

    @SafeParcelable.Constructor
    ComplianceOptions(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) int r5, @SafeParcelable.Param(id = 4) boolean r6) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    @NonNull
    @KeepForSdk
    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof ComplianceOptions) == true) goto L5;
        return false;
    L5:
        ComplianceOptions r5 = (ComplianceOptions) r4;
        if (this.zzb == r5.zzb) goto L8;
    L15:
        return false;
    L8:
        if (this.zzc != r5.zzc) goto L15;
        if (this.zzd != r5.zzd) goto L15;
        if (this.zze != r5.zze) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Boolean.valueOf(this.zze)});
    }

    @NonNull
    @KeepForSdk
    public Builder toBuilder() {
        Builder r3 = new Builder();
        r3.setCallerProductId(this.zzb);
        r3.setDataOwnerProductId(this.zzc);
        r3.setProcessingReason(this.zzd);
        r3.setIsUserData(this.zze);
        return r3;
    }

    @NonNull
    public final String toString() {
        int r3 = this.zzb;
        int r4 = String.valueOf(r3).length();
        int r5 = this.zzc;
        int r6 = String.valueOf(r5).length();
        int r7 = this.zzd;
        int r8 = String.valueOf(r7).length();
        boolean r9 = this.zze;
        int r10 = ((((r4 + 55) + r6) + 19) + r8) + 13;
        StringBuilder r11 = new StringBuilder((r10 + String.valueOf(r9).length()) + 1);
        r11.append("ComplianceOptions{callerProductId=");
        r11.append(r3);
        r11.append(", dataOwnerProductId=");
        r11.append(r5);
        r11.append(", processingReason=");
        r11.append(r7);
        r11.append(", isUserData=");
        r11.append(r9);
        r11.append("}");
        return r11.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r3, int r4) {
        int r5 = this.zzb;
        int r6 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, r5);
        SafeParcelWriter.writeInt(r3, 2, this.zzc);
        SafeParcelWriter.writeInt(r3, 3, this.zzd);
        SafeParcelWriter.writeBoolean(r3, 4, this.zze);
        SafeParcelWriter.finishObjectHeader(r3, r6);
    }

    @NonNull
    @KeepForSdk
    public static final Builder newBuilder(@NonNull Context r3) {
        return newBuilder();
    }
}
