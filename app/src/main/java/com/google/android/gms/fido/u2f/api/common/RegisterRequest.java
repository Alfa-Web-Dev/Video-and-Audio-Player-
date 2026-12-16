package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RegisterRequestCreator")
@Deprecated
public class RegisterRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisterRequest> CREATOR = null;
    public static final int U2F_V1_CHALLENGE_BYTE_LENGTH = 65;

    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 2, type = "java.lang.String")
    private final ProtocolVersion zzb;

    @SafeParcelable.Field(getter = "getChallengeValue", id = 3)
    private final byte[] zzc;

    @SafeParcelable.Field(getter = "getAppId", id = 4)
    private final String zzd;

    static {
        CREATOR = new zzg();
    }

    @SafeParcelable.Constructor
    RegisterRequest(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) byte[] r5, @SafeParcelable.Param(id = 4) String r6) {
        this.zza = r3;
        this.zzb = ProtocolVersion.fromString(r4);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L6
        this.zzc = r5;
        this.zzd = r6;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @NonNull
    public static RegisterRequest parseFromJson(@NonNull JSONObject r5) throws JSONException {
        String r3 = null;
        if (r5.has("version") == false) goto L5;
        String r4 = r5.getString("version");
    L25:
        ProtocolVersion r6 = ProtocolVersion.fromString(r4);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L20
        byte[] r7 = Base64.decode(r5.getString(ClientData.KEY_CHALLENGE), 8);     // Catch: IllegalArgumentException -> L17
        if (r5.has("appId") == false) goto L23;
        r3 = r5.getString("appId");
    L23:
        return new RegisterRequest(r6, r7, r3);
    L14:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L17:
        e = move-exception;
        throw new JSONException(e.toString());
    L20:
        e = move-exception;
        throw new JSONException(e.toString());
    L5:
        r4 = null;
        goto L25
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegisterRequest) == true) goto L8;
        return false;
    L8:
        RegisterRequest r6 = (RegisterRequest) r5;
        if (Arrays.equals(this.zzc, r6.zzc) == true) goto L12;
        return false;
    L12:
        if (this.zzb == r6.zzb) goto L14;
        return false;
    L14:
        String r3 = this.zzd;
        if (r3 != null) goto L20;
        if (r6.zzd == null) goto L22;
        return false;
    L22:
        return true;
    L20:
        if (r3.equals(r6.zzd) == true) goto L22;
        return false;
    }

    @NonNull
    public String getAppId() {
        return this.zzd;
    }

    @NonNull
    public byte[] getChallengeValue() {
        return this.zzc;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzb;
    }

    public int getVersionCode() {
        return this.zza;
    }

    public int hashCode() {
        int r3 = Arrays.hashCode(this.zzc) + 31;
        int r4 = r3 * 31;
        int r5 = r4 + this.zzb.hashCode();
        String r6 = this.zzd;
        if (r6 != null) goto L5;
        int r7 = 0;
    L7:
        return (r5 * 31) + r7;
    L5:
        r7 = r6.hashCode();
        goto L7
    }

    @NonNull
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        r3.put("version", this.zzb.toString());     // Catch: JSONException -> L7
        r3.put(ClientData.KEY_CHALLENGE, Base64.encodeToString(this.zzc, 11));     // Catch: JSONException -> L7
        String r4 = this.zzd;     // Catch: JSONException -> L7
        if (r4 == null) goto L9;
        r3.put("appId", r4);     // Catch: JSONException -> L7
        return r3;
    L9:
        return r3;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, getVersionCode());
        SafeParcelWriter.writeString(r4, 2, this.zzb.toString(), false);
        SafeParcelWriter.writeByteArray(r4, 3, getChallengeValue(), false);
        SafeParcelWriter.writeString(r4, 4, getAppId(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public RegisterRequest(@NonNull ProtocolVersion r3, @NonNull byte[] r4, @NonNull String r5) {
        boolean r6 = true;
        this.zza = 1;
        this.zzb = (ProtocolVersion) Preconditions.checkNotNull(r3);
        this.zzc = (byte[]) Preconditions.checkNotNull(r4);
        if (r3 == ProtocolVersion.V1) goto L5;
    L9:
        this.zzd = r5;
        return;
    L5:
        if (r4.length == 65) goto L8;
        r6 = false;
    L8:
        Preconditions.checkArgument(r6, "invalid challengeValue length for V1");
        goto L9
    }
}
