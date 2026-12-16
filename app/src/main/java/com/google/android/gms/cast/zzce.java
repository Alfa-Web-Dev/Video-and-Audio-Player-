package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzce implements Parcelable.Creator {
    public zzce() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        int r4 = 0;
        ArrayList r5 = null;
        Bundle r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 2) goto L8;
        r5 = SafeParcelReader.createTypedList(r8, r7, WebImage.CREATOR);
        goto L4
    L8:
        if (r9 != 3) goto L10;
        r6 = SafeParcelReader.createBundle(r8, r7);
        goto L4
    L10:
        if (r9 != 4) goto L11;
        r4 = SafeParcelReader.readInt(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new MediaMetadata(r5, r6, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new MediaMetadata[r3];
    }
}
