package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzac implements Parcelable.Creator {
    public zzac() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r7) {
        int r3 = SafeParcelReader.validateObjectHeader(r7);
        long r4 = 0;
    L4:
        if (r7.dataPosition() >= r3) goto L9;
        int r5 = SafeParcelReader.readHeader(r7);
        if (SafeParcelReader.getFieldId(r5) != 1) goto L7;
        r4 = SafeParcelReader.readLong(r7, r5);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r7, r5);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r7, r3);
        return new zzab(r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzab[r3];
    }
}
