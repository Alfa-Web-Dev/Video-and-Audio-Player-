package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzag implements Parcelable.Creator {
    public zzag() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r3 = SafeParcelReader.validateObjectHeader(r11);
        long r5 = 0;
        long r8 = 0;
        int r7 = 0;
    L4:
        if (r11.dataPosition() >= r3) goto L15;
        int r4 = SafeParcelReader.readHeader(r11);
        int r6 = SafeParcelReader.getFieldId(r4);
        if (r6 != 1) goto L8;
        r5 = SafeParcelReader.readLong(r11, r4);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r7 = SafeParcelReader.readInt(r11, r4);
        goto L4
    L10:
        if (r6 != 3) goto L11;
        r8 = SafeParcelReader.readLong(r11, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r11, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r11, r3);
        return new zzaf(r5, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzaf[r3];
    }
}
