package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zac implements Comparator {
    zac() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        return ((Scope) r3).getScopeUri().compareTo(((Scope) r4).getScopeUri());
    }
}
