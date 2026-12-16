package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "UploadBatchesCriteriaCreator")
public final class zzoo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoo> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final List zza;

    static {
        CREATOR = new zzop();
    }

    @SafeParcelable.Constructor
    zzoo(@SafeParcelable.Param(id = 1) List r3) {
        this.zza = r3;
    }

    public static zzoo zza(zzls... r3) {
        ArrayList r4 = new ArrayList(1);
        r4.add(Integer.valueOf(r3[0].zza()));
        return new zzoo(r4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        List r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeIntegerList(r4, 1, r6, false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
