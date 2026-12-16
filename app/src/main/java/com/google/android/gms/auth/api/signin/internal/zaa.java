package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zaa implements Parcelable.Creator {
    public zaa() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        Bundle r4 = null;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r8, r7);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r6 = SafeParcelReader.readInt(r8, r7);
        goto L4
    L10:
        if (r9 != 3) goto L11;
        r4 = SafeParcelReader.createBundle(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new GoogleSignInOptionsExtensionParcelable(r5, r6, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new GoogleSignInOptionsExtensionParcelable[r3];
    }
}
