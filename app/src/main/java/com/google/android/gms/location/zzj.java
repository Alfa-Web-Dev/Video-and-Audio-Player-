package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzj implements Parcelable.Creator {
    public zzj() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r20) {
        int r3 = SafeParcelReader.validateObjectHeader(r20);
        WorkSource r17 = new WorkSource();
        com.google.android.gms.internal.location.zze r18 = null;
        int r11 = 0;
        boolean r15 = false;
        int r16 = 0;
        long r9 = Long.MAX_VALUE;
        long r13 = Long.MAX_VALUE;
        int r12 = 102;
    L4:
        if (r20.dataPosition() >= r3) goto L16;
        int r4 = SafeParcelReader.readHeader(r20);
        switch(SafeParcelReader.getFieldId(r4)) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L7;
            case 9: goto L8;
            default: goto L7;
        };
    L8:
        r18 = (com.google.android.gms.internal.location.zze) SafeParcelReader.createParcelable(r20, r4, com.google.android.gms.internal.location.zze.CREATOR);
        goto L4
    L9:
        r16 = SafeParcelReader.readInt(r20, r4);
        goto L4
    L10:
        r17 = (WorkSource) SafeParcelReader.createParcelable(r20, r4, WorkSource.CREATOR);
        goto L4
    L11:
        r15 = SafeParcelReader.readBoolean(r20, r4);
        goto L4
    L12:
        r13 = SafeParcelReader.readLong(r20, r4);
        goto L4
    L13:
        r12 = SafeParcelReader.readInt(r20, r4);
        goto L4
    L14:
        r11 = SafeParcelReader.readInt(r20, r4);
        goto L4
    L15:
        r9 = SafeParcelReader.readLong(r20, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r20, r4);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r20, r3);
        return new CurrentLocationRequest(r9, r11, r12, r13, r15, r16, r17, r18);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new CurrentLocationRequest[r3];
    }
}
