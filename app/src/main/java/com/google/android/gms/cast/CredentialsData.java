package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CredentialsDataCreator")
public class CredentialsData extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<CredentialsData> CREATOR = null;

    @NonNull
    public static final String CREDENTIALS_TYPE_ANDROID = "android";

    @NonNull
    public static final String CREDENTIALS_TYPE_CLOUD = "cloud";

    @NonNull
    public static final String CREDENTIALS_TYPE_IOS = "ios";

    @NonNull
    public static final String CREDENTIALS_TYPE_WEB = "web";

    @Nullable
    @SafeParcelable.Field(getter = "getCredentials", id = 1)
    private final String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getCredentialsType", id = 2)
    private final String zzb;

    public static class Builder {
        private String zza;
        private String zzb;

        public Builder() {
            this.zzb = "android";
        }

        @NonNull
        public CredentialsData build() {
            return new CredentialsData(this.zza, this.zzb);
        }

        @NonNull
        public Builder setCredentials(@NonNull String r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setCredentialsType(@NonNull String r3) {
            this.zzb = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzas();
    }

    @SafeParcelable.Constructor
    @VisibleForTesting
    public CredentialsData(@Nullable @SafeParcelable.Param(id = 1) String r3, @Nullable @SafeParcelable.Param(id = 2) String r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Nullable
    @KeepForSdk
    public static CredentialsData fromJson(@Nullable JSONObject r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new CredentialsData(CastUtils.optStringOrNull(r3, "credentials"), CastUtils.optStringOrNull(r3, "credentialsType"));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CredentialsData) == true) goto L8;
        return false;
    L8:
        CredentialsData r6 = (CredentialsData) r5;
        if (Objects.equal(this.zza, r6.zza) == true) goto L11;
    L13:
        return false;
    L11:
        if (Objects.equal(this.zzb, r6.zzb) == false) goto L13;
        return true;
    }

    @Nullable
    public String getCredentials() {
        return this.zza;
    }

    @Nullable
    public String getCredentialsType() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, getCredentials(), false);
        SafeParcelWriter.writeString(r4, 2, getCredentialsType(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
