package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh implements Parcelable.Creator {
    public zzh() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        ArrayList r4 = null;
        String r5 = null;
        ArrayList r6 = null;
        String r7 = null;
    L4:
        if (r9.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r9);
        int r10 = SafeParcelReader.getFieldId(r8);
        if (r10 != 1) goto L8;
        r4 = SafeParcelReader.createTypedList(r9, r8, ActivityTransition.CREATOR);
        goto L4
    L8:
        if (r10 != 2) goto L10;
        r5 = SafeParcelReader.createString(r9, r8);
        goto L4
    L10:
        if (r10 != 3) goto L12;
        r6 = SafeParcelReader.createTypedList(r9, r8, ClientIdentity.CREATOR);
        goto L4
    L12:
        if (r10 != 4) goto L13;
        r7 = SafeParcelReader.createString(r9, r8);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new ActivityTransitionRequest(r4, r5, r6, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ActivityTransitionRequest[r3];
    }
}
