package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RegisteredKeyCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class RegisteredKey extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisteredKey> CREATOR = null;

    @SafeParcelable.Field(getter = "getChallengeValue", id = 3)
    String zza;

    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final KeyHandle zzb;

    @SafeParcelable.Field(getter = "getAppId", id = 4)
    private final String zzc;

    static {
        CREATOR = new zzj();
    }

    public RegisteredKey(@NonNull KeyHandle r3) {
        this(r3, null, null);
    }

    @NonNull
    public static RegisteredKey parseFromJson(@NonNull JSONObject r5) throws JSONException {
        String r3 = null;
        if (r5.has(ClientData.KEY_CHALLENGE) == false) goto L5;
        String r4 = r5.getString(ClientData.KEY_CHALLENGE);
    L6:
        KeyHandle r6 = KeyHandle.parseFromJson(r5);
        if (r5.has("appId") == false) goto L10;
        r3 = r5.getString("appId");
    L10:
        return new RegisteredKey(r6, r4, r3);
    L5:
        r4 = null;
        goto L6
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegisteredKey) == true) goto L8;
        return false;
    L8:
        RegisteredKey r6 = (RegisteredKey) r5;
        String r3 = this.zza;
        if (r3 != null) goto L15;
        if (r6.zza == null) goto L18;
        return false;
    L18:
        if (this.zzb.equals(r6.zzb) == true) goto L20;
        return false;
    L20:
        String r4 = this.zzc;
        if (r4 != null) goto L26;
        if (r6.zzc == null) goto L28;
        return false;
    L28:
        return true;
    L26:
        if (r4.equals(r6.zzc) == true) goto L28;
        return false;
    L15:
        if (r3.equals(r6.zza) == true) goto L18;
        return false;
    }

    @NonNull
    public String getAppId() {
        return this.zzc;
    }

    @NonNull
    public String getChallengeValue() {
        return this.zza;
    }

    @NonNull
    public KeyHandle getKeyHandle() {
        return this.zzb;
    }

    public int hashCode() {
        String r3 = this.zza;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = ((r5 + 31) * 31) + this.zzb.hashCode();
        String r7 = this.zzc;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return (r6 * 31) + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NonNull
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        String r4 = this.zza;     // Catch: JSONException -> L6
        if (r4 == null) goto L8;
        r3.put(ClientData.KEY_CHALLENGE, r4);     // Catch: JSONException -> L6
    L8:
        JSONObject r5 = this.zzb.zza();     // Catch: JSONException -> L6
        Iterator<String> r6 = r5.keys();     // Catch: JSONException -> L6
    L10:
        if (r6.hasNext() == false) goto L12;
        String r7 = r6.next();     // Catch: JSONException -> L6
        r3.put(r7, r5.get(r7));     // Catch: JSONException -> L6
        goto L10
    L12:
        String r8 = this.zzc;     // Catch: JSONException -> L6
        if (r8 == null) goto L15;
        r3.put("appId", r8);     // Catch: JSONException -> L6
    L15:
        return r3;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L5
        r3.put(SignResponseData.JSON_RESPONSE_DATA_KEY_HANDLE, Base64.encodeToString(this.zzb.getBytes(), 11));     // Catch: JSONException -> L5
        if (this.zzb.getProtocolVersion() == ProtocolVersion.UNKNOWN) goto L8;
        r3.put("version", this.zzb.getProtocolVersion().toString());     // Catch: JSONException -> L5
    L8:
        if (this.zzb.getTransports() == null) goto L10;
        r3.put("transports", this.zzb.getTransports().toString());     // Catch: JSONException -> L5
    L10:
        String r4 = this.zza;     // Catch: JSONException -> L5
        if (r4 == null) goto L13;
        r3.put(ClientData.KEY_CHALLENGE, r4);     // Catch: JSONException -> L5
    L13:
        String r5 = this.zzc;     // Catch: JSONException -> L5
        if (r5 == null) goto L16;
        r3.put("appId", r5);     // Catch: JSONException -> L5
    L16:
        return r3.toString();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getKeyHandle(), r6, false);
        SafeParcelWriter.writeString(r5, 3, getChallengeValue(), false);
        SafeParcelWriter.writeString(r5, 4, getAppId(), false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @SafeParcelable.Constructor
    public RegisteredKey(@NonNull @SafeParcelable.Param(id = 2) KeyHandle r3, @NonNull @SafeParcelable.Param(id = 3) String r4, @NonNull @SafeParcelable.Param(id = 4) String r5) {
        this.zzb = (KeyHandle) Preconditions.checkNotNull(r3);
        this.zza = r4;
        this.zzc = r5;
    }
}
