package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator {
    public zzb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r3 = SafeParcelReader.validateObjectHeader(r17);
        boolean r12 = false;
        boolean r14 = false;
        boolean r15 = false;
        String r9 = null;
        String[] r13 = null;
        long r7 = 0;
        long r10 = 0;
    L4:
        if (r17.dataPosition() >= r3) goto L15;
        int r4 = SafeParcelReader.readHeader(r17);
        switch(SafeParcelReader.getFieldId(r4)) {
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r15 = SafeParcelReader.readBoolean(r17, r4);
        goto L4
    L9:
        r14 = SafeParcelReader.readBoolean(r17, r4);
        goto L4
    L10:
        r13 = SafeParcelReader.createStringArray(r17, r4);
        goto L4
    L11:
        r12 = SafeParcelReader.readBoolean(r17, r4);
        goto L4
    L12:
        r10 = SafeParcelReader.readLong(r17, r4);
        goto L4
    L13:
        r9 = SafeParcelReader.createString(r17, r4);
        goto L4
    L14:
        r7 = SafeParcelReader.readLong(r17, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r17, r3);
        return new AdBreakInfo(r7, r9, r10, r12, r13, r14, r15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new AdBreakInfo[r3];
    }
}
