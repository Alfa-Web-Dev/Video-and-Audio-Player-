package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zad extends com.google.android.gms.internal.base.zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean zaa(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L3;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        zag r7 = (zag) com.google.android.gms.internal.base.zac.zaa(r4, zag.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
    L11:
        r5.writeNoException();
        return true;
    L6:
        zak r8 = (zak) com.google.android.gms.internal.base.zac.zaa(r4, zak.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
        zab(r8);
        goto L11
    L7:
        Status r9 = (Status) com.google.android.gms.internal.base.zac.zaa(r4, Status.CREATOR);
        GoogleSignInAccount r10 = (GoogleSignInAccount) com.google.android.gms.internal.base.zac.zaa(r4, GoogleSignInAccount.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
        goto L11
    L8:
        Status r11 = (Status) com.google.android.gms.internal.base.zac.zaa(r4, Status.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
        goto L11
    L9:
        Status r12 = (Status) com.google.android.gms.internal.base.zac.zaa(r4, Status.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
        goto L11
    L10:
        ConnectionResult r13 = (ConnectionResult) com.google.android.gms.internal.base.zac.zaa(r4, ConnectionResult.CREATOR);
        zaa r14 = (zaa) com.google.android.gms.internal.base.zac.zaa(r4, zaa.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
        goto L11
    }
}
