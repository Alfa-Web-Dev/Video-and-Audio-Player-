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
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import com.google.android.gms.internal.fido.zzbf;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RegisterResponseDataCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class RegisterResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = null;

    @SafeParcelable.Field(getter = "getRegisterData", id = 2)
    private final byte[] zza;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 3, type = "java.lang.String")
    private final ProtocolVersion zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getClientDataString", id = 4)
    private final String zzc;

    static {
        CREATOR = new zzi();
    }

    public RegisterResponseData(@NonNull byte[] r3) {
        this.zza = (byte[]) Preconditions.checkNotNull(r3);
        this.zzb = ProtocolVersion.V1;
        this.zzc = null;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof RegisterResponseData) == true) goto L5;
        return false;
    L5:
        RegisterResponseData r5 = (RegisterResponseData) r4;
        if (Objects.equal(this.zzb, r5.zzb) == true) goto L8;
    L13:
        return false;
    L8:
        if (Arrays.equals(this.zza, r5.zza) == false) goto L13;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L13;
        return true;
    }

    @NonNull
    public String getClientDataString() {
        return this.zzc;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzb;
    }

    @NonNull
    public byte[] getRegisterData() {
        return this.zza;
    }

    public int getVersionCode() {
        ProtocolVersion r3 = ProtocolVersion.UNKNOWN;
        int r4 = this.zzb.ordinal();
        int r5 = 1;
        if (r4 == 1) goto L8;
        r5 = 2;
        if (r4 == 2) goto L8;
        return -1;
    L8:
        return r5;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb, Integer.valueOf(Arrays.hashCode(this.zza)), this.zzc});
    }

    @Override // com.google.android.gms.fido.u2f.api.common.ResponseData
    @NonNull
    public JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L6
        r3.put("registrationData", Base64.encodeToString(this.zza, 11));     // Catch: JSONException -> L6
        r3.put("version", this.zzb.toString());     // Catch: JSONException -> L6
        String r4 = this.zzc;     // Catch: JSONException -> L6
        if (r4 == null) goto L8;
        r3.put(SignResponseData.JSON_RESPONSE_DATA_CLIENT_DATA, Base64.encodeToString(r4.getBytes(), 11));     // Catch: JSONException -> L6
        return r3;
    L8:
        return r3;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        zzaj r3 = zzak.zza(this);
        r3.zzb("protocolVersion", this.zzb);
        zzbf r4 = zzbf.zzd();
        byte[] r5 = this.zza;
        r3.zzb("registerData", r4.zze(r5, 0, r5.length));
        String r6 = this.zzc;
        if (r6 == null) goto L6;
        r3.zzb("clientDataString", r6);
    L6:
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArray(r4, 2, getRegisterData(), false);
        SafeParcelWriter.writeString(r4, 3, this.zzb.toString(), false);
        SafeParcelWriter.writeString(r4, 4, getClientDataString(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public RegisterResponseData(@NonNull byte[] r3, @NonNull ProtocolVersion r4, @Nullable String r5) {
        this.zza = (byte[]) Preconditions.checkNotNull(r3);
        this.zzb = (ProtocolVersion) Preconditions.checkNotNull(r4);
        boolean r6 = false;
        if (r4 == ProtocolVersion.UNKNOWN) goto L5;
        boolean r7 = true;
    L6:
        Preconditions.checkArgument(r7);
        if (r4 != ProtocolVersion.V1) goto L12;
        if (r5 != null) goto L10;
        r6 = true;
    L10:
        Preconditions.checkArgument(r6);
        this.zzc = null;
        return;
    L12:
        this.zzc = (String) Preconditions.checkNotNull(r5);
        return;
    L5:
        r7 = false;
        goto L6
    }

    @SafeParcelable.Constructor
    RegisterResponseData(@SafeParcelable.Param(id = 2) byte[] r3, @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) String r5) {
        this.zza = r3;
        this.zzb = ProtocolVersion.fromString(r4);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L6
        this.zzc = r5;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
