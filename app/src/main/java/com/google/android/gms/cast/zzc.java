package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc implements Parcelable.Creator {
    public zzc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r3 = SafeParcelReader.validateObjectHeader(r14);
        long r5 = 0;
        long r7 = 0;
        long r11 = 0;
        String r9 = null;
        String r10 = null;
    L4:
        if (r14.dataPosition() >= r3) goto L21;
        int r4 = SafeParcelReader.readHeader(r14);
        int r6 = SafeParcelReader.getFieldId(r4);
        if (r6 != 2) goto L8;
        r5 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L8:
        if (r6 != 3) goto L10;
        r7 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L10:
        if (r6 != 4) goto L12;
        r9 = SafeParcelReader.createString(r14, r4);
        goto L4
    L12:
        if (r6 != 5) goto L14;
        r10 = SafeParcelReader.createString(r14, r4);
        goto L4
    L14:
        if (r6 != 6) goto L15;
        r11 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r14, r4);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r14, r3);
        return new AdBreakStatus(r5, r7, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new AdBreakStatus[r3];
    }
}
