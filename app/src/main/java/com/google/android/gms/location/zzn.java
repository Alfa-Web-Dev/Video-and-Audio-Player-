package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzn implements Parcelable.Creator {
    public zzn() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        boolean r4 = false;
        long r5 = 0;
    L4:
        if (r8.dataPosition() >= r3) goto L12;
        int r6 = SafeParcelReader.readHeader(r8);
        int r7 = SafeParcelReader.getFieldId(r6);
        if (r7 != 2) goto L8;
        r5 = SafeParcelReader.readLong(r8, r6);
        goto L4
    L8:
        if (r7 != 6) goto L9;
        r4 = SafeParcelReader.readBoolean(r8, r6);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r8, r6);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new DeviceOrientationRequest(r5, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new DeviceOrientationRequest[r3];
    }
}
