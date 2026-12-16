package com.google.android.gms.dynamic;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zaa implements OnDelegateCreatedListener {
    final /* synthetic */ DeferredLifecycleHelper zaa;

    zaa(DeferredLifecycleHelper r3) {
        Objects.requireNonNull(r3);
        this.zaa = r3;
    }

    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public final void onDelegateCreated(LifecycleDelegate r4) {
        DeferredLifecycleHelper r3 = this.zaa;
        r3.zab(r4);
        Iterator r5 = r3.zad().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((zah) r5.next()).zab(r3.zaa());
        goto L4
    L6:
        r3.zad().clear();
        r3.zac(null);
    }
}
