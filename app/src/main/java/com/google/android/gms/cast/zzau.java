package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzau implements Parcelable.Creator {
    public zzau() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        float r4 = 0.0f;
        float r5 = 0.0f;
        float r6 = 0.0f;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 2) goto L8;
        r4 = SafeParcelReader.readFloat(r8, r7);
        goto L4
    L8:
        if (r9 != 3) goto L10;
        r5 = SafeParcelReader.readFloat(r8, r7);
        goto L4
    L10:
        if (r9 != 4) goto L11;
        r6 = SafeParcelReader.readFloat(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new zzat(r4, r5, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzat[r3];
    }
}
