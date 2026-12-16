package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzf implements Parcelable.Creator {
    public zzf() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        long r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r9.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r9);
        int r8 = SafeParcelReader.getFieldId(r7);
        if (r8 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r9, r7);
        goto L4
    L8:
        if (r8 != 2) goto L10;
        r6 = SafeParcelReader.readInt(r9, r7);
        goto L4
    L10:
        if (r8 != 3) goto L11;
        r4 = SafeParcelReader.readLong(r9, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r9, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new ActivityTransitionEvent(r5, r6, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ActivityTransitionEvent[r3];
    }
}
