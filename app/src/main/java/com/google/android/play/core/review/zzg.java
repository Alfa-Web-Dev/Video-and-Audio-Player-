package com.google.android.play.core.review;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzt;

/* JADX INFO: loaded from: classes4.dex */
class zzg extends com.google.android.play.core.review.internal.zzg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.play.core.review.internal.zzi f34638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TaskCompletionSource f34639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzi f34640c;

    zzg(zzi r3, com.google.android.play.core.review.internal.zzi r4, TaskCompletionSource r5) {
        this.f34640c = r3;
        this.f34638a = r4;
        this.f34639b = r5;
    }

    @Override // com.google.android.play.core.review.internal.zzh
    public void zzb(Bundle r3) {
        zzt r4 = this.f34640c.f34643a;
        if (r4 == null) goto L5;
        r4.r(this.f34639b);
    L5:
        this.f34638a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
