package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzh extends zzg {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f34641d;

    zzh(zzi r3, TaskCompletionSource r4, String r5) {
        super(r3, new com.google.android.play.core.review.internal.zzi("OnRequestInstallCallback"), r4);
        this.f34641d = r5;
    }

    @Override // com.google.android.play.core.review.zzg, com.google.android.play.core.review.internal.zzh
    public final void zzb(Bundle r4) {
        super.zzb(r4);
        PendingIntent r3 = (PendingIntent) r4.get("confirmation_intent");
        boolean r5 = r4.getBoolean("is_review_no_op");
        this.f34639b.trySetResult(new zza(r3, r5));
    }
}
