package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: loaded from: classes4.dex */
final class zzp extends zzo {
    zzp(zzr r3, TaskCompletionSource r4) {
        super(r3, new com.google.android.play.core.appupdate.internal.zzm("OnCompleteUpdateCallback"), r4);
    }

    @Override // com.google.android.play.core.appupdate.zzo, com.google.android.play.core.appupdate.internal.zzh
    public final void zzb(Bundle r3) {
        super.zzb(r3);
        if (zzr.a(r3) == 0) goto L6;
        this.f34281b.trySetException(new InstallException(zzr.a(r3)));
        return;
    L6:
        this.f34281b.trySetResult(null);
    }
}
