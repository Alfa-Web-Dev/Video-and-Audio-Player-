package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zaz implements Parcelable.Creator {
    public zaz() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        int r4 = 0;
        boolean r7 = false;
        boolean r8 = false;
        IBinder r5 = null;
        ConnectionResult r6 = null;
    L4:
        if (r10.dataPosition() >= r3) goto L21;
        int r9 = SafeParcelReader.readHeader(r10);
        int r11 = SafeParcelReader.getFieldId(r9);
        if (r11 != 1) goto L8;
        r4 = SafeParcelReader.readInt(r10, r9);
        goto L4
    L8:
        if (r11 != 2) goto L10;
        r5 = SafeParcelReader.readIBinder(r10, r9);
        goto L4
    L10:
        if (r11 != 3) goto L12;
        r6 = (ConnectionResult) SafeParcelReader.createParcelable(r10, r9, ConnectionResult.CREATOR);
        goto L4
    L12:
        if (r11 != 4) goto L14;
        r7 = SafeParcelReader.readBoolean(r10, r9);
        goto L4
    L14:
        if (r11 != 5) goto L15;
        r8 = SafeParcelReader.readBoolean(r10, r9);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r9);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new zay(r4, r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zay[r3];
    }
}
