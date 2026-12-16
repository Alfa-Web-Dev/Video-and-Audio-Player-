package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import com.google.android.gms.internal.fido.zzbf;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "SignResponseDataCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class SignResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<SignResponseData> CREATOR = null;

    @NonNull
    @VisibleForTesting
    public static final String JSON_RESPONSE_DATA_CLIENT_DATA = "clientData";

    @NonNull
    @VisibleForTesting
    public static final String JSON_RESPONSE_DATA_KEY_HANDLE = "keyHandle";

    @NonNull
    @VisibleForTesting
    public static final String JSON_RESPONSE_DATA_SIGNATURE_DATA = "signatureData";

    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final byte[] zza;

    @SafeParcelable.Field(getter = "getClientDataString", id = 3)
    private final String zzb;

    @SafeParcelable.Field(getter = "getSignatureData", id = 4)
    private final byte[] zzc;

    @SafeParcelable.Field(getter = "getApplication", id = 5)
    private final byte[] zzd;

    static {
        CREATOR = new zzl();
    }

    @Deprecated
    public SignResponseData(@NonNull byte[] r3, @NonNull String r4, @NonNull byte[] r5) {
        this(r3, r4, r5, new byte[0]);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof SignResponseData) == true) goto L5;
        return false;
    L5:
        SignResponseData r5 = (SignResponseData) r4;
        if (Arrays.equals(this.zza, r5.zza) == true) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L15;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L15;
        if (Arrays.equals(this.zzd, r5.zzd) == false) goto L15;
        return true;
    }

    @NonNull
    public String getClientDataString() {
        return this.zzb;
    }

    @NonNull
    public byte[] getKeyHandle() {
        return this.zza;
    }

    @NonNull
    public byte[] getSignatureData() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)), Integer.valueOf(Arrays.hashCode(this.zzd))});
    }

    @Override // com.google.android.gms.fido.u2f.api.common.ResponseData
    @NonNull
    public JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L4
        r3.put(JSON_RESPONSE_DATA_KEY_HANDLE, Base64.encodeToString(this.zza, 11));     // Catch: JSONException -> L4
        r3.put(JSON_RESPONSE_DATA_CLIENT_DATA, Base64.encodeToString(this.zzb.getBytes(), 11));     // Catch: JSONException -> L4
        r3.put(JSON_RESPONSE_DATA_SIGNATURE_DATA, Base64.encodeToString(this.zzc, 11));     // Catch: JSONException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        zzaj r3 = zzak.zza(this);
        zzbf r4 = zzbf.zzd();
        byte[] r5 = this.zza;
        r3.zzb(JSON_RESPONSE_DATA_KEY_HANDLE, r4.zze(r5, 0, r5.length));
        r3.zzb("clientDataString", this.zzb);
        zzbf r6 = zzbf.zzd();
        byte[] r7 = this.zzc;
        r3.zzb(JSON_RESPONSE_DATA_SIGNATURE_DATA, r6.zze(r7, 0, r7.length));
        zzbf r8 = zzbf.zzd();
        byte[] r9 = this.zzd;
        r3.zzb("application", r8.zze(r9, 0, r9.length));
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArray(r4, 2, getKeyHandle(), false);
        SafeParcelWriter.writeString(r4, 3, getClientDataString(), false);
        SafeParcelWriter.writeByteArray(r4, 4, getSignatureData(), false);
        SafeParcelWriter.writeByteArray(r4, 5, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @SafeParcelable.Constructor
    public SignResponseData(@NonNull @SafeParcelable.Param(id = 2) byte[] r3, @NonNull @SafeParcelable.Param(id = 3) String r4, @NonNull @SafeParcelable.Param(id = 4) byte[] r5, @NonNull @SafeParcelable.Param(id = 5) byte[] r6) {
        this.zza = (byte[]) Preconditions.checkNotNull(r3);
        this.zzb = (String) Preconditions.checkNotNull(r4);
        this.zzc = (byte[]) Preconditions.checkNotNull(r5);
        this.zzd = (byte[]) Preconditions.checkNotNull(r6);
    }
}
