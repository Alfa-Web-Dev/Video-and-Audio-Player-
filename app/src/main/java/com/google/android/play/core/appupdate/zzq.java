package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: loaded from: classes4.dex */
final class zzq extends zzo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzr f34284e;

    zzq(zzr r3, TaskCompletionSource r4, String r5) {
        this.f34284e = r3;
        super(r3, new com.google.android.play.core.appupdate.internal.zzm("OnRequestInstallCallback"), r4);
        this.f34283d = r5;
    }

    @Override // com.google.android.play.core.appupdate.zzo, com.google.android.play.core.appupdate.internal.zzh
    public final void a(Bundle r4) {
        super.a(r4);
        if (zzr.a(r4) == 0) goto L6;
        this.f34281b.trySetException(new InstallException(zzr.a(r4)));
        return;
    L6:
        this.f34281b.trySetResult(zzr.f(this.f34284e, r4, this.f34283d));
    }
}
