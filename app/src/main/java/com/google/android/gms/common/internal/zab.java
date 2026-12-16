package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ClientNotificationEventCreator")
public final class zab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zab> CREATOR = null;

    @SafeParcelable.Field(getter = "getMethodKey", id = 1)
    private final int zaa;

    @SafeParcelable.Field(getter = "getCallingPackage", id = 2)
    private final String zab;

    @SafeParcelable.Field(getter = "getTimestampMillis", id = 3)
    private final long zac;

    @SafeParcelable.Field(getter = "getConnectionResultCode", id = 4)
    private final int zad;

    @SafeParcelable.Field(defaultValue = "false", getter = "getIsDialog", id = 5)
    private final boolean zae;

    static {
        CREATOR = new zac();
    }

    @SafeParcelable.Constructor
    public zab(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) long r5, @SafeParcelable.Param(id = 4) int r6, @SafeParcelable.Param(id = 5) boolean r7) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
        this.zad = r6;
        this.zae = r7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zaa;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeString(r4, 2, this.zab, false);
        SafeParcelWriter.writeLong(r4, 3, this.zac);
        SafeParcelWriter.writeInt(r4, 4, this.zad);
        SafeParcelWriter.writeBoolean(r4, 5, this.zae);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
