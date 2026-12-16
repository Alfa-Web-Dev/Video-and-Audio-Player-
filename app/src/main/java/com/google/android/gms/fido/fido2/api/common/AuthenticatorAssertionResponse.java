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
import com.google.android.gms.fido.u2f.api.common.SignResponseData;
import com.google.android.gms.internal.fido.zzbf;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AuthenticatorAssertionResponseCreator")
@SafeParcelable.Reserved({1})
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final byte[] zza;

    @NonNull
    @SafeParcelable.Field(getter = "getClientDataJSON", id = 3)
    private final byte[] zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getAuthenticatorData", id = 4)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getSignature", id = 5)
    private final byte[] zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getUserHandle", id = 6)
    private final byte[] zze;

    static {
        CREATOR = new zzj();
    }

    @SafeParcelable.Constructor
    AuthenticatorAssertionResponse(@NonNull @SafeParcelable.Param(id = 2) byte[] r3, @NonNull @SafeParcelable.Param(id = 3) byte[] r4, @NonNull @SafeParcelable.Param(id = 4) byte[] r5, @NonNull @SafeParcelable.Param(id = 5) byte[] r6, @Nullable @SafeParcelable.Param(id = 6) byte[] r7) {
        this.zza = (byte[]) Preconditions.checkNotNull(r3);
        this.zzb = (byte[]) Preconditions.checkNotNull(r4);
        this.zzc = (byte[]) Preconditions.checkNotNull(r5);
        this.zzd = (byte[]) Preconditions.checkNotNull(r6);
        this.zze = r7;
    }

    @NonNull
    public static AuthenticatorAssertionResponse deserializeFromBytes(@NonNull byte[] r3) {
        return (AuthenticatorAssertionResponse) SafeParcelableSerializer.deserializeFromBytes(r3, CREATOR);
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof AuthenticatorAssertionResponse) == true) goto L5;
        return false;
    L5:
        AuthenticatorAssertionResponse r5 = (AuthenticatorAssertionResponse) r4;
        if (Arrays.equals(this.zza, r5.zza) == true) goto L8;
    L17:
        return false;
    L8:
        if (Arrays.equals(this.zzb, r5.zzb) == false) goto L17;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L17;
        if (Arrays.equals(this.zzd, r5.zzd) == false) goto L17;
        if (Arrays.equals(this.zze, r5.zze) == false) goto L17;
        return true;
    }

    @NonNull
    public byte[] getAuthenticatorData() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] getClientDataJSON() {
        return this.zzb;
    }

    @NonNull
    @Deprecated
    public byte[] getKeyHandle() {
        return this.zza;
    }

    @NonNull
    public byte[] getSignature() {
        return this.zzd;
    }

    @Nullable
    public byte[] getUserHandle() {
        return this.zze;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), Integer.valueOf(Arrays.hashCode(this.zzb)), Integer.valueOf(Arrays.hashCode(this.zzc)), Integer.valueOf(Arrays.hashCode(this.zzd)), Integer.valueOf(Arrays.hashCode(this.zze))});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @NonNull
    public String toString() {
        com.google.android.gms.internal.fido.zzaj r3 = com.google.android.gms.internal.fido.zzak.zza(this);
        zzbf r4 = zzbf.zzd();
        byte[] r5 = this.zza;
        r3.zzb(SignResponseData.JSON_RESPONSE_DATA_KEY_HANDLE, r4.zze(r5, 0, r5.length));
        zzbf r6 = zzbf.zzd();
        byte[] r7 = this.zzb;
        r3.zzb("clientDataJSON", r6.zze(r7, 0, r7.length));
        zzbf r8 = zzbf.zzd();
        byte[] r9 = this.zzc;
        r3.zzb("authenticatorData", r8.zze(r9, 0, r9.length));
        zzbf r10 = zzbf.zzd();
        byte[] r11 = this.zzd;
        r3.zzb(InAppPurchaseMetaData.KEY_SIGNATURE, r10.zze(r11, 0, r11.length));
        byte[] r12 = this.zze;
        if (r12 == null) goto L6;
        int r13 = r12.length;
        r3.zzb("userHandle", zzbf.zzd().zze(r12, 0, r13));
    L6:
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArray(r4, 2, getKeyHandle(), false);
        SafeParcelWriter.writeByteArray(r4, 3, getClientDataJSON(), false);
        SafeParcelWriter.writeByteArray(r4, 4, getAuthenticatorData(), false);
        SafeParcelWriter.writeByteArray(r4, 5, getSignature(), false);
        SafeParcelWriter.writeByteArray(r4, 6, getUserHandle(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
