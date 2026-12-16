package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zaab implements Parcelable.Creator {
    public zaab() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        Scope[] r4 = null;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r9.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r9);
        int r10 = SafeParcelReader.getFieldId(r8);
        if (r10 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L8:
        if (r10 != 2) goto L10;
        r6 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L10:
        if (r10 != 3) goto L12;
        r7 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L12:
        if (r10 != 4) goto L13;
        r4 = (Scope[]) SafeParcelReader.createTypedArray(r9, r8, Scope.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new zaaa(r5, r6, r7, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zaaa[r3];
    }
}
