package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zabc extends com.google.android.gms.internal.base.zao {
    final /* synthetic */ zabd zaa;

    zabc(zabd r3, Looper r4) {
        Objects.requireNonNull(r3);
        this.zaa = r3;
        super(r4);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        int r4 = r3.what;
        if (r4 != 1) goto L5;
        ((zabb) r3.obj).zab(this.zaa);
        return;
    L5:
        if (r4 == 2) goto L9;
        StringBuilder r5 = new StringBuilder(String.valueOf(r4).length() + 20);
        r5.append("Unknown message id: ");
        r5.append(r4);
        Log.w("GACStateManager", r5.toString());
        return;
    L9:
        throw ((RuntimeException) r3.obj);
    }
}
