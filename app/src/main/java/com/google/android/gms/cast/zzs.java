package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzs implements Parcelable.Creator {
    public zzs() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r24) {
        int r3 = SafeParcelReader.validateObjectHeader(r24);
        String r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        ArrayList r12 = null;
        String r15 = null;
        String r16 = null;
        String r18 = null;
        byte[] r19 = null;
        String r20 = null;
        com.google.android.gms.cast.internal.zzz r22 = null;
        int r11 = 0;
        int r13 = 0;
        int r17 = 0;
        boolean r21 = false;
        int r14 = -1;
    L4:
        if (r24.dataPosition() >= r3) goto L25;
        int r4 = SafeParcelReader.readHeader(r24);
        switch(SafeParcelReader.getFieldId(r4)) {
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L19;
            case 8: goto L18;
            case 9: goto L17;
            case 10: goto L16;
            case 11: goto L15;
            case 12: goto L14;
            case 13: goto L13;
            case 14: goto L12;
            case 15: goto L11;
            case 16: goto L10;
            case 17: goto L9;
            case 18: goto L8;
            default: goto L7;
        };
    L8:
        r22 = (com.google.android.gms.cast.internal.zzz) SafeParcelReader.createParcelable(r24, r4, com.google.android.gms.cast.internal.zzz.CREATOR);
        goto L4
    L9:
        r21 = SafeParcelReader.readBoolean(r24, r4);
        goto L4
    L10:
        r20 = SafeParcelReader.createString(r24, r4);
        goto L4
    L11:
        r19 = SafeParcelReader.createByteArray(r24, r4);
        goto L4
    L12:
        r18 = SafeParcelReader.createString(r24, r4);
        goto L4
    L13:
        r17 = SafeParcelReader.readInt(r24, r4);
        goto L4
    L14:
        r16 = SafeParcelReader.createString(r24, r4);
        goto L4
    L15:
        r15 = SafeParcelReader.createString(r24, r4);
        goto L4
    L16:
        r14 = SafeParcelReader.readInt(r24, r4);
        goto L4
    L17:
        r13 = SafeParcelReader.readInt(r24, r4);
        goto L4
    L18:
        r12 = SafeParcelReader.createTypedList(r24, r4, WebImage.CREATOR);
        goto L4
    L19:
        r11 = SafeParcelReader.readInt(r24, r4);
        goto L4
    L20:
        r10 = SafeParcelReader.createString(r24, r4);
        goto L4
    L21:
        r9 = SafeParcelReader.createString(r24, r4);
        goto L4
    L22:
        r8 = SafeParcelReader.createString(r24, r4);
        goto L4
    L23:
        r7 = SafeParcelReader.createString(r24, r4);
        goto L4
    L24:
        r6 = SafeParcelReader.createString(r24, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r24, r4);
        goto L4
    L25:
        SafeParcelReader.ensureAtEnd(r24, r3);
        return new CastDevice(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new CastDevice[r3];
    }
}
