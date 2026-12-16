package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
class WithinAppServiceBinder extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntentHandler f44324a;

    interface IntentHandler {
        Task a(Intent r3);
    }

    WithinAppServiceBinder(IntentHandler r3) {
        this.f44324a = r3;
    }

    public static /* synthetic */ void a(WithinAppServiceConnection.BindRequest r3, Task r4) {
        r3.d();
    }

    void b(final WithinAppServiceConnection.BindRequest r4) {
        if (Binder.getCallingUid() != Process.myUid()) goto L10;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L7;
        Log.d("FirebaseMessaging", "service received new intent via bind strategy");
    L7:
        this.f44324a.a(r4.f44331a).addOnCompleteListener(new androidx.media3.exoplayer.dash.offline.b(), new f0(r4));
        return;
    L10:
        throw new SecurityException("Binding only allowed within app");
    }
}
