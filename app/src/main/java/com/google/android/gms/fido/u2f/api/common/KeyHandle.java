package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.fido.common.Transport;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "KeyHandleCreator")
@Deprecated
public class KeyHandle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<KeyHandle> CREATOR = null;

    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getBytes", id = 2)
    private final byte[] zzb;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 3, type = "java.lang.String")
    private final ProtocolVersion zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getTransports", id = 4)
    private final List zzd;

    static {
        CREATOR = new zze();
    }

    @SafeParcelable.Constructor
    KeyHandle(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) byte[] r4, @SafeParcelable.Param(id = 3) String r5, @Nullable @SafeParcelable.Param(id = 4) List r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = ProtocolVersion.fromString(r5);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L6
        this.zzd = r6;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @NonNull
    public static KeyHandle parseFromJson(@NonNull JSONObject r5) throws JSONException {
        List<Transport> r3 = null;
        if (r5.has("version") == false) goto L5;
        String r4 = r5.getString("version");
    L21:
        ProtocolVersion r6 = ProtocolVersion.fromString(r4);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L18
        byte[] r7 = Base64.decode(r5.getString(SignResponseData.JSON_RESPONSE_DATA_KEY_HANDLE), 8);     // Catch: IllegalArgumentException -> L15
        if (r5.has("transports") == false) goto L14;
        r3 = Transport.parseTransports(r5.getJSONArray("transports"));
    L14:
        return new KeyHandle(r7, r6, r3);
    L15:
        e = move-exception;
        throw new JSONException(e.toString());
    L18:
        e = move-exception;
        throw new JSONException(e.toString());
    L5:
        r4 = null;
        goto L21
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof KeyHandle) == true) goto L8;
        return false;
    L8:
        KeyHandle r6 = (KeyHandle) r5;
        if (Arrays.equals(this.zzb, r6.zzb) == true) goto L12;
        return false;
    L12:
        if (this.zzc.equals(r6.zzc) == true) goto L14;
        return false;
    L14:
        List r3 = this.zzd;
        if (r3 == null) goto L17;
    L20:
        if (r3 == null) goto L29;
        List r4 = r6.zzd;
        if (r4 == null) goto L29;
        if (r3.containsAll(r4) == false) goto L29;
        if (r6.zzd.containsAll(this.zzd) == false) goto L29;
        return true;
    L29:
        return false;
    L17:
        if (r6.zzd != null) goto L20;
        return true;
    }

    @NonNull
    public byte[] getBytes() {
        return this.zzb;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzc;
    }

    @NonNull
    public List<Transport> getTransports() {
        return this.zzd;
    }

    public int getVersionCode() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zzb)), this.zzc, this.zzd});
    }

    @NonNull
    public JSONObject toJson() {
        return zza();
    }

    @NonNull
    public String toString() {
        List r3 = this.zzd;
        if (r3 != null) goto L5;
        String r4 = "null";
    L7:
        return String.format("{keyHandle: %s, version: %s, transports: %s}", new Object[]{Base64Utils.encode(this.zzb), this.zzc, r4});
    L5:
        r4 = r3.toString();
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, getVersionCode());
        SafeParcelWriter.writeByteArray(r4, 2, getBytes(), false);
        SafeParcelWriter.writeString(r4, 3, this.zzc.toString(), false);
        SafeParcelWriter.writeTypedList(r4, 4, getTransports(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        byte[] r4 = this.zzb;     // Catch: JSONException -> L6
        if (r4 == null) goto L8;
        r3.put(SignResponseData.JSON_RESPONSE_DATA_KEY_HANDLE, Base64.encodeToString(r4, 11));     // Catch: JSONException -> L6
    L8:
        ProtocolVersion r5 = this.zzc;     // Catch: JSONException -> L6
        if (r5 == null) goto L12;
        r3.put("version", r5.toString());     // Catch: JSONException -> L6
    L12:
        if (this.zzd == null) goto L18;
        JSONArray r6 = new JSONArray();     // Catch: JSONException -> L6
        Iterator r7 = this.zzd.iterator();     // Catch: JSONException -> L6
    L15:
        if (r7.hasNext() == false) goto L17;
        r6.put(((Transport) r7.next()).toString());     // Catch: JSONException -> L6
        goto L15
    L17:
        r3.put("transports", r6);     // Catch: JSONException -> L6
    L18:
        return r3;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public KeyHandle(@NonNull byte[] r3, @NonNull ProtocolVersion r4, @Nullable List<Transport> r5) {
        this.zza = 1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }
}
