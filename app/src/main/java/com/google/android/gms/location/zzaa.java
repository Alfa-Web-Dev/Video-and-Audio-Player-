package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaa implements Parcelable.Creator {
    public zzaa() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r3 = SafeParcelReader.validateObjectHeader(r12);
        com.google.android.gms.internal.location.zze r10 = null;
        int r8 = 0;
        boolean r9 = false;
        long r6 = Long.MAX_VALUE;
    L4:
        if (r12.dataPosition() >= r3) goto L18;
        int r4 = SafeParcelReader.readHeader(r12);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r6 = SafeParcelReader.readLong(r12, r4);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r8 = SafeParcelReader.readInt(r12, r4);
        goto L4
    L10:
        if (r5 != 3) goto L12;
        r9 = SafeParcelReader.readBoolean(r12, r4);
        goto L4
    L12:
        if (r5 != 5) goto L13;
        r10 = (com.google.android.gms.internal.location.zze) SafeParcelReader.createParcelable(r12, r4, com.google.android.gms.internal.location.zze.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r12, r4);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r12, r3);
        return new LastLocationRequest(r6, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new LastLocationRequest[r3];
    }
}
