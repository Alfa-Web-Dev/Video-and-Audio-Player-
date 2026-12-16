package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zab implements Parcelable.Creator {
    public zab() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r7) {
        int r3 = SafeParcelReader.validateObjectHeader(r7);
        StringToIntConverter r4 = null;
        int r5 = 0;
    L4:
        if (r7.dataPosition() >= r3) goto L12;
        int r6 = SafeParcelReader.readHeader(r7);
        int r8 = SafeParcelReader.getFieldId(r6);
        if (r8 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r7, r6);
        goto L4
    L8:
        if (r8 != 2) goto L9;
        r4 = (StringToIntConverter) SafeParcelReader.createParcelable(r7, r6, StringToIntConverter.CREATOR);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r7, r6);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r7, r3);
        return new zaa(r5, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zaa[r3];
    }
}
