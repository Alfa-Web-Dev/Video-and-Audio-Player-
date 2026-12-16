package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class WithinAppServiceConnection implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f44326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f44327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue f44328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WithinAppServiceBinder f44329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44330f;

    static class BindRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f44331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TaskCompletionSource f44332b;

        BindRequest(Intent r3) {
            this.f44332b = new TaskCompletionSource();
            this.f44331a = r3;
        }

        public static /* synthetic */ void a(ScheduledFuture r3, Task r4) {
            r3.cancel(false);
        }

        public static /* synthetic */ void b(BindRequest r3) {
            r3.getClass();
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + r3.f44331a.getAction() + " finishing.");
            r3.d();
        }

        void c(ScheduledExecutorService r5) {
            final ScheduledFuture<?> r3 = r5.schedule(new g0(this), 20, TimeUnit.SECONDS);
            e().addOnCompleteListener(r5, new h0(r3));
        }

        void d() {
            this.f44332b.trySetResult(null);
        }

        Task e() {
            return this.f44332b.getTask();
        }
    }

    WithinAppServiceConnection(Context r3, String r4) {
        this(r3, r4, a());
    }

    private static ScheduledThreadPoolExecutor a() {
        ScheduledThreadPoolExecutor r3 = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection"));
        r3.setKeepAliveTime(40, TimeUnit.SECONDS);
        r3.allowCoreThreadTimeOut(true);
        return r3;
    }

    private void b() {
    L3:
        if (this.f44328d.isEmpty() == true) goto L5;
        ((BindRequest) this.f44328d.poll()).d();
        goto L3
    }

    private synchronized void c() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L9;
        Log.d("FirebaseMessaging", "flush queue called");     // Catch: Throwable -> L6
    L9:
        if (this.f44328d.isEmpty() == true) goto L24;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L13;
        Log.d("FirebaseMessaging", "found intent to be delivered");     // Catch: Throwable -> L6
    L13:
        WithinAppServiceBinder r3 = this.f44329e;     // Catch: Throwable -> L6
        if (r3 == null) goto L21;
        if (r3.isBinderAlive() == false) goto L21;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L20;
        Log.d("FirebaseMessaging", "binder is alive, sending the intent.");     // Catch: Throwable -> L6
    L20:
        BindRequest r4 = (BindRequest) this.f44328d.poll();     // Catch: Throwable -> L6
        this.f44329e.b(r4);     // Catch: Throwable -> L6
    L21:
        e();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L24:
        monitor-exit(this);
    }

    private void e() {
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L6;
        StringBuilder r3 = new StringBuilder();
        r3.append("binder is dead. start connection? ");
        r3.append(!this.f44330f);
        Log.d("FirebaseMessaging", r3.toString());
    L6:
        if (this.f44330f == true) goto L20;
        this.f44330f = true;
    L14:
        e = move-exception;
        Log.e("FirebaseMessaging", "Exception while binding the service", e);
    L16:
        this.f44330f = false;
        b();
        return;
    L10:
        if (ConnectionTracker.getInstance().bindService(this.f44325a, this.f44326b, this, 65) == false) goto L12;
        return;
    L12:
        Log.e("FirebaseMessaging", "binding to the service failed");     // Catch: SecurityException -> L14
        goto L16
    }

    synchronized Task d(Intent r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L8;
        Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");     // Catch: Throwable -> L6
    L8:
        BindRequest r4 = new BindRequest(r3);     // Catch: Throwable -> L6
        r4.c(this.f44327c);     // Catch: Throwable -> L6
        this.f44328d.add(r4);     // Catch: Throwable -> L6
        c();     // Catch: Throwable -> L6
        Task r5 = r4.e();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName r4, IBinder r5) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L8;
        Log.d("FirebaseMessaging", "onServiceConnected: " + r4);     // Catch: Throwable -> L6
    L8:
        this.f44330f = false;     // Catch: Throwable -> L6
        if ((r5 instanceof WithinAppServiceBinder) == true) goto L13;
        Log.e("FirebaseMessaging", "Invalid service connection: " + r5);     // Catch: Throwable -> L6
        b();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L13:
        this.f44329e = (WithinAppServiceBinder) r5;     // Catch: Throwable -> L6
        c();     // Catch: Throwable -> L6
        monitor-exit(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r4) {
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L5;
        Log.d("FirebaseMessaging", "onServiceDisconnected: " + r4);
    L5:
        c();
    }

    WithinAppServiceConnection(Context r3, String r4, ScheduledExecutorService r5) {
        this.f44328d = new ArrayDeque();
        this.f44330f = false;
        Context r6 = r3.getApplicationContext();
        this.f44325a = r6;
        this.f44326b = new Intent(r4).setPackage(r6.getPackageName());
        this.f44327c = r5;
    }
}
