package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zze implements Parcelable.Creator {
    public zze() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        String r4 = null;
        ConnectionResult r5 = null;
        int r6 = 0;
        PendingIntent r7 = null;
    L4:
        if (r9.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r9);
        int r10 = SafeParcelReader.getFieldId(r8);
        if (r10 != 1) goto L8;
        r6 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L8:
        if (r10 != 2) goto L10;
        r4 = SafeParcelReader.createString(r9, r8);
        goto L4
    L10:
        if (r10 != 3) goto L12;
        r7 = (PendingIntent) SafeParcelReader.createParcelable(r9, r8, PendingIntent.CREATOR);
        goto L4
    L12:
        if (r10 != 4) goto L13;
        r5 = (ConnectionResult) SafeParcelReader.createParcelable(r9, r8, ConnectionResult.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new Status(r6, r4, r7, r5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new Status[r3];
    }
}
