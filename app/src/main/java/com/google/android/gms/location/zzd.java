package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzd implements Parcelable.Creator {
    public zzd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r3 = SafeParcelReader.validateObjectHeader(r14);
        ArrayList r6 = null;
        Bundle r12 = null;
        int r11 = 0;
        long r7 = 0;
        long r9 = 0;
    L4:
        if (r14.dataPosition() >= r3) goto L21;
        int r4 = SafeParcelReader.readHeader(r14);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r6 = SafeParcelReader.createTypedList(r14, r4, DetectedActivity.CREATOR);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r7 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L10:
        if (r5 != 3) goto L12;
        r9 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L12:
        if (r5 != 4) goto L14;
        r11 = SafeParcelReader.readInt(r14, r4);
        goto L4
    L14:
        if (r5 != 5) goto L15;
        r12 = SafeParcelReader.createBundle(r14, r4);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r14, r4);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r14, r3);
        return new ActivityRecognitionResult(r6, r7, r9, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ActivityRecognitionResult[r3];
    }
}
