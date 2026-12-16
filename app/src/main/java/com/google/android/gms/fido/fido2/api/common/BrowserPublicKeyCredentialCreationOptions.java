package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "BrowserPublicKeyCredentialCreationOptionsCreator")
@SafeParcelable.Reserved({1})
public class BrowserPublicKeyCredentialCreationOptions extends BrowserRequestOptions {

    @NonNull
    public static final Parcelable.Creator<BrowserPublicKeyCredentialCreationOptions> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getPublicKeyCredentialCreationOptions", id = 2)
    private final PublicKeyCredentialCreationOptions zza;

    @NonNull
    @SafeParcelable.Field(getter = "getOrigin", id = 3)
    private final Uri zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getClientDataHash", id = 4)
    private final byte[] zzc;

    public static final class Builder {
        private PublicKeyCredentialCreationOptions zza;
        private Uri zzb;
        private byte[] zzc;

        public Builder() {
        }

        @NonNull
        public BrowserPublicKeyCredentialCreationOptions build() {
            return new BrowserPublicKeyCredentialCreationOptions(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setClientDataHash(@NonNull byte[] r3) {
            BrowserPublicKeyCredentialCreationOptions.zzb(r3);
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setOrigin(@NonNull Uri r3) {
            BrowserPublicKeyCredentialCreationOptions.zza(r3);
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setPublicKeyCredentialCreationOptions(@NonNull PublicKeyCredentialCreationOptions r3) {
            this.zza = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzn();
    }

    @SafeParcelable.Constructor
    BrowserPublicKeyCredentialCreationOptions(@NonNull @SafeParcelable.Param(id = 2) PublicKeyCredentialCreationOptions r3, @NonNull @SafeParcelable.Param(id = 3) Uri r4, @Nullable @SafeParcelable.Param(id = 4) byte[] r5) {
        this.zza = (PublicKeyCredentialCreationOptions) Preconditions.checkNotNull(r3);
        zzc(r4);
        this.zzb = r4;
        zzd(r5);
        this.zzc = r5;
    }

    @NonNull
    public static BrowserPublicKeyCredentialCreationOptions deserializeFromBytes(@NonNull byte[] r3) {
        return (BrowserPublicKeyCredentialCreationOptions) SafeParcelableSerializer.deserializeFromBytes(r3, CREATOR);
    }

    static /* bridge */ /* synthetic */ Uri zza(Uri r3) {
        zzc(r3);
        return r3;
    }

    static /* bridge */ /* synthetic */ byte[] zzb(byte[] r3) {
        zzd(r3);
        return r3;
    }

    private static Uri zzc(Uri r4) {
        Preconditions.checkNotNull(r4);
        boolean r3 = false;
        if (r4.getScheme() == null) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.checkArgument(r5, "origin scheme must be non-empty");
        if (r4.getAuthority() == null) goto L9;
        r3 = true;
    L9:
        Preconditions.checkArgument(r3, "origin authority must be non-empty");
        return r4;
    L5:
        r5 = false;
        goto L6
    }

    private static byte[] zzd(byte[] r3) {
        boolean r4 = true;
        if (r3 != null) goto L5;
    L8:
        Preconditions.checkArgument(r4, "clientDataHash must be 32 bytes long");
        return r3;
    L5:
        if (r3.length == 32) goto L8;
        r4 = false;
        goto L8
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof BrowserPublicKeyCredentialCreationOptions) == true) goto L5;
        return false;
    L5:
        BrowserPublicKeyCredentialCreationOptions r5 = (BrowserPublicKeyCredentialCreationOptions) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public AuthenticationExtensions getAuthenticationExtensions() {
        return this.zza.getAuthenticationExtensions();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] getChallenge() {
        return this.zza.getChallenge();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.BrowserRequestOptions
    @Nullable
    public byte[] getClientDataHash() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.BrowserRequestOptions
    @NonNull
    public Uri getOrigin() {
        return this.zzb;
    }

    @NonNull
    public PublicKeyCredentialCreationOptions getPublicKeyCredentialCreationOptions() {
        return this.zza;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Integer getRequestId() {
        return this.zza.getRequestId();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Double getTimeoutSeconds() {
        return this.zza.getTimeoutSeconds();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public TokenBinding getTokenBinding() {
        return this.zza.getTokenBinding();
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getPublicKeyCredentialCreationOptions(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, getOrigin(), r6, false);
        SafeParcelWriter.writeByteArray(r5, 4, getClientDataHash(), false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
