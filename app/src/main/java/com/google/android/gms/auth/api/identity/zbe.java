package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zbe implements Parcelable.Creator {
    public zbe() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r3 = SafeParcelReader.validateObjectHeader(r10);
        String r4 = null;
        String r5 = null;
        String r6 = null;
        ArrayList<String> r7 = null;
        GoogleSignInAccount r8 = null;
        PendingIntent r9 = null;
    L4:
        if (r10.dataPosition() >= r3) goto L14;
        int r11 = SafeParcelReader.readHeader(r10);
        switch(SafeParcelReader.getFieldId(r11)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r9 = (PendingIntent) SafeParcelReader.createParcelable(r10, r11, PendingIntent.CREATOR);
        goto L4
    L9:
        r8 = (GoogleSignInAccount) SafeParcelReader.createParcelable(r10, r11, GoogleSignInAccount.CREATOR);
        goto L4
    L10:
        r7 = SafeParcelReader.createStringList(r10, r11);
        goto L4
    L11:
        r6 = SafeParcelReader.createString(r10, r11);
        goto L4
    L12:
        r5 = SafeParcelReader.createString(r10, r11);
        goto L4
    L13:
        r4 = SafeParcelReader.createString(r10, r11);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r10, r11);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r10, r3);
        return new AuthorizationResult(r4, r5, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new AuthorizationResult[r3];
    }
}
