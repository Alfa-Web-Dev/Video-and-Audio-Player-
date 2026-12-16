package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class TopicsSyncTask implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f44311f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f44312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f44313h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Metadata f44315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerManager.WakeLock f44316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TopicsSubscriber f44317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f44318e;

    @VisibleForTesting
    class ConnectivityChangeReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TopicsSyncTask f44319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TopicsSyncTask f44320b;

        public ConnectivityChangeReceiver(TopicsSyncTask r3, TopicsSyncTask r4) {
            this.f44320b = r3;
            this.f44319a = r4;
        }

        public void a() {
            if (TopicsSyncTask.b() == false) goto L5;
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        L5:
            TopicsSyncTask.d(this.f44320b).registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context r4, Intent r5) {
            monitor-enter(this);
            TopicsSyncTask r6 = this.f44319a;     // Catch: Throwable -> L14
            if (r6 != null) goto L8;
            monitor-exit(this);
            return;
        L8:
            if (TopicsSyncTask.a(r6) == true) goto L12;
            monitor-exit(this);
            return;
        L12:
            if (TopicsSyncTask.b() == false) goto L16;
            Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");     // Catch: Throwable -> L14
        L16:
            TopicsSyncTask.c(this.f44319a).l(this.f44319a, 0);     // Catch: Throwable -> L14
            r4.unregisterReceiver(this);     // Catch: Throwable -> L14
            this.f44319a = null;     // Catch: Throwable -> L14
            monitor-exit(this);
            return;
        L14:
            th = move-exception;
            throw th;
        }
    }

    static {
        f44311f = new Object();
    }

    TopicsSyncTask(TopicsSubscriber r3, Context r4, Metadata r5, long r6) {
        this.f44317d = r3;
        this.f44314a = r4;
        this.f44318e = r6;
        this.f44315b = r5;
        this.f44316c = ((PowerManager) r4.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    static /* synthetic */ boolean a(TopicsSyncTask r3) {
        return r3.i();
    }

    static /* synthetic */ boolean b() {
        return j();
    }

    static /* synthetic */ TopicsSubscriber c(TopicsSyncTask r3) {
        return r3.f44317d;
    }

    static /* synthetic */ Context d(TopicsSyncTask r3) {
        return r3.f44314a;
    }

    private static String e(String r3) {
        return "Missing Permission: " + r3 + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context r3) {
        Object r4 = f44311f;
        monitor-enter(r4);
        Boolean r5 = f44313h;     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        boolean r6 = g(r3, "android.permission.ACCESS_NETWORK_STATE", r5);     // Catch: Throwable -> L7
    L10:
        Boolean r7 = Boolean.valueOf(r6);     // Catch: Throwable -> L7
        f44313h = r7;     // Catch: Throwable -> L7
        boolean r8 = r7.booleanValue();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r8;
    L9:
        r6 = r5.booleanValue();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    private static boolean g(Context r3, String r4, Boolean r5) {
        if (r5 == null) goto L6;
        return r5.booleanValue();
    L6:
        if (r3.checkCallingOrSelfPermission(r4) != 0) goto L8;
        boolean r6 = true;
    L9:
        if (r6 == false) goto L11;
    L13:
        return r6;
    L11:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L13;
        Log.d("FirebaseMessaging", e(r4));
        goto L13
    L8:
        r6 = false;
        goto L9
    }

    private static boolean h(Context r3) {
        Object r4 = f44311f;
        monitor-enter(r4);
        Boolean r5 = f44312g;     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        boolean r6 = g(r3, "android.permission.WAKE_LOCK", r5);     // Catch: Throwable -> L7
    L10:
        Boolean r7 = Boolean.valueOf(r6);     // Catch: Throwable -> L7
        f44312g = r7;     // Catch: Throwable -> L7
        boolean r8 = r7.booleanValue();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r8;
    L9:
        r6 = r5.booleanValue();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    private synchronized boolean i() {
        monitor-enter(this);
        ConnectivityManager r3 = (ConnectivityManager) this.f44314a.getSystemService("connectivity");     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Throwable -> L6
    L9:
        if (r4 == null) goto L13;
        if (r4.isConnected() == false) goto L13;
        boolean r5 = true;
    L14:
        monitor-exit(this);
        return r5;
    L13:
        r5 = false;
        goto L14
    L8:
        r4 = null;
    L6:
        th = move-exception;
        throw th;
    }

    private static boolean j() {
        if (Log.isLoggable("FirebaseMessaging", 3) == true) goto L6;
        return false;
    L6:
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (h(this.f44314a) == false) goto L57;
        this.f44316c.acquire(Constants.f44213a);
    L57:
        this.f44317d.n(true);     // Catch: Throwable -> L15 IOException -> L17
        if (this.f44315b.g() == true) goto L20;
        this.f44317d.n(false);     // Catch: Throwable -> L15 IOException -> L17
        if (h(this.f44314a) == false) goto L58;
        this.f44316c.release();     // Catch: RuntimeException -> L13
        return;
    L13:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        return;
    L58:
        return;
    L20:
        if (f(this.f44314a) == false) goto L31;
        if (i() == true) goto L31;
        new ConnectivityChangeReceiver(this, this).a();     // Catch: Throwable -> L15 IOException -> L17
        if (h(this.f44314a) == false) goto L59;
        this.f44316c.release();     // Catch: RuntimeException -> L28
        return;
    L28:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        return;
    L59:
        return;
    L31:
        if (this.f44317d.r() == false) goto L33;
        this.f44317d.n(false);     // Catch: Throwable -> L15 IOException -> L17
    L35:
        if (h(this.f44314a) == false) goto L60;
        this.f44316c.release();     // Catch: RuntimeException -> L38
        return;
    L60:
        return;
    L33:
        this.f44317d.s(this.f44318e);     // Catch: Throwable -> L15 IOException -> L17
    L15:
        th = move-exception;
        if (h(this.f44314a) == true) goto L50;
    L49:
        throw th;
    L50:
        this.f44316c.release();     // Catch: RuntimeException -> L48
    L48:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
    L17:
        e = move-exception;
        Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());     // Catch: Throwable -> L15
        this.f44317d.n(false);     // Catch: Throwable -> L15
        if (h(this.f44314a) == false) goto L62;
        this.f44316c.release();     // Catch: RuntimeException -> L38
        return;
    L62:
        return;
    L38:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
    }
}
