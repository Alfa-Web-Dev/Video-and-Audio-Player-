package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zze extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f34261a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r3, Bundle r4) {
        if (r3 != 1) goto L5;
        this.f34261a.trySetResult(-1);
        return;
    L5:
        if (r3 == 2) goto L8;
        this.f34261a.trySetResult(1);
        return;
    L8:
        this.f34261a.trySetResult(0);
    }
}
