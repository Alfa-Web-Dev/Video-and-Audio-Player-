package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zac implements Parcelable.Creator {
    public zac() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r3 = SafeParcelReader.validateObjectHeader(r13);
        int r6 = 0;
        int r10 = 0;
        boolean r11 = false;
        long r8 = 0;
        String r7 = null;
    L4:
        if (r13.dataPosition() >= r3) goto L21;
        int r4 = SafeParcelReader.readHeader(r13);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r6 = SafeParcelReader.readInt(r13, r4);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r7 = SafeParcelReader.createString(r13, r4);
        goto L4
    L10:
        if (r5 != 3) goto L12;
        r8 = SafeParcelReader.readLong(r13, r4);
        goto L4
    L12:
        if (r5 != 4) goto L14;
        r10 = SafeParcelReader.readInt(r13, r4);
        goto L4
    L14:
        if (r5 != 5) goto L15;
        r11 = SafeParcelReader.readBoolean(r13, r4);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r13, r4);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r13, r3);
        return new zab(r6, r7, r8, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zab[r3];
    }
}
