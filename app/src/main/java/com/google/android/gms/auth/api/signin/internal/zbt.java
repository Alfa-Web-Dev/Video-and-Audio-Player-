package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.util.UidVerifier;

/* JADX INFO: loaded from: classes3.dex */
public final class zbt extends zbo {
    private final Context zba;

    public zbt(Context r3) {
        this.zba = r3;
    }

    private final void zbd() {
        if (UidVerifier.isGooglePlayServicesUid(this.zba, Binder.getCallingUid()) == false) goto L6;
        return;
    L6:
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zbp
    public final void zbb() {
        zbd();
        zbn.zbc(this.zba).zbd();
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zbp
    public final void zbc() {
        zbd();
        Storage r3 = Storage.getInstance(this.zba);
        GoogleSignInAccount r4 = r3.getSavedDefaultGoogleSignInAccount();
        GoogleSignInOptions r5 = GoogleSignInOptions.DEFAULT_SIGN_IN;
        if (r4 == null) goto L5;
        r5 = r3.getSavedDefaultGoogleSignInOptions();
    L5:
        GoogleSignInClient r6 = GoogleSignIn.getClient(this.zba, r5);
        if (r4 == null) goto L9;
        r6.revokeAccess();
        return;
    L9:
        r6.signOut();
    }
}
