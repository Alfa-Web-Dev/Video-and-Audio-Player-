package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaz implements Parcelable.Creator {
    public zzaz() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r6) {
        int r3 = SafeParcelReader.validateObjectHeader(r6);
        ArrayList r4 = null;
    L4:
        if (r6.dataPosition() >= r3) goto L9;
        int r5 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r5) != 1) goto L7;
        r4 = SafeParcelReader.createTypedList(r6, r5, UvmEntry.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r5);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r3);
        return new UvmEntries(r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new UvmEntries[r3];
    }
}
