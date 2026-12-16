package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zad implements zah {
    final /* synthetic */ FrameLayout zaa;
    final /* synthetic */ LayoutInflater zab;
    final /* synthetic */ ViewGroup zac;
    final /* synthetic */ Bundle zad;
    final /* synthetic */ DeferredLifecycleHelper zae;

    zad(DeferredLifecycleHelper r3, FrameLayout r4, LayoutInflater r5, ViewGroup r6, Bundle r7) {
        this.zaa = r4;
        this.zab = r5;
        this.zac = r6;
        this.zad = r7;
        Objects.requireNonNull(r3);
        this.zae = r3;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r5) {
        FrameLayout r6 = this.zaa;
        r6.removeAllViews();
        r6.addView(this.zae.zaa().onCreateView(this.zab, this.zac, this.zad));
    }
}
