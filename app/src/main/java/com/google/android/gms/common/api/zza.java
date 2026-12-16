package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zza implements Parcelable.Creator {
    private static final zza zzb = null;
    private final Parcelable.Creator zza;

    static {
        zzb = new zza(new zzb());
    }

    private zza(Parcelable.Creator r3) {
        this.zza = r3;
    }

    public static zza zza() {
        return zzb;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r4) {
        int r3 = r4.dataPosition();
        if (r4.readInt() == (-204102970)) goto L5;
        r4.setDataPosition(r3 - 4);
        return ApiMetadata.getEmptyInstance();
    L5:
        return zzb.zza(r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int r3) {
        return new ApiMetadata[r3];
    }
}
