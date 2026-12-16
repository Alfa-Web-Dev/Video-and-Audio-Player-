package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class TopicsSubscriber {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f44302i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Metadata f44304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GmsRpc f44305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f44306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f44307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f44308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f44309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TopicsStore f44310h;

    static {
        f44302i = TimeUnit.HOURS.toSeconds(8);
    }

    private TopicsSubscriber(FirebaseMessaging r3, Metadata r4, TopicsStore r5, GmsRpc r6, Context r7, ScheduledExecutorService r8) {
        this.f44307e = new ArrayMap();
        this.f44309g = false;
        this.f44306d = r3;
        this.f44304b = r4;
        this.f44310h = r5;
        this.f44305c = r6;
        this.f44303a = r7;
        this.f44308f = r8;
    }

    public static /* synthetic */ TopicsSubscriber a(Context r7, ScheduledExecutorService r8, FirebaseMessaging r9, Metadata r10, GmsRpc r11) {
        return new TopicsSubscriber(r9, r10, TopicsStore.b(r7, r8), r11, r7, r8);
    }

    private void b(TopicOperation r4, TaskCompletionSource r5) {
        Map r3 = this.f44307e;
        monitor-enter(r3);
        String r6 = r4.e();     // Catch: Throwable -> L7
        if (this.f44307e.containsKey(r6) == false) goto L9;
        ArrayDeque r7 = (ArrayDeque) this.f44307e.get(r6);     // Catch: Throwable -> L7
    L10:
        r7.add(r5);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L9:
        ArrayDeque r8 = new ArrayDeque();     // Catch: Throwable -> L7
        this.f44307e.put(r6, r8);     // Catch: Throwable -> L7
        r7 = r8;
    L7:
        th = move-exception;
        throw th;
    }

    private static void c(Task r3) {
        Tasks.await(r3, 30, TimeUnit.SECONDS);     // Catch: Throwable -> L4 ExecutionException -> L7
        return;
    L4:
        e = move-exception;
        throw new IOException("SERVICE_NOT_AVAILABLE", e);
    L7:
        e = move-exception;
        Throwable r4 = e.getCause();
        if ((r4 instanceof IOException) == true) goto L17;
        if ((r4 instanceof RuntimeException) == false) goto L15;
        throw ((RuntimeException) r4);
    L15:
        throw new IOException(e);
    L17:
        throw ((IOException) r4);
    }

    private void d(String r3) {
        c(this.f44305c.l(this.f44306d.l(), r3));
    }

    private void e(String r3) {
        c(this.f44305c.m(this.f44306d.l(), r3));
    }

    static Task f(final FirebaseMessaging r6, final Metadata r7, final GmsRpc r8, final Context r9, final ScheduledExecutorService r10) {
        return Tasks.call(r10, new d0(r9, r10, r6, r7, r8));
    }

    static boolean h() {
        if (Log.isLoggable("FirebaseMessaging", 3) == true) goto L6;
        return false;
    L6:
        return true;
    }

    private void j(TopicOperation r5) {
        Map r3 = this.f44307e;
        monitor-enter(r3);
        String r6 = r5.e();     // Catch: Throwable -> L8
        if (this.f44307e.containsKey(r6) == true) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        ArrayDeque r4 = (ArrayDeque) this.f44307e.get(r6);     // Catch: Throwable -> L8
        TaskCompletionSource r7 = (TaskCompletionSource) r4.poll();     // Catch: Throwable -> L8
        if (r7 == null) goto L14;
        r7.setResult(null);     // Catch: Throwable -> L8
    L14:
        if (r4.isEmpty() == false) goto L16;
        this.f44307e.remove(r6);     // Catch: Throwable -> L8
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void o() {
        if (i() == true) goto L6;
        s(0);
        return;
    }

    boolean g() {
        if (this.f44310h.c() == null) goto L6;
        return true;
    L6:
        return false;
    }

    synchronized boolean i() {
        monitor-enter(this);
        boolean r3 = this.f44309g;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    boolean k(TopicOperation r6) {
        String r3 = r6.b();     // Catch: IOException -> L14
        int r4 = r3.hashCode();     // Catch: IOException -> L14
        if (r4 == 83) goto L17;
        if (r4 != 85) goto L22;
        if (r3.equals("U") == false) goto L22;
        e(r6.c());     // Catch: IOException -> L14
        if (h() == false) goto L41;
        Log.d("FirebaseMessaging", "Unsubscribe from topic: " + r6.c() + " succeeded.");     // Catch: IOException -> L14
        return true;
    L41:
        return true;
    L22:
        if (h() == false) goto L45;
        Log.d("FirebaseMessaging", "Unknown topic operation" + r6 + ".");     // Catch: IOException -> L14
        return true;
    L45:
        return true;
    L17:
        if (r3.equals(ExifInterface.LATITUDE_SOUTH) == false) goto L22;
        d(r6.c());     // Catch: IOException -> L14
        if (h() == false) goto L43;
        Log.d("FirebaseMessaging", "Subscribe to topic: " + r6.c() + " succeeded.");     // Catch: IOException -> L14
        return true;
    L43:
        return true;
    L14:
        e = move-exception;
        if ("SERVICE_NOT_AVAILABLE".equals(e.getMessage()) == false) goto L29;
    L38:
        Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
        return false;
    L29:
        if ("INTERNAL_SERVER_ERROR".equals(e.getMessage()) == true) goto L38;
        if ("TOO_MANY_SUBSCRIBERS".equals(e.getMessage()) == true) goto L38;
        if (e.getMessage() != null) goto L37;
        Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
        return false;
    L37:
        throw e;
    }

    void l(Runnable r3, long r4) {
        this.f44308f.schedule(r3, r4, TimeUnit.SECONDS);
    }

    Task m(TopicOperation r3) {
        this.f44310h.a(r3);
        TaskCompletionSource r4 = new TaskCompletionSource();
        b(r3, r4);
        return r4.getTask();
    }

    synchronized void n(boolean r3) {
        monitor-enter(this);
        this.f44309g = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    void p() {
        if (g() == false) goto L6;
        o();
        return;
    }

    Task q(String r3) {
        Task r4 = m(TopicOperation.f(r3));
        p();
        return r4;
    }

    boolean r() {
    L2:
        monitor-enter(this);
        TopicOperation r3 = this.f44310h.c();     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        if (k(r3) == false) goto L16;
        this.f44310h.e(r3);
        j(r3);
        goto L2
    L16:
        return false;
    L6:
        if (h() == false) goto L11;
        Log.d("FirebaseMessaging", "topic sync succeeded");     // Catch: Throwable -> L8
    L11:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    }

    void s(long r11) {
        long r8 = Math.min(Math.max(30, 2 * r11), f44302i);
        l(new TopicsSyncTask(this, this.f44303a, this.f44304b, r8), r11);
        n(true);
    }
}
