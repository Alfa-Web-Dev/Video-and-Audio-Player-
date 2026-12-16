package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
class RequestDeduplicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f44042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f44043b;

    interface GetTokenRequest {
        Task start();
    }

    RequestDeduplicator(Executor r3) {
        this.f44043b = new ArrayMap();
        this.f44042a = r3;
    }

    synchronized Task a(String r3, String r4, GetTokenRequest r5) {
        monitor-enter(this);
        final Pair r6 = new Pair(r3, r4);     // Catch: Throwable -> L9
        Task r7 = (Task) this.f44043b.get(r6);     // Catch: Throwable -> L9
        if (r7 == null) goto L14;
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L11;
        String r8 = String.valueOf(r6);     // Catch: Throwable -> L9
        StringBuilder r9 = new StringBuilder(r8.length() + 29);     // Catch: Throwable -> L9
        r9.append("Joining ongoing request for: ");     // Catch: Throwable -> L9
        r9.append(r8);     // Catch: Throwable -> L9
        Log.d("FirebaseInstanceId", r9.toString());     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
        return r7;
    L14:
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L16;
        String r10 = String.valueOf(r6);     // Catch: Throwable -> L9
        StringBuilder r11 = new StringBuilder(r10.length() + 24);     // Catch: Throwable -> L9
        r11.append("Making new request for: ");     // Catch: Throwable -> L9
        r11.append(r10);     // Catch: Throwable -> L9
        Log.d("FirebaseInstanceId", r11.toString());     // Catch: Throwable -> L9
    L16:
        Task r12 = r5.start().continueWithTask(this.f44042a, new RequestDeduplicator$$Lambda$0(this, r6));     // Catch: Throwable -> L9
        this.f44043b.put(r6, r12);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r12;
    L9:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ Task b(Pair r3, Task r4) {
        monitor-enter(this);
        this.f44043b.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r4;
    L6:
        th = move-exception;
        throw th;
    }
}
