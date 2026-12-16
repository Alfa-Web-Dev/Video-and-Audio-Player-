package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "PublicKeyCredentialCreationOptionsCreator")
@SafeParcelable.Reserved({1})
public class PublicKeyCredentialCreationOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getRp", id = 2)
    private final PublicKeyCredentialRpEntity zza;

    @NonNull
    @SafeParcelable.Field(getter = "getUser", id = 3)
    private final PublicKeyCredentialUserEntity zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getChallenge", id = 4)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getParameters", id = 5)
    private final List zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getTimeoutSeconds", id = 6)
    private final Double zze;

    @Nullable
    @SafeParcelable.Field(getter = "getExcludeList", id = 7)
    private final List zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getAuthenticatorSelection", id = 8)
    private final AuthenticatorSelectionCriteria zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getRequestId", id = 9)
    private final Integer zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getTokenBinding", id = 10)
    private final TokenBinding zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getAttestationConveyancePreferenceAsString", id = 11, type = "java.lang.String")
    private final AttestationConveyancePreference zzj;

    @Nullable
    @SafeParcelable.Field(getter = "getAuthenticationExtensions", id = 12)
    private final AuthenticationExtensions zzk;

    public static final class Builder {
        private PublicKeyCredentialRpEntity zza;
        private PublicKeyCredentialUserEntity zzb;
        private byte[] zzc;
        private List zzd;
        private Double zze;
        private List zzf;
        private AuthenticatorSelectionCriteria zzg;
        private Integer zzh;
        private TokenBinding zzi;
        private AttestationConveyancePreference zzj;
        private AuthenticationExtensions zzk;

        public Builder() {
        }

        @NonNull
        public PublicKeyCredentialCreationOptions build() {
            PublicKeyCredentialRpEntity r3 = this.zza;
            PublicKeyCredentialUserEntity r4 = this.zzb;
            byte[] r5 = this.zzc;
            List r6 = this.zzd;
            Double r7 = this.zze;
            List r8 = this.zzf;
            AuthenticatorSelectionCriteria r9 = this.zzg;
            Integer r10 = this.zzh;
            TokenBinding r11 = this.zzi;
            AttestationConveyancePreference r12 = this.zzj;
            if (r12 != null) goto L5;
            String r13 = null;
        L7:
            return new PublicKeyCredentialCreationOptions(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, this.zzk);
        L5:
            r13 = r12.toString();
            goto L7
        }

        @NonNull
        public Builder setAttestationConveyancePreference(@Nullable AttestationConveyancePreference r3) {
            this.zzj = r3;
            return this;
        }

        @NonNull
        public Builder setAuthenticationExtensions(@Nullable AuthenticationExtensions r3) {
            this.zzk = r3;
            return this;
        }

        @NonNull
        public Builder setAuthenticatorSelection(@Nullable AuthenticatorSelectionCriteria r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setChallenge(@NonNull byte[] r3) {
            this.zzc = (byte[]) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public Builder setExcludeList(@Nullable List<PublicKeyCredentialDescriptor> r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setParameters(@NonNull List<PublicKeyCredentialParameters> r3) {
            this.zzd = (List) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public Builder setRequestId(@Nullable Integer r3) {
            this.zzh = r3;
            return this;
        }

        @NonNull
        public Builder setRp(@NonNull PublicKeyCredentialRpEntity r3) {
            this.zza = (PublicKeyCredentialRpEntity) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public Builder setTimeoutSeconds(@Nullable Double r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setTokenBinding(@Nullable TokenBinding r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setUser(@NonNull PublicKeyCredentialUserEntity r3) {
            this.zzb = (PublicKeyCredentialUserEntity) Preconditions.checkNotNull(r3);
            return this;
        }
    }

    static {
        CREATOR = new zzak();
    }

    @SafeParcelable.Constructor
    PublicKeyCredentialCreationOptions(@NonNull @SafeParcelable.Param(id = 2) PublicKeyCredentialRpEntity r3, @NonNull @SafeParcelable.Param(id = 3) PublicKeyCredentialUserEntity r4, @NonNull @SafeParcelable.Param(id = 4) byte[] r5, @NonNull @SafeParcelable.Param(id = 5) List r6, @Nullable @SafeParcelable.Param(id = 6) Double r7, @Nullable @SafeParcelable.Param(id = 7) List r8, @Nullable @SafeParcelable.Param(id = 8) AuthenticatorSelectionCriteria r9, @Nullable @SafeParcelable.Param(id = 9) Integer r10, @Nullable @SafeParcelable.Param(id = 10) TokenBinding r11, @Nullable @SafeParcelable.Param(id = 11) String r12, @Nullable @SafeParcelable.Param(id = 12) AuthenticationExtensions r13) {
        this.zza = (PublicKeyCredentialRpEntity) Preconditions.checkNotNull(r3);
        this.zzb = (PublicKeyCredentialUserEntity) Preconditions.checkNotNull(r4);
        this.zzc = (byte[]) Preconditions.checkNotNull(r5);
        this.zzd = (List) Preconditions.checkNotNull(r6);
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        if (r12 != null) goto L12;
        this.zzj = null;
    L10:
        this.zzk = r13;
        return;
    L12:
        this.zzj = AttestationConveyancePreference.fromString(r12);     // Catch: AttestationConveyancePreference.UnsupportedAttestationConveyancePreferenceException -> L6
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @NonNull
    public static PublicKeyCredentialCreationOptions deserializeFromBytes(@NonNull byte[] r3) {
        return (PublicKeyCredentialCreationOptions) SafeParcelableSerializer.deserializeFromBytes(r3, CREATOR);
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof PublicKeyCredentialCreationOptions) == true) goto L5;
        return false;
    L5:
        PublicKeyCredentialCreationOptions r5 = (PublicKeyCredentialCreationOptions) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L40:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L40;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L40;
        if (Objects.equal(this.zze, r5.zze) == false) goto L40;
        if (this.zzd.containsAll(r5.zzd) == false) goto L40;
        if (r5.zzd.containsAll(this.zzd) == false) goto L40;
        List r3 = this.zzf;
        if (r3 == null) goto L20;
    L21:
        if (r3 == null) goto L40;
        List r6 = r5.zzf;
        if (r6 == null) goto L40;
        if (r3.containsAll(r6) == false) goto L40;
        if (r5.zzf.containsAll(this.zzf) == false) goto L40;
    L29:
        if (Objects.equal(this.zzg, r5.zzg) == false) goto L40;
        if (Objects.equal(this.zzh, r5.zzh) == false) goto L40;
        if (Objects.equal(this.zzi, r5.zzi) == false) goto L40;
        if (Objects.equal(this.zzj, r5.zzj) == false) goto L40;
        if (Objects.equal(this.zzk, r5.zzk) == false) goto L40;
        return true;
    L20:
        if (r5.zzf == null) goto L29;
        goto L21
    }

    @Nullable
    public AttestationConveyancePreference getAttestationConveyancePreference() {
        return this.zzj;
    }

    @Nullable
    public String getAttestationConveyancePreferenceAsString() {
        AttestationConveyancePreference r3 = this.zzj;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.toString();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public AuthenticationExtensions getAuthenticationExtensions() {
        return this.zzk;
    }

    @Nullable
    public AuthenticatorSelectionCriteria getAuthenticatorSelection() {
        return this.zzg;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] getChallenge() {
        return this.zzc;
    }

    @Nullable
    public List<PublicKeyCredentialDescriptor> getExcludeList() {
        return this.zzf;
    }

    @NonNull
    public List<PublicKeyCredentialParameters> getParameters() {
        return this.zzd;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Integer getRequestId() {
        return this.zzh;
    }

    @NonNull
    public PublicKeyCredentialRpEntity getRp() {
        return this.zza;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Double getTimeoutSeconds() {
        return this.zze;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public TokenBinding getTokenBinding() {
        return this.zzi;
    }

    @NonNull
    public PublicKeyCredentialUserEntity getUser() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)), this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getRp(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, getUser(), r6, false);
        SafeParcelWriter.writeByteArray(r5, 4, getChallenge(), false);
        SafeParcelWriter.writeTypedList(r5, 5, getParameters(), false);
        SafeParcelWriter.writeDoubleObject(r5, 6, getTimeoutSeconds(), false);
        SafeParcelWriter.writeTypedList(r5, 7, getExcludeList(), false);
        SafeParcelWriter.writeParcelable(r5, 8, getAuthenticatorSelection(), r6, false);
        SafeParcelWriter.writeIntegerObject(r5, 9, getRequestId(), false);
        SafeParcelWriter.writeParcelable(r5, 10, getTokenBinding(), r6, false);
        SafeParcelWriter.writeString(r5, 11, getAttestationConveyancePreferenceAsString(), false);
        SafeParcelWriter.writeParcelable(r5, 12, getAuthenticationExtensions(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
