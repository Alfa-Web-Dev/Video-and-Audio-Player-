package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zah implements Parcelable.Creator {
    public zah() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        int r4 = 0;
        int r5 = 0;
        Uri r6 = null;
        int r7 = 0;
    L4:
        if (r9.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r9);
        int r10 = SafeParcelReader.getFieldId(r8);
        if (r10 != 1) goto L8;
        r4 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L8:
        if (r10 != 2) goto L10;
        r6 = (Uri) SafeParcelReader.createParcelable(r9, r8, Uri.CREATOR);
        goto L4
    L10:
        if (r10 != 3) goto L12;
        r7 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L12:
        if (r10 != 4) goto L13;
        r5 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new WebImage(r4, r6, r7, r5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new WebImage[r3];
    }
}
