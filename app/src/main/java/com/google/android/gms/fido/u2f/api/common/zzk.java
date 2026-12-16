package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk implements Parcelable.Creator {
    public zzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r3 = SafeParcelReader.validateObjectHeader(r11);
        Integer r4 = null;
        Double r5 = null;
        Uri r6 = null;
        byte[] r7 = null;
        ArrayList r8 = null;
        ChannelIdValue r9 = null;
        String r10 = null;
    L4:
        if (r11.dataPosition() >= r3) goto L15;
        int r12 = SafeParcelReader.readHeader(r11);
        switch(SafeParcelReader.getFieldId(r12)) {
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
        r10 = SafeParcelReader.createString(r11, r12);
        goto L4
    L9:
        r9 = (ChannelIdValue) SafeParcelReader.createParcelable(r11, r12, ChannelIdValue.CREATOR);
        goto L4
    L10:
        r8 = SafeParcelReader.createTypedList(r11, r12, RegisteredKey.CREATOR);
        goto L4
    L11:
        r7 = SafeParcelReader.createByteArray(r11, r12);
        goto L4
    L12:
        r6 = (Uri) SafeParcelReader.createParcelable(r11, r12, Uri.CREATOR);
        goto L4
    L13:
        r5 = SafeParcelReader.readDoubleObject(r11, r12);
        goto L4
    L14:
        r4 = SafeParcelReader.readIntegerObject(r11, r12);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r11, r12);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r11, r3);
        return new SignRequestParams(r4, r5, r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new SignRequestParams[r3];
    }
}
