package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StringToIntConverterEntryCreator")
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(id = 2)
    final String zab;

    @SafeParcelable.Field(id = 3)
    final int zac;

    static {
        CREATOR = new zae();
    }

    @SafeParcelable.Constructor
    zac(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) int r5) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zaa;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeString(r4, 2, this.zab, false);
        SafeParcelWriter.writeInt(r4, 3, this.zac);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }

    zac(String r3, int r4) {
        this.zaa = 1;
        this.zab = r3;
        this.zac = r4;
    }
}
