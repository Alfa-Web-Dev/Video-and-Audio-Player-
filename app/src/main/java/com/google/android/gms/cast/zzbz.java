package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbz implements Parcelable.Creator {
    public zzbz() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r3 = SafeParcelReader.validateObjectHeader(r12);
        boolean r9 = false;
        boolean r10 = false;
        long r5 = 0;
        long r7 = 0;
    L4:
        if (r12.dataPosition() >= r3) goto L18;
        int r4 = SafeParcelReader.readHeader(r12);
        int r6 = SafeParcelReader.getFieldId(r4);
        if (r6 != 2) goto L8;
        r5 = SafeParcelReader.readLong(r12, r4);
        goto L4
    L8:
        if (r6 != 3) goto L10;
        r7 = SafeParcelReader.readLong(r12, r4);
        goto L4
    L10:
        if (r6 != 4) goto L12;
        r9 = SafeParcelReader.readBoolean(r12, r4);
        goto L4
    L12:
        if (r6 != 5) goto L13;
        r10 = SafeParcelReader.readBoolean(r12, r4);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r12, r4);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r12, r3);
        return new MediaLiveSeekableRange(r5, r7, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new MediaLiveSeekableRange[r3];
    }
}
