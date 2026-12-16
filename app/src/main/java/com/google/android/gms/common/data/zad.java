package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zad implements Parcelable.Creator {
    public zad() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        String[] r5 = null;
        CursorWindow[] r6 = null;
        Bundle r8 = null;
        int r4 = 0;
        int r7 = 0;
    L4:
        if (r10.dataPosition() >= r3) goto L21;
        int r9 = SafeParcelReader.readHeader(r10);
        int r11 = SafeParcelReader.getFieldId(r9);
        if (r11 != 1) goto L8;
        r5 = SafeParcelReader.createStringArray(r10, r9);
        goto L4
    L8:
        if (r11 != 2) goto L10;
        r6 = (CursorWindow[]) SafeParcelReader.createTypedArray(r10, r9, CursorWindow.CREATOR);
        goto L4
    L10:
        if (r11 != 3) goto L12;
        r7 = SafeParcelReader.readInt(r10, r9);
        goto L4
    L12:
        if (r11 != 4) goto L14;
        r8 = SafeParcelReader.createBundle(r10, r9);
        goto L4
    L14:
        if (r11 != 1000) goto L15;
        r4 = SafeParcelReader.readInt(r10, r9);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r9);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r3);
        DataHolder r12 = new DataHolder(r4, r5, r6, r7, r8);
        r12.zaa();
        return r12;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new DataHolder[r3];
    }
}
