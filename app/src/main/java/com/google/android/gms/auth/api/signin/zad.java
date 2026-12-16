package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zad implements Parcelable.Creator {
    public zad() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r15) {
        int r3 = SafeParcelReader.validateObjectHeader(r15);
        ArrayList r5 = null;
        Account r6 = null;
        String r10 = null;
        String r11 = null;
        ArrayList r12 = null;
        String r13 = null;
        int r4 = 0;
        boolean r7 = false;
        boolean r8 = false;
        boolean r9 = false;
    L4:
        if (r15.dataPosition() >= r3) goto L18;
        int r14 = SafeParcelReader.readHeader(r15);
        switch(SafeParcelReader.getFieldId(r14)) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            default: goto L7;
        };
    L8:
        r13 = SafeParcelReader.createString(r15, r14);
        goto L4
    L9:
        r12 = SafeParcelReader.createTypedList(r15, r14, GoogleSignInOptionsExtensionParcelable.CREATOR);
        goto L4
    L10:
        r11 = SafeParcelReader.createString(r15, r14);
        goto L4
    L11:
        r10 = SafeParcelReader.createString(r15, r14);
        goto L4
    L12:
        r9 = SafeParcelReader.readBoolean(r15, r14);
        goto L4
    L13:
        r8 = SafeParcelReader.readBoolean(r15, r14);
        goto L4
    L14:
        r7 = SafeParcelReader.readBoolean(r15, r14);
        goto L4
    L15:
        r6 = (Account) SafeParcelReader.createParcelable(r15, r14, Account.CREATOR);
        goto L4
    L16:
        r5 = SafeParcelReader.createTypedList(r15, r14, Scope.CREATOR);
        goto L4
    L17:
        r4 = SafeParcelReader.readInt(r15, r14);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r15, r14);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r15, r3);
        return new GoogleSignInOptions(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new GoogleSignInOptions[r3];
    }
}
