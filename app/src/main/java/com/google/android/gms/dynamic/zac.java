package com.google.android.gms.dynamic;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zac implements zah {
    final /* synthetic */ Bundle zaa;
    final /* synthetic */ DeferredLifecycleHelper zab;

    zac(DeferredLifecycleHelper r3, Bundle r4) {
        this.zaa = r4;
        Objects.requireNonNull(r3);
        this.zab = r3;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 1;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r3) {
        this.zab.zaa().onCreate(this.zaa);
    }
}
