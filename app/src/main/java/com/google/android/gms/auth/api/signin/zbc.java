package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zbc implements Parcelable.Creator {
    public zbc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        String r4 = "";
        GoogleSignInAccount r5 = null;
        String r6 = "";
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 4) goto L8;
        r4 = SafeParcelReader.createString(r8, r7);
        goto L4
    L8:
        if (r9 != 7) goto L10;
        r5 = (GoogleSignInAccount) SafeParcelReader.createParcelable(r8, r7, GoogleSignInAccount.CREATOR);
        goto L4
    L10:
        if (r9 != 8) goto L11;
        r6 = SafeParcelReader.createString(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new SignInAccount(r4, r5, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new SignInAccount[r3];
    }
}
