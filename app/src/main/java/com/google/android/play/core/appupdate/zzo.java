package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
class zzo extends com.google.android.play.core.appupdate.internal.zzg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.play.core.appupdate.internal.zzm f34280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TaskCompletionSource f34281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzr f34282c;

    zzo(zzr r3, com.google.android.play.core.appupdate.internal.zzm r4, TaskCompletionSource r5) {
        this.f34282c = r3;
        this.f34280a = r4;
        this.f34281b = r5;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzh
    public void a(Bundle r3) {
        this.f34282c.f34287a.u(this.f34281b);
        this.f34280a.d("onRequestInfo", new Object[0]);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzh
    public void zzb(Bundle r3) {
        this.f34282c.f34287a.u(this.f34281b);
        this.f34280a.d("onCompleteUpdate", new Object[0]);
    }
}
