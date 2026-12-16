package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzag implements Parcelable.Creator {
    public zzag() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r6) {
        int r3 = SafeParcelReader.validateObjectHeader(r6);
        List r4 = LocationResult.zza;
    L4:
        if (r6.dataPosition() >= r3) goto L9;
        int r5 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r5) != 1) goto L7;
        r4 = SafeParcelReader.createTypedList(r6, r5, Location.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r5);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r3);
        return new LocationResult(r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new LocationResult[r3];
    }
}
