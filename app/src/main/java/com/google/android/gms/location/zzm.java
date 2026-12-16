package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm implements Parcelable.Creator {
    public zzm() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r3 = SafeParcelReader.validateObjectHeader(r17);
        float r9 = 0.0f;
        float r10 = 0.0f;
        float r14 = 0.0f;
        float r15 = 0.0f;
        byte r13 = 0;
        long r11 = 0;
        float[] r8 = null;
    L4:
        if (r17.dataPosition() >= r3) goto L16;
        int r4 = SafeParcelReader.readHeader(r17);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L7;
        r8 = SafeParcelReader.createFloatArray(r17, r4);
        goto L4
    L7:
        switch(r5) {
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            default: goto L8;
        };
    L9:
        r15 = SafeParcelReader.readFloat(r17, r4);
        goto L4
    L10:
        r14 = SafeParcelReader.readFloat(r17, r4);
        goto L4
    L11:
        r13 = SafeParcelReader.readByte(r17, r4);
        goto L4
    L12:
        r11 = SafeParcelReader.readLong(r17, r4);
        goto L4
    L13:
        r10 = SafeParcelReader.readFloat(r17, r4);
        goto L4
    L14:
        r9 = SafeParcelReader.readFloat(r17, r4);
        goto L4
    L8:
        SafeParcelReader.skipUnknownField(r17, r4);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r17, r3);
        return new DeviceOrientation(r8, r9, r10, r11, r13, r14, r15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new DeviceOrientation[r3];
    }
}
