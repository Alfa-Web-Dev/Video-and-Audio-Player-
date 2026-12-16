package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzba extends zzbb {
    zzba(zzbc r3, TaskCompletionSource r4) {
        super(r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void C(int r3, Bundle r4) {
        super.C(r3, r4);
        this.f34888a.trySetResult(Integer.valueOf(r3));
    }
}
