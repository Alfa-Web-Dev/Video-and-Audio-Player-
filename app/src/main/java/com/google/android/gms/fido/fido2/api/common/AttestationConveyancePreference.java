package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes3.dex */
public final enum AttestationConveyancePreference extends Enum<AttestationConveyancePreference> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<AttestationConveyancePreference> CREATOR = null;

    @NonNull
    public static final AttestationConveyancePreference DIRECT = null;

    @NonNull
    public static final AttestationConveyancePreference INDIRECT = null;

    @NonNull
    public static final AttestationConveyancePreference NONE = null;
    private static final /* synthetic */ AttestationConveyancePreference[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedAttestationConveyancePreferenceException extends Exception {
        public UnsupportedAttestationConveyancePreferenceException(@NonNull String r3) {
            super(String.format("Attestation conveyance preference %s not supported", new Object[]{r3}));
        }
    }

    static {
        AttestationConveyancePreference r3 = new AttestationConveyancePreference(ListAdTypeShortCode.NONE, 0, "none");
        NONE = r3;
        AttestationConveyancePreference r4 = new AttestationConveyancePreference("INDIRECT", 1, DevicePublicKeyStringDef.INDIRECT);
        INDIRECT = r4;
        AttestationConveyancePreference r5 = new AttestationConveyancePreference("DIRECT", 2, DevicePublicKeyStringDef.DIRECT);
        DIRECT = r5;
        zza = new AttestationConveyancePreference[]{r3, r4, r5};
        CREATOR = new zzb();
    }

    private AttestationConveyancePreference(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static AttestationConveyancePreference fromString(@NonNull String r5) throws UnsupportedAttestationConveyancePreferenceException {
        AttestationConveyancePreference[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        AttestationConveyancePreference r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedAttestationConveyancePreferenceException(r5);
    }

    @NonNull
    public static AttestationConveyancePreference valueOf(@NonNull String r3) {
        return (AttestationConveyancePreference) Enum.valueOf(AttestationConveyancePreference.class, r3);
    }

    @NonNull
    public static AttestationConveyancePreference[] values() {
        return (AttestationConveyancePreference[]) zza.clone();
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
