package com.google.android.gms.dynamic;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zag implements zah {
    final /* synthetic */ DeferredLifecycleHelper zaa;

    zag(DeferredLifecycleHelper r3) {
        Objects.requireNonNull(r3);
        this.zaa = r3;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 5;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r3) {
        this.zaa.zaa().onResume();
    }
}
