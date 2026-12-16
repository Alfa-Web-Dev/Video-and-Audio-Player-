package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ConsentParcelCreator")
public final class zzao extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzao> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final Bundle zza;

    static {
        CREATOR = new zzap();
    }

    @SafeParcelable.Constructor
    public zzao(@SafeParcelable.Param(id = 1) Bundle r3) {
        this.zza = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        Bundle r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBundle(r4, 1, r6, false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
