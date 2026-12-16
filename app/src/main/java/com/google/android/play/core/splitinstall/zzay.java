package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzay extends zzbb {
    zzay(zzbc r3, TaskCompletionSource r4) {
        super(r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void E(int r3, Bundle r4) {
        super.E(r3, r4);
        this.f34888a.trySetResult(SplitInstallSessionState.n(r4));
    }
}
