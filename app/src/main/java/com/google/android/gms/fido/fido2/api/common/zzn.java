package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn implements Parcelable.Creator {
    public zzn() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        PublicKeyCredentialCreationOptions r4 = null;
        Uri r5 = null;
        byte[] r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 2) goto L8;
        r4 = (PublicKeyCredentialCreationOptions) SafeParcelReader.createParcelable(r8, r7, PublicKeyCredentialCreationOptions.CREATOR);
        goto L4
    L8:
        if (r9 != 3) goto L10;
        r5 = (Uri) SafeParcelReader.createParcelable(r8, r7, Uri.CREATOR);
        goto L4
    L10:
        if (r9 != 4) goto L11;
        r6 = SafeParcelReader.createByteArray(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new BrowserPublicKeyCredentialCreationOptions(r4, r5, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new BrowserPublicKeyCredentialCreationOptions[r3];
    }
}
