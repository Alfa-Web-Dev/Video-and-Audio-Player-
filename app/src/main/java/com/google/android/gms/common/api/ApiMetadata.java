package com.google.android.gms.common.api;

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
@SafeParcelable.Class(creator = "ApiMetadataCreator")
public final class ApiMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiMetadata> CREATOR = null;

    @NonNull
    public static final ApiMetadata zza = null;
    private static final ApiMetadata zzb = null;

    @Nullable
    @SafeParcelable.Field(getter = "getComplianceOptions", id = 1)
    private final ComplianceOptions zzc;

    @SafeParcelable.Field(getter = "isCallbackSupportEnabled", id = 2)
    private final boolean zzd;
    private boolean zze;

    @KeepForSdk
    public static final class Builder {

        @Nullable
        private ComplianceOptions zza;
        private boolean zzb;
        private boolean zzc;

        public Builder() {
            this.zzb = false;
        }

        @NonNull
        @KeepForSdk
        public ApiMetadata build() {
            ApiMetadata r3 = new ApiMetadata(this.zza, this.zzb);
            r3.zza(this.zzc);
            return r3;
        }

        @NonNull
        @KeepForSdk
        public Builder setCallbackSupportEnabled(boolean r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setComplianceOptions(@Nullable ComplianceOptions r3) {
            this.zza = r3;
            return this;
        }

        final /* synthetic */ Builder zza(boolean r3) {
            this.zzc = r3;
            return this;
        }
    }

    static {
        CREATOR = zza.zza();
        zzb = newBuilder().build();
        Builder r3 = newBuilder();
        r3.zza(true);
        zza = r3.build();
    }

    @SafeParcelable.Constructor
    ApiMetadata(@Nullable @SafeParcelable.Param(id = 1) ComplianceOptions r3, @SafeParcelable.Param(id = 2) boolean r4) {
        this.zzc = r3;
        this.zzd = r4;
    }

    @NonNull
    @KeepForSdk
    public static final ApiMetadata fromComplianceOptions(@NonNull ComplianceOptions r3) {
        Builder r4 = newBuilder();
        r4.setComplianceOptions(r3);
        return r4.build();
    }

    @NonNull
    @KeepForSdk
    public static final ApiMetadata getEmptyInstance() {
        return zzb;
    }

    @NonNull
    @KeepForSdk
    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof ApiMetadata) == true) goto L5;
        return false;
    L5:
        ApiMetadata r5 = (ApiMetadata) r4;
        if (Objects.equal(this.zzc, r5.zzc) == true) goto L8;
    L13:
        return false;
    L8:
        if (this.zze != r5.zze) goto L13;
        if (this.zzd != r5.zzd) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zzc, Boolean.valueOf(this.zze), Boolean.valueOf(this.zzd)});
    }

    @NonNull
    @KeepForSdk
    public Builder toBuilder() {
        Builder r3 = newBuilder();
        r3.setComplianceOptions(this.zzc);
        r3.setCallbackSupportEnabled(this.zzd);
        r3.zza(this.zze);
        return r3;
    }

    @NonNull
    public final String toString() {
        String r3 = String.valueOf(this.zzc);
        StringBuilder r4 = new StringBuilder(r3.length() + 31);
        r4.append("ApiMetadata(complianceOptions=");
        r4.append(r3);
        r4.append(")");
        return r4.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        if (this.zze == false) goto L6;
        r5.setDataPosition(r5.dataPosition() - 4);
        r5.setDataSize(r5.dataSize() - 4);
        return;
    L6:
        r5.writeInt(-204102970);
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zzc, r6, false);
        SafeParcelWriter.writeBoolean(r5, 2, this.zzd);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    final /* synthetic */ void zza(boolean r3) {
        this.zze = r3;
    }
}
