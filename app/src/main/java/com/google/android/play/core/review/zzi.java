package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.internal.zzt;
import com.google.android.play.core.review.internal.zzw;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public final class zzi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.play.core.review.internal.zzi f34642c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    zzt f34643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34644b;

    static {
        f34642c = new com.google.android.play.core.review.internal.zzi("ReviewService");
    }

    public zzi(Context r11) {
        this.f34644b = r11.getPackageName();
        if (zzw.a(r11) == false) goto L6;
        Intent r6 = new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending");
        this.f34643a = new zzt(r11, f34642c, "com.google.android.finsky.inappreviewservice.InAppReviewService", r6, zze.f34635a, null, null);
        return;
    }

    static /* bridge */ /* synthetic */ com.google.android.play.core.review.internal.zzi b() {
        return f34642c;
    }

    static /* bridge */ /* synthetic */ String c(zzi r3) {
        return r3.f34644b;
    }

    public final Task a() {
        com.google.android.play.core.review.internal.zzi r3 = f34642c;
        r3.d("requestInAppReview (%s)", new Object[]{this.f34644b});
        if (this.f34643a != null) goto L6;
        r3.b("Play Store app is either not installed or not the official version", new Object[0]);
        return Tasks.forException(new ReviewException(-1));
    L6:
        TaskCompletionSource r4 = new TaskCompletionSource();
        this.f34643a.p(new zzf(this, r4, r4), r4);
        return r4.getTask();
    }
}
