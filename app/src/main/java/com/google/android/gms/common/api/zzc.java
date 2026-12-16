package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc implements Parcelable.Creator {
    public zzc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        int r4 = 0;
        boolean r5 = true;
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r10.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r10);
        int r9 = SafeParcelReader.getFieldId(r8);
        if (r9 != 1) goto L8;
        r4 = SafeParcelReader.readInt(r10, r8);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r6 = SafeParcelReader.readInt(r10, r8);
        goto L4
    L10:
        if (r9 != 3) goto L12;
        r7 = SafeParcelReader.readInt(r10, r8);
        goto L4
    L12:
        if (r9 != 4) goto L13;
        r5 = SafeParcelReader.readBoolean(r10, r8);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r10, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new ComplianceOptions(r4, r6, r7, r5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ComplianceOptions[r3];
    }
}
