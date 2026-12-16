package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* JADX INFO: loaded from: classes3.dex */
final class zaab extends zag {
    private final ListenerHolder zaa;

    public zaab(ListenerHolder r3) {
        this.zaa = r3;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zah
    public final void zab(ModuleInstallStatusUpdate r3) {
        zaaa r4 = new zaaa(this, r3);
        this.zaa.notifyListener(r4);
    }
}
