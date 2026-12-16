package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbx implements Parcelable.Creator {
    public zzbx() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r3 = SafeParcelReader.validateObjectHeader(r12);
        String r4 = null;
        long r5 = 0;
        String r6 = null;
        Integer r8 = null;
        String r9 = null;
    L3:
        long r7 = r5;
    L5:
        if (r12.dataPosition() >= r3) goto L22;
        int r10 = SafeParcelReader.readHeader(r12);
        int r11 = SafeParcelReader.getFieldId(r10);
        if (r11 != 2) goto L9;
        r6 = SafeParcelReader.createString(r12, r10);
        goto L5
    L9:
        if (r11 == 3) goto L20;
        if (r11 != 4) goto L13;
        r8 = SafeParcelReader.readIntegerObject(r12, r10);
        goto L5
    L13:
        if (r11 != 5) goto L15;
        r9 = SafeParcelReader.createString(r12, r10);
        goto L5
    L15:
        if (r11 != 6) goto L16;
        r4 = SafeParcelReader.createString(r12, r10);
        goto L5
    L16:
        SafeParcelReader.skipUnknownField(r12, r10);
        goto L5
    L20:
        r5 = SafeParcelReader.readLong(r12, r10);
        goto L3
    L22:
        SafeParcelReader.ensureAtEnd(r12, r3);
        return new MediaError(r6, r7, r8, r9, CastUtils.jsonStringToJsonObject(r4));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new MediaError[r3];
    }
}
