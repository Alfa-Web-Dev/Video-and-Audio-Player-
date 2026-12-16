package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zaw;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "SignInRequestCreator")
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getResolveAccountRequest", id = 2)
    final zaw zab;

    static {
        CREATOR = new zaj();
    }

    @SafeParcelable.Constructor
    zai(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) zaw r4) {
        this.zaa = r3;
        this.zab = r4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zaa);
        SafeParcelWriter.writeParcelable(r5, 2, this.zab, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
