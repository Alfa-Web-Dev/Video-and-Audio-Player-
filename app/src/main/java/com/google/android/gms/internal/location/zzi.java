package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi implements Parcelable.Creator {
    public zzi() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        DeviceOrientationRequest r4 = zzh.zzb;
        List r5 = zzh.zza;
        String r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 1) goto L8;
        r4 = (DeviceOrientationRequest) SafeParcelReader.createParcelable(r8, r7, DeviceOrientationRequest.CREATOR);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r5 = SafeParcelReader.createTypedList(r8, r7, ClientIdentity.CREATOR);
        goto L4
    L10:
        if (r9 != 3) goto L11;
        r6 = SafeParcelReader.createString(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new zzh(r4, r5, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzh[r3];
    }
}
