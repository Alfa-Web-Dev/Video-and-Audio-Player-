package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final enum ProtocolVersion extends Enum<ProtocolVersion> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ProtocolVersion> CREATOR = null;

    @NonNull
    public static final ProtocolVersion UNKNOWN = null;

    @NonNull
    public static final ProtocolVersion V1 = null;

    @NonNull
    public static final ProtocolVersion V2 = null;
    private static final /* synthetic */ ProtocolVersion[] zza = null;
    private final String zzb;

    public static class UnsupportedProtocolException extends Exception {
        public UnsupportedProtocolException(@NonNull String r3) {
            super(String.format("Protocol version %s not supported", new Object[]{r3}));
        }
    }

    static {
        ProtocolVersion r3 = new ProtocolVersion("UNKNOWN", 0, "UNKNOWN");
        UNKNOWN = r3;
        ProtocolVersion r4 = new ProtocolVersion("V1", 1, "U2F_V1");
        V1 = r4;
        ProtocolVersion r5 = new ProtocolVersion("V2", 2, "U2F_V2");
        V2 = r5;
        zza = new ProtocolVersion[]{r3, r4, r5};
        CREATOR = new zzf();
    }

    private ProtocolVersion(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static ProtocolVersion fromBytes(@NonNull byte[] r3) throws UnsupportedProtocolException {
        return fromString(new String(r3, "UTF-8"));
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public static ProtocolVersion fromString(@NonNull String r5) throws UnsupportedProtocolException {
        if (r5 == null) goto L4;
        ProtocolVersion[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L12;
        ProtocolVersion r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L9;
        r6 = r6 + 1;
        goto L6
    L9:
        return r7;
    L12:
        throw new UnsupportedProtocolException(r5);
    L4:
        return UNKNOWN;
    }

    @NonNull
    public static ProtocolVersion valueOf(@NonNull String r3) {
        return (ProtocolVersion) Enum.valueOf(ProtocolVersion.class, r3);
    }

    @NonNull
    public static ProtocolVersion[] values() {
        return (ProtocolVersion[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isCompatible(@NonNull ProtocolVersion r3) {
        ProtocolVersion r4 = UNKNOWN;
        if (equals(r4) == false) goto L5;
        return true;
    L5:
        if (r3.equals(r4) == false) goto L8;
        return true;
    L8:
        return equals(r3);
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
