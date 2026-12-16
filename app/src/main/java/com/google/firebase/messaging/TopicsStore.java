package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class TopicsStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference f44298d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f44299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferencesQueue f44300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f44301c;

    private TopicsStore(SharedPreferences r3, Executor r4) {
        this.f44301c = r4;
        this.f44299a = r3;
    }

    public static synchronized TopicsStore b(Context r3, Executor r4) {
        monitor-enter(TopicsStore.class);
        WeakReference r5 = f44298d;     // Catch: Throwable -> L7
        if (r5 == null) goto L9;
        TopicsStore r6 = (TopicsStore) r5.get();     // Catch: Throwable -> L7
    L10:
        if (r6 != null) goto L12;
        r6 = new TopicsStore(r3.getSharedPreferences("com.google.android.gms.appid", 0), r4);     // Catch: Throwable -> L7
        r6.d();     // Catch: Throwable -> L7
        f44298d = new WeakReference(r6);     // Catch: Throwable -> L7
    L12:
        monitor-exit(TopicsStore.class);
        return r6;
    L9:
        r6 = null;
    L7:
        th = move-exception;
        throw th;
    }

    private synchronized void d() {
        monitor-enter(this);
        this.f44300b = SharedPreferencesQueue.d(this.f44299a, "topic_operation_queue", ",", this.f44301c);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean a(TopicOperation r3) {
        monitor-enter(this);
        boolean r4 = this.f44300b.b(r3.e());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized TopicOperation c() {
        monitor-enter(this);
        TopicOperation r3 = TopicOperation.a(this.f44300b.f());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean e(TopicOperation r3) {
        monitor-enter(this);
        boolean r4 = this.f44300b.g(r3.e());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }
}
