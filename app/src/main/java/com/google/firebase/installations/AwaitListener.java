package com.google.firebase.installations;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
final class AwaitListener implements OnCompleteListener<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f44068a;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task<Void> r3) {
        this.f44068a.countDown();
    }
}
