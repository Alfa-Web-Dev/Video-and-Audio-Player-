package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zan extends zabr {
    final /* synthetic */ Dialog zaa;
    final /* synthetic */ zao zab;

    zan(zao r3, Dialog r4) {
        this.zaa = r4;
        Objects.requireNonNull(r3);
        this.zab = r3;
    }

    @Override // com.google.android.gms.common.api.internal.zabr
    public final void zaa() {
        this.zab.zaa.zag();
        Dialog r3 = this.zaa;
        if (r3.isShowing() == false) goto L6;
        r3.dismiss();
        return;
    }
}
