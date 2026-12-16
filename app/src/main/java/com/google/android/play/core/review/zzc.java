package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzc extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f34632a;

    zzc(zzd r3, Handler r4, TaskCompletionSource r5) {
        this.f34632a = r5;
        super(r4);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r3, Bundle r4) {
        this.f34632a.trySetResult(null);
    }
}
