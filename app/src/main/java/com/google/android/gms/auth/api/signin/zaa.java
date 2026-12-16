package com.google.android.gms.auth.api.signin;

import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zaa implements Comparator {
    static final /* synthetic */ zaa zaa = null;

    static {
        zaa = new zaa();
    }

    private /* synthetic */ zaa() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r3, Object r4) {
        Parcelable.Creator<GoogleSignInAccount> r5 = GoogleSignInAccount.CREATOR;
        return ((Scope) r3).getScopeUri().compareTo(((Scope) r4).getScopeUri());
    }
}
