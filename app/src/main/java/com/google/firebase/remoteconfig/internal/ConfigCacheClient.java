package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import androidx.annotation.AnyThread;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
@AnyThread
public class ConfigCacheClient {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f44514d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f44515e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f44516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConfigStorageClient f44517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Task f44518c;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.ConfigCacheClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class AwaitListener<TResult> implements OnSuccessListener<TResult>, OnFailureListener, OnCanceledListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f44519a;

        private AwaitListener() {
            this.f44519a = new CountDownLatch(1);
        }

        public boolean a(long r3, TimeUnit r4) {
            return this.f44519a.await(r3, r4);
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public void onCanceled() {
            this.f44519a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception r3) {
            this.f44519a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(Object r3) {
            this.f44519a.countDown();
        }

        /* synthetic */ AwaitListener(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        f44514d = new HashMap();
        f44515e = new androidx.media3.exoplayer.dash.offline.b();
    }

    private ConfigCacheClient(Executor r3, ConfigStorageClient r4) {
        this.f44516a = r3;
        this.f44517b = r4;
        this.f44518c = null;
    }

    public static /* synthetic */ Task a(ConfigCacheClient r3, boolean r4, ConfigContainer r5, Void r6) {
        if (r4 == false) goto L4;
        r3.k(r5);
    L6:
        return Tasks.forResult(r5);
    L4:
        r3.getClass();
        goto L6
    }

    public static /* synthetic */ Void b(ConfigCacheClient r3, ConfigContainer r4) {
        return r3.f44517b.e(r4);
    }

    private static Object c(Task r3, long r4, TimeUnit r5) {
        AwaitListener r6 = new AwaitListener(null);
        Executor r7 = f44515e;
        r3.addOnSuccessListener(r7, r6);
        r3.addOnFailureListener(r7, r6);
        r3.addOnCanceledListener(r7, r6);
        if (r6.a(r4, r5) == false) goto L11;
        if (r3.isSuccessful() == false) goto L9;
        return r3.getResult();
    L9:
        throw new ExecutionException(r3.getException());
    L11:
        throw new TimeoutException("Task await timed out.");
    }

    public static synchronized ConfigCacheClient h(Executor r4, ConfigStorageClient r5) {
        monitor-enter(ConfigCacheClient.class);
        String r3 = r5.b();     // Catch: Throwable -> L7
        Map r6 = f44514d;     // Catch: Throwable -> L7
        if (r6.containsKey(r3) == true) goto L9;
        r6.put(r3, new ConfigCacheClient(r4, r5));     // Catch: Throwable -> L7
    L9:
        ConfigCacheClient r7 = (ConfigCacheClient) r6.get(r3);     // Catch: Throwable -> L7
        monitor-exit(ConfigCacheClient.class);
        return r7;
    L7:
        th = move-exception;
        throw th;
    }

    private synchronized void k(ConfigContainer r3) {
        monitor-enter(this);
        this.f44518c = Tasks.forResult(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void d() {
        monitor-enter(this);
        this.f44518c = Tasks.forResult(null);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.f44517b.a();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized Task e() {
        monitor-enter(this);
        Task r3 = this.f44518c;     // Catch: Throwable -> L10
        if (r3 != null) goto L6;
    L12:
        Executor r4 = this.f44516a;     // Catch: Throwable -> L10
        final ConfigStorageClient r5 = this.f44517b;     // Catch: Throwable -> L10
        Objects.requireNonNull(r5);     // Catch: Throwable -> L10
        this.f44518c = Tasks.call(r4, new b(r5));     // Catch: Throwable -> L10
    L13:
        Task r6 = this.f44518c;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r6;
    L6:
        if (r3.isComplete() == false) goto L13;
        if (this.f44518c.isSuccessful() == true) goto L13;
    L10:
        th = move-exception;
        throw th;
    }

    public ConfigContainer f() {
        return g(5);
    }

    ConfigContainer g(long r3) {
        monitor-enter(this);
        Task r4 = this.f44518c;     // Catch: Throwable -> L10
        if (r4 != null) goto L6;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L10
        return (ConfigContainer) c(e(), r3, TimeUnit.SECONDS);
    L19:
        e = move-exception;
        Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e);
        return null;
    L6:
        if (r4.isSuccessful() == false) goto L12;
        ConfigContainer r5 = (ConfigContainer) this.f44518c.getResult();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public Task i(ConfigContainer r3) {
        return j(r3, true);
    }

    public Task j(final ConfigContainer r4, final boolean r5) {
        return Tasks.call(this.f44516a, new c(this, r4)).onSuccessTask(this.f44516a, new d(this, r5, r4));
    }
}
