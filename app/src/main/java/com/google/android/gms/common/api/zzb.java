package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator {
    public zzb() {
    }

    public static final ApiMetadata zza(Parcel r6) {
        int r3 = SafeParcelReader.validateObjectHeader(r6);
        boolean r4 = false;
        ComplianceOptions r5 = null;
    L4:
        if (r6.dataPosition() >= r3) goto L12;
        int r7 = SafeParcelReader.readHeader(r6);
        int r8 = SafeParcelReader.getFieldId(r7);
        if (r8 != 1) goto L8;
        r5 = (ComplianceOptions) SafeParcelReader.createParcelable(r6, r7, ComplianceOptions.CREATOR);
        goto L4
    L8:
        if (r8 != 2) goto L9;
        r4 = SafeParcelReader.readBoolean(r6, r7);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r6, r7);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r6, r3);
        return new ApiMetadata(r5, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        return zza(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ApiMetadata[r3];
    }
}
