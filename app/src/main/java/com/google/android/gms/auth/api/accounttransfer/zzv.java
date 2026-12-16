package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv implements Parcelable.Creator {
    public zzv() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r3 = SafeParcelReader.validateObjectHeader(r11);
        HashSet r4 = new HashSet();
        int r5 = 0;
        zzw r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
    L4:
        if (r11.dataPosition() >= r3) goto L22;
        int r10 = SafeParcelReader.readHeader(r11);
        int r12 = SafeParcelReader.getFieldId(r10);
        if (r12 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r11, r10);
        r4.add(1);
        goto L4
    L8:
        if (r12 != 2) goto L10;
        r6 = (zzw) SafeParcelReader.createParcelable(r11, r10, zzw.CREATOR);
        r4.add(2);
        goto L4
    L10:
        if (r12 != 3) goto L12;
        r7 = SafeParcelReader.createString(r11, r10);
        r4.add(3);
        goto L4
    L12:
        if (r12 != 4) goto L14;
        r8 = SafeParcelReader.createString(r11, r10);
        r4.add(4);
        goto L4
    L14:
        if (r12 != 5) goto L15;
        r9 = SafeParcelReader.createString(r11, r10);
        r4.add(5);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r11, r10);
        goto L4
    L22:
        if (r11.dataPosition() != r3) goto L26;
        return new zzu(r4, r5, r6, r7, r8, r9);
    L26:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r3, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzu[r3];
    }
}
