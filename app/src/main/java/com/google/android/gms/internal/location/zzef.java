package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzef implements Parcelable.Creator {
    public zzef() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        IBinder r5 = null;
        IBinder r6 = null;
        PendingIntent r7 = null;
        String r8 = null;
        int r4 = 0;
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
        r6 = SafeParcelReader.readIBinder(r10, r9);
        goto L4
    L12:
        if (r11 != 4) goto L14;
        r7 = (PendingIntent) SafeParcelReader.createParcelable(r10, r9, PendingIntent.CREATOR);
        goto L4
    L14:
        if (r11 != 6) goto L15;
        r8 = SafeParcelReader.createString(r10, r9);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r9);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new zzee(r4, r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzee[r3];
    }
}
