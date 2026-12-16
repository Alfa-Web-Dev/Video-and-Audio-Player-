package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk implements Parcelable.Creator {
    public zzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        zzh r4 = null;
        IBinder r5 = null;
        IBinder r6 = null;
        int r7 = 1;
    L4:
        if (r10.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r10);
        int r9 = SafeParcelReader.getFieldId(r8);
        if (r9 != 1) goto L8;
        r7 = SafeParcelReader.readInt(r10, r8);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r4 = (zzh) SafeParcelReader.createParcelable(r10, r8, zzh.CREATOR);
        goto L4
    L10:
        if (r9 != 3) goto L12;
        r5 = SafeParcelReader.readIBinder(r10, r8);
        goto L4
    L12:
        if (r9 != 4) goto L13;
        r6 = SafeParcelReader.readIBinder(r10, r8);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r10, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new zzj(r7, r4, r5, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzj[r3];
    }
}
