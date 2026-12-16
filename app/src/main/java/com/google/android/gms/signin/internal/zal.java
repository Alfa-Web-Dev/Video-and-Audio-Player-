package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zay;

/* JADX INFO: loaded from: classes4.dex */
public final class zal implements Parcelable.Creator {
    public zal() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        ConnectionResult r4 = null;
        int r5 = 0;
        zay r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r8, r7);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r4 = (ConnectionResult) SafeParcelReader.createParcelable(r8, r7, ConnectionResult.CREATOR);
        goto L4
    L10:
        if (r9 != 3) goto L11;
        r6 = (zay) SafeParcelReader.createParcelable(r8, r7, zay.CREATOR);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new zak(r5, r4, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zak[r3];
    }
}
