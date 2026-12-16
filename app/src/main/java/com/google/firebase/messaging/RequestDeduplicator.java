package com.google.firebase.messaging;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
class RequestDeduplicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f44269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f44270b;

    interface GetTokenRequest {
        Task start();
    }

    RequestDeduplicator(Executor r3) {
        this.f44270b = new ArrayMap();
        this.f44269a = r3;
    }

    public static /* synthetic */ Task a(RequestDeduplicator r3, String r4, Task r5) {
        monitor-enter(r3);
        r3.f44270b.remove(r4);     // Catch: Throwable -> L6
        monitor-exit(r3);     // Catch: Throwable -> L6
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized Task b(final String r4, GetTokenRequest r5) {
        monitor-enter(this);
        Task r3 = (Task) this.f44270b.get(r4);     // Catch: Throwable -> L9
        if (r3 == null) goto L14;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L11;
        Log.d("FirebaseMessaging", "Joining ongoing request for: " + r4);     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
        return r3;
    L14:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L16;
        Log.d("FirebaseMessaging", "Making new request for: " + r4);     // Catch: Throwable -> L9
    L16:
        Task r6 = r5.start().continueWithTask(this.f44269a, new b0(this, r4));     // Catch: Throwable -> L9
        this.f44270b.put(r4, r6);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r6;
    L9:
        th = move-exception;
        throw th;
    }
}
