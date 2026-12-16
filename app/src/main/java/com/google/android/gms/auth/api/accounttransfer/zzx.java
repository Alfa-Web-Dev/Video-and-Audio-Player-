package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzx implements Parcelable.Creator {
    public zzx() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r3 = SafeParcelReader.validateObjectHeader(r11);
        HashSet r4 = new HashSet();
        int r5 = 0;
        String r6 = null;
        byte[] r7 = null;
        PendingIntent r8 = null;
        DeviceMetaData r9 = null;
        int r10 = 0;
    L4:
        if (r11.dataPosition() >= r3) goto L15;
        int r12 = SafeParcelReader.readHeader(r11);
        switch(SafeParcelReader.getFieldId(r12)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r9 = (DeviceMetaData) SafeParcelReader.createParcelable(r11, r12, DeviceMetaData.CREATOR);
        r4.add(6);
        goto L4
    L9:
        r8 = (PendingIntent) SafeParcelReader.createParcelable(r11, r12, PendingIntent.CREATOR);
        r4.add(5);
        goto L4
    L10:
        r7 = SafeParcelReader.createByteArray(r11, r12);
        r4.add(4);
        goto L4
    L11:
        r10 = SafeParcelReader.readInt(r11, r12);
        r4.add(3);
        goto L4
    L12:
        r6 = SafeParcelReader.createString(r11, r12);
        r4.add(2);
        goto L4
    L13:
        r5 = SafeParcelReader.readInt(r11, r12);
        r4.add(1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r11, r12);
        goto L4
    L15:
        if (r11.dataPosition() != r3) goto L19;
        return new zzw(r4, r5, r6, r10, r7, r8, r9);
    L19:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r3, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzw[r3];
    }
}
