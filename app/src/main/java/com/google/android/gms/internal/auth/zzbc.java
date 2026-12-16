package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbc implements Parcelable.Creator {
    public zzbc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        String r4 = null;
        int r5 = 0;
        PendingIntent r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r8, r7);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r4 = SafeParcelReader.createString(r8, r7);
        goto L4
    L10:
        if (r9 != 3) goto L11;
        r6 = (PendingIntent) SafeParcelReader.createParcelable(r8, r7, PendingIntent.CREATOR);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new zzbb(r5, r4, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzbb[r3];
    }
}
