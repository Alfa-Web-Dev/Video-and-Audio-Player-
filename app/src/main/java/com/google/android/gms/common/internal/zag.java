package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zag extends zaj {
    final /* synthetic */ Intent zaa;
    final /* synthetic */ Activity zab;
    final /* synthetic */ int zac;

    zag(Intent r3, Activity r4, int r5) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
    }

    @Override // com.google.android.gms.common.internal.zaj
    public final void zaa() {
        Intent r3 = this.zaa;
        if (r3 == null) goto L6;
        this.zab.startActivityForResult(r3, this.zac);
        return;
    }
}
