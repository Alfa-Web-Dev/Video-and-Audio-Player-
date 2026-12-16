package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj implements Parcelable.Creator {
    public zzj() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        byte[] r4 = null;
        byte[] r5 = null;
        byte[] r6 = null;
        byte[] r7 = null;
        byte[] r8 = null;
    L4:
        if (r10.dataPosition() >= r3) goto L21;
        int r9 = SafeParcelReader.readHeader(r10);
        int r11 = SafeParcelReader.getFieldId(r9);
        if (r11 != 2) goto L8;
        r4 = SafeParcelReader.createByteArray(r10, r9);
        goto L4
    L8:
        if (r11 != 3) goto L10;
        r5 = SafeParcelReader.createByteArray(r10, r9);
        goto L4
    L10:
        if (r11 != 4) goto L12;
        r6 = SafeParcelReader.createByteArray(r10, r9);
        goto L4
    L12:
        if (r11 != 5) goto L14;
        r7 = SafeParcelReader.createByteArray(r10, r9);
        goto L4
    L14:
        if (r11 != 6) goto L15;
        r8 = SafeParcelReader.createByteArray(r10, r9);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r9);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new AuthenticatorAssertionResponse(r4, r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new AuthenticatorAssertionResponse[r3];
    }
}
