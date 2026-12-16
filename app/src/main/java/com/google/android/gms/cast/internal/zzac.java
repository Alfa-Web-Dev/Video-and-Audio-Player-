package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzac implements Parcelable.Creator {
    public zzac() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r3 = SafeParcelReader.validateObjectHeader(r17);
        double r7 = 0.0d;
        double r14 = 0.0d;
        ApplicationMetadata r11 = null;
        com.google.android.gms.cast.zzav r13 = null;
        boolean r9 = false;
        int r10 = 0;
        int r12 = 0;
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
        r14 = SafeParcelReader.readDouble(r17, r4);
        goto L4
    L9:
        r13 = (com.google.android.gms.cast.zzav) SafeParcelReader.createParcelable(r17, r4, com.google.android.gms.cast.zzav.CREATOR);
        goto L4
    L10:
        r12 = SafeParcelReader.readInt(r17, r4);
        goto L4
    L11:
        r11 = (ApplicationMetadata) SafeParcelReader.createParcelable(r17, r4, ApplicationMetadata.CREATOR);
        goto L4
    L12:
        r10 = SafeParcelReader.readInt(r17, r4);
        goto L4
    L13:
        r9 = SafeParcelReader.readBoolean(r17, r4);
        goto L4
    L14:
        r7 = SafeParcelReader.readDouble(r17, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r17, r3);
        return new zzab(r7, r9, r10, r11, r12, r13, r14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzab[r3];
    }
}
