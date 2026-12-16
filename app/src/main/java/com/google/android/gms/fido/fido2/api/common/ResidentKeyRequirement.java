package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum ResidentKeyRequirement extends Enum<ResidentKeyRequirement> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ResidentKeyRequirement> CREATOR = null;

    @NonNull
    public static final ResidentKeyRequirement RESIDENT_KEY_DISCOURAGED = null;

    @NonNull
    public static final ResidentKeyRequirement RESIDENT_KEY_PREFERRED = null;

    @NonNull
    public static final ResidentKeyRequirement RESIDENT_KEY_REQUIRED = null;
    private static final /* synthetic */ ResidentKeyRequirement[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedResidentKeyRequirementException extends Exception {
        public UnsupportedResidentKeyRequirementException(@NonNull String r3) {
            super(String.format("Resident key requirement %s not supported", new Object[]{r3}));
        }
    }

    static {
        ResidentKeyRequirement r3 = new ResidentKeyRequirement("RESIDENT_KEY_DISCOURAGED", 0, "discouraged");
        RESIDENT_KEY_DISCOURAGED = r3;
        ResidentKeyRequirement r4 = new ResidentKeyRequirement("RESIDENT_KEY_PREFERRED", 1, "preferred");
        RESIDENT_KEY_PREFERRED = r4;
        ResidentKeyRequirement r5 = new ResidentKeyRequirement("RESIDENT_KEY_REQUIRED", 2, "required");
        RESIDENT_KEY_REQUIRED = r5;
        zza = new ResidentKeyRequirement[]{r3, r4, r5};
        CREATOR = new zzas();
    }

    private ResidentKeyRequirement(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static ResidentKeyRequirement fromString(@NonNull String r5) throws UnsupportedResidentKeyRequirementException {
        ResidentKeyRequirement[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        ResidentKeyRequirement r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedResidentKeyRequirementException(r5);
    }

    @NonNull
    public static ResidentKeyRequirement valueOf(@NonNull String r3) {
        return (ResidentKeyRequirement) Enum.valueOf(ResidentKeyRequirement.class, r3);
    }

    @NonNull
    public static ResidentKeyRequirement[] values() {
        return (ResidentKeyRequirement[]) zza.clone();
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
