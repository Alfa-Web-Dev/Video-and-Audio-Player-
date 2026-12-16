package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator {
    public zzb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r3 = SafeParcelReader.validateObjectHeader(r12);
        int r7 = 0;
        boolean r10 = false;
        long r8 = -1;
        String r6 = null;
    L4:
        if (r12.dataPosition() >= r3) goto L18;
        int r4 = SafeParcelReader.readHeader(r12);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r6 = SafeParcelReader.createString(r12, r4);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r7 = SafeParcelReader.readInt(r12, r4);
        goto L4
    L10:
        if (r5 != 3) goto L12;
        r8 = SafeParcelReader.readLong(r12, r4);
        goto L4
    L12:
        if (r5 != 4) goto L13;
        r10 = SafeParcelReader.readBoolean(r12, r4);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r12, r4);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r12, r3);
        return new Feature(r6, r7, r8, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new Feature[r3];
    }
}
