package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzde implements Parcelable.Creator {
    public zzde() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r3 = SafeParcelReader.validateObjectHeader(r14);
        Bundle r11 = null;
        String r12 = null;
        boolean r10 = false;
        long r6 = 0;
        long r8 = 0;
    L4:
        if (r14.dataPosition() >= r3) goto L21;
        int r4 = SafeParcelReader.readHeader(r14);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r6 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r8 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L10:
        if (r5 != 3) goto L12;
        r10 = SafeParcelReader.readBoolean(r14, r4);
        goto L4
    L12:
        if (r5 != 7) goto L14;
        r11 = SafeParcelReader.createBundle(r14, r4);
        goto L4
    L14:
        if (r5 != 8) goto L15;
        r12 = SafeParcelReader.createString(r14, r4);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r14, r4);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r14, r3);
        return new zzdd(r6, r8, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzdd[r3];
    }
}
