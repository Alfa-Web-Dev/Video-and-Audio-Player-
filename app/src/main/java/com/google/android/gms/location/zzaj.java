package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaj implements Parcelable.Creator {
    public zzaj() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        boolean r4 = false;
        boolean r5 = false;
        boolean r6 = false;
        boolean r7 = false;
        boolean r8 = false;
        boolean r9 = false;
    L4:
        if (r10.dataPosition() >= r3) goto L14;
        int r11 = SafeParcelReader.readHeader(r10);
        switch(SafeParcelReader.getFieldId(r11)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r9 = SafeParcelReader.readBoolean(r10, r11);
        goto L4
    L9:
        r8 = SafeParcelReader.readBoolean(r10, r11);
        goto L4
    L10:
        r7 = SafeParcelReader.readBoolean(r10, r11);
        goto L4
    L11:
        r6 = SafeParcelReader.readBoolean(r10, r11);
        goto L4
    L12:
        r5 = SafeParcelReader.readBoolean(r10, r11);
        goto L4
    L13:
        r4 = SafeParcelReader.readBoolean(r10, r11);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r10, r11);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new LocationSettingsStates(r4, r5, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new LocationSettingsStates[r3];
    }
}
