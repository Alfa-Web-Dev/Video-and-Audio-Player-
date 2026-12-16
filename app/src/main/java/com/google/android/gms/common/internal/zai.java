package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* JADX INFO: loaded from: classes3.dex */
final class zai extends zaj {
    final /* synthetic */ Intent zaa;
    final /* synthetic */ LifecycleFragment zab;

    zai(Intent r3, LifecycleFragment r4, int r5) {
        this.zaa = r3;
        this.zab = r4;
    }

    @Override // com.google.android.gms.common.internal.zaj
    public final void zaa() {
        Intent r3 = this.zaa;
        if (r3 == null) goto L6;
        this.zab.startActivityForResult(r3, 2);
        return;
    }
}
