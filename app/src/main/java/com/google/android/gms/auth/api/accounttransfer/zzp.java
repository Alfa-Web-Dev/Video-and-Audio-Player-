package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp implements Parcelable.Creator {
    public zzp() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        HashSet r4 = new HashSet();
        int r5 = 0;
        ArrayList r6 = null;
        zzs r7 = null;
        int r8 = 0;
    L4:
        if (r10.dataPosition() >= r3) goto L19;
        int r9 = SafeParcelReader.readHeader(r10);
        int r11 = SafeParcelReader.getFieldId(r9);
        if (r11 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r10, r9);
        r4.add(1);
        goto L4
    L8:
        if (r11 != 2) goto L10;
        r6 = SafeParcelReader.createTypedList(r10, r9, zzu.CREATOR);
        r4.add(2);
        goto L4
    L10:
        if (r11 != 3) goto L12;
        r8 = SafeParcelReader.readInt(r10, r9);
        r4.add(3);
        goto L4
    L12:
        if (r11 != 4) goto L13;
        r7 = (zzs) SafeParcelReader.createParcelable(r10, r9, zzs.CREATOR);
        r4.add(4);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r10, r9);
        goto L4
    L19:
        if (r10.dataPosition() != r3) goto L23;
        return new zzo(r4, r5, r6, r8, r7);
    L23:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r3, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzo[r3];
    }
}
