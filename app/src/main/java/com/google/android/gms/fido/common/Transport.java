package com.google.android.gms.fido.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final enum Transport extends Enum<Transport> implements ReflectedParcelable {

    @NonNull
    public static final Transport BLUETOOTH_CLASSIC = null;

    @NonNull
    public static final Transport BLUETOOTH_LOW_ENERGY = null;

    @NonNull
    public static final Parcelable.Creator<Transport> CREATOR = null;

    @NonNull
    public static final Transport HYBRID = null;

    @NonNull
    public static final Transport INTERNAL = null;

    @NonNull
    public static final Transport NFC = null;

    @NonNull
    public static final Transport USB = null;
    private static final /* synthetic */ Transport[] zza = null;
    private final String zzb;

    public static class UnsupportedTransportException extends Exception {
        public UnsupportedTransportException(@NonNull String r3) {
            super(r3);
        }
    }

    static {
        Transport r3 = new Transport("BLUETOOTH_CLASSIC", 0, "bt");
        BLUETOOTH_CLASSIC = r3;
        Transport r4 = new Transport("BLUETOOTH_LOW_ENERGY", 1, "ble");
        BLUETOOTH_LOW_ENERGY = r4;
        Transport r5 = new Transport("NFC", 2, "nfc");
        NFC = r5;
        Transport r6 = new Transport("USB", 3, "usb");
        USB = r6;
        Transport r7 = new Transport("INTERNAL", 4, "internal");
        INTERNAL = r7;
        Transport r8 = new Transport("HYBRID", 5, "cable");
        HYBRID = r8;
        zza = new Transport[]{r3, r4, r5, r6, r7, r8};
        CREATOR = new zza();
    }

    private Transport(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static Transport fromString(@NonNull String r5) throws UnsupportedTransportException {
        Transport[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        Transport r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        if (r5.equals("hybrid") == false) goto L13;
        return HYBRID;
    L13:
        throw new UnsupportedTransportException(String.format("Transport %s not supported", new Object[]{r5}));
    }

    @NonNull
    public static List<Transport> parseTransports(@NonNull JSONArray r4) throws JSONException {
        if (r4 != null) goto L5;
        return null;
    L5:
        HashSet r3 = new HashSet(r4.length());
        int r5 = 0;
    L7:
        if (r5 >= r4.length()) goto L17;
        String r6 = r4.getString(r5);
        if (r6 == null) goto L15;
        if (r6.isEmpty() == true) goto L15;
        r3.add(fromString(r6));     // Catch: UnsupportedTransportException -> L14
    L14:
        Log.w("Transport", "Ignoring unrecognized transport ".concat(r6));
    L15:
        r5 = r5 + 1;
        goto L7
    L17:
        return new ArrayList(r3);
    }

    @NonNull
    public static Transport valueOf(@NonNull String r3) {
        return (Transport) Enum.valueOf(Transport.class, r3);
    }

    @NonNull
    public static Transport[] values() {
        return (Transport[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeString(this.zzb);
    }
}
