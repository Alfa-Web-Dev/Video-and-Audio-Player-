package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum PublicKeyCredentialType extends Enum<PublicKeyCredentialType> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialType> CREATOR = null;

    @NonNull
    public static final PublicKeyCredentialType PUBLIC_KEY = null;
    private static final /* synthetic */ PublicKeyCredentialType[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedPublicKeyCredTypeException extends Exception {
        public UnsupportedPublicKeyCredTypeException(@NonNull String r3) {
            super(r3);
        }
    }

    static {
        PublicKeyCredentialType r3 = new PublicKeyCredentialType("PUBLIC_KEY", 0, "public-key");
        PUBLIC_KEY = r3;
        zza = new PublicKeyCredentialType[]{r3};
        CREATOR = new zzaq();
    }

    private PublicKeyCredentialType(String r3, int r4, String r5) {
        super("PUBLIC_KEY", 0);
        this.zzb = "public-key";
    }

    @NonNull
    public static PublicKeyCredentialType fromString(@NonNull String r5) throws UnsupportedPublicKeyCredTypeException {
        PublicKeyCredentialType[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        PublicKeyCredentialType r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedPublicKeyCredTypeException(String.format("PublicKeyCredentialType %s not supported", new Object[]{r5}));
    }

    @NonNull
    public static PublicKeyCredentialType valueOf(@NonNull String r3) {
        return (PublicKeyCredentialType) Enum.valueOf(PublicKeyCredentialType.class, r3);
    }

    @NonNull
    public static PublicKeyCredentialType[] values() {
        return (PublicKeyCredentialType[]) zza.clone();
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
