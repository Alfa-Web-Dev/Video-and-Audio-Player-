package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzam implements Parcelable.Creator {
    public zzam() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r3 = SafeParcelReader.validateObjectHeader(r12);
        long r7 = -1;
        long r9 = -1;
        int r5 = 1;
        int r6 = 1;
    L4:
        if (r12.dataPosition() >= r3) goto L18;
        int r4 = SafeParcelReader.readHeader(r12);
        int r8 = SafeParcelReader.getFieldId(r4);
        if (r8 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r12, r4);
        goto L4
    L8:
        if (r8 != 2) goto L10;
        r6 = SafeParcelReader.readInt(r12, r4);
        goto L4
    L10:
        if (r8 != 3) goto L12;
        r7 = SafeParcelReader.readLong(r12, r4);
        goto L4
    L12:
        if (r8 != 4) goto L13;
        r9 = SafeParcelReader.readLong(r12, r4);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r12, r4);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r12, r3);
        return new zzal(r5, r6, r7, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzal[r3];
    }
}
