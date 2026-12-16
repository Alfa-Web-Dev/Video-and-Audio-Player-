package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zab implements zah {
    final /* synthetic */ Activity zaa;
    final /* synthetic */ Bundle zab;
    final /* synthetic */ Bundle zac;
    final /* synthetic */ DeferredLifecycleHelper zad;

    zab(DeferredLifecycleHelper r3, Activity r4, Bundle r5, Bundle r6) {
        this.zaa = r4;
        this.zab = r5;
        this.zac = r6;
        Objects.requireNonNull(r3);
        this.zad = r3;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 0;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r4) {
        this.zad.zaa().onInflate(this.zaa, this.zab, this.zac);
    }
}
