package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zae implements View.OnClickListener {
    final /* synthetic */ Context zaa;
    final /* synthetic */ Intent zab;

    zae(Context r3, Intent r4) {
        this.zaa = r3;
        this.zab = r4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        this.zaa.startActivity(this.zab);     // Catch: ActivityNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
    }
}
