package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu implements Parcelable.Creator {
    public zzu() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        boolean r4 = false;
        String r5 = null;
        IBinder r6 = null;
        boolean r7 = false;
    L4:
        if (r9.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r9);
        int r10 = SafeParcelReader.getFieldId(r8);
        if (r10 != 1) goto L8;
        r5 = SafeParcelReader.createString(r9, r8);
        goto L4
    L8:
        if (r10 != 2) goto L10;
        r6 = SafeParcelReader.readIBinder(r9, r8);
        goto L4
    L10:
        if (r10 != 3) goto L12;
        r4 = SafeParcelReader.readBoolean(r9, r8);
        goto L4
    L12:
        if (r10 != 4) goto L13;
        r7 = SafeParcelReader.readBoolean(r9, r8);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new zzt(r5, r6, r4, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzt[r3];
    }
}
