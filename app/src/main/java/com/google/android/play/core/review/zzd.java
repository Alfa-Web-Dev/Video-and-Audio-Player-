package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public final class zzd implements ReviewManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzi f34633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f34634b;

    zzd(zzi r3) {
        this.f34634b = new Handler(Looper.getMainLooper());
        this.f34633a = r3;
    }

    @Override // com.google.android.play.core.review.ReviewManager
    public final Task a() {
        return this.f34633a.a();
    }

    @Override // com.google.android.play.core.review.ReviewManager
    public final Task b(Activity r4, ReviewInfo r5) {
        if (r5.b() == true) goto L5;
        Intent r3 = new Intent(r4, PlayCoreDialogWrapperActivity.class);
        r3.putExtra("confirmation_intent", r5.a());
        r3.putExtra("window_flags", r4.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource r6 = new TaskCompletionSource();
        r3.putExtra("result_receiver", new zzc(this, this.f34634b, r6));
        r4.startActivity(r3);
        return r6.getTask();
    L5:
        return Tasks.forResult(null);
    }
}
