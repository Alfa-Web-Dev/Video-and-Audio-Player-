package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zax implements Parcelable.Creator {
    public zax() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r3 = SafeParcelReader.validateObjectHeader(r9);
        Account r4 = null;
        int r5 = 0;
        int r6 = 0;
        GoogleSignInAccount r7 = null;
    L4:
        if (r9.dataPosition() >= r3) goto L18;
        int r8 = SafeParcelReader.readHeader(r9);
        int r10 = SafeParcelReader.getFieldId(r8);
        if (r10 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L8:
        if (r10 != 2) goto L10;
        r4 = (Account) SafeParcelReader.createParcelable(r9, r8, Account.CREATOR);
        goto L4
    L10:
        if (r10 != 3) goto L12;
        r6 = SafeParcelReader.readInt(r9, r8);
        goto L4
    L12:
        if (r10 != 4) goto L13;
        r7 = (GoogleSignInAccount) SafeParcelReader.createParcelable(r9, r8, GoogleSignInAccount.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r8);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r3);
        return new zaw(r5, r4, r6, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zaw[r3];
    }
}
