package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf implements Parcelable.Creator {
    public zzf() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r3 = SafeParcelReader.validateObjectHeader(r11);
        String r5 = null;
        String r6 = null;
        String r7 = null;
        ArrayList r8 = null;
        zze r9 = null;
        int r4 = 0;
    L4:
        if (r11.dataPosition() >= r3) goto L24;
        int r10 = SafeParcelReader.readHeader(r11);
        int r12 = SafeParcelReader.getFieldId(r10);
        if (r12 != 1) goto L8;
        r4 = SafeParcelReader.readInt(r11, r10);
        goto L4
    L8:
        if (r12 != 3) goto L10;
        r5 = SafeParcelReader.createString(r11, r10);
        goto L4
    L10:
        if (r12 != 4) goto L12;
        r6 = SafeParcelReader.createString(r11, r10);
        goto L4
    L12:
        if (r12 != 6) goto L14;
        r7 = SafeParcelReader.createString(r11, r10);
        goto L4
    L14:
        if (r12 != 7) goto L16;
        r9 = (zze) SafeParcelReader.createParcelable(r11, r10, zze.CREATOR);
        goto L4
    L16:
        if (r12 != 8) goto L17;
        r8 = SafeParcelReader.createTypedList(r11, r10, Feature.CREATOR);
        goto L4
    L17:
        SafeParcelReader.skipUnknownField(r11, r10);
        goto L4
    L24:
        SafeParcelReader.ensureAtEnd(r11, r3);
        return new zze(r4, r5, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zze[r3];
    }
}
