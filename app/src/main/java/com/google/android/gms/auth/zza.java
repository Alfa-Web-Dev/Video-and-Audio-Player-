package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zza implements Parcelable.Creator {
    public zza() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r3 = SafeParcelReader.validateObjectHeader(r14);
        String r9 = null;
        String r12 = null;
        int r6 = 0;
        int r10 = 0;
        int r11 = 0;
        long r7 = 0;
    L4:
        if (r14.dataPosition() >= r3) goto L14;
        int r4 = SafeParcelReader.readHeader(r14);
        switch(SafeParcelReader.getFieldId(r4)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r12 = SafeParcelReader.createString(r14, r4);
        goto L4
    L9:
        r11 = SafeParcelReader.readInt(r14, r4);
        goto L4
    L10:
        r10 = SafeParcelReader.readInt(r14, r4);
        goto L4
    L11:
        r9 = SafeParcelReader.createString(r14, r4);
        goto L4
    L12:
        r7 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L13:
        r6 = SafeParcelReader.readInt(r14, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r14, r4);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r14, r3);
        return new AccountChangeEvent(r6, r7, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new AccountChangeEvent[r3];
    }
}
