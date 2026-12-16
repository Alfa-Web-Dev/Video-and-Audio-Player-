package com.mbridge.msdk.foundation.same.task;

import android.annotation.SuppressLint;
import android.content.Context;
import com.mbridge.msdk.foundation.tools.s0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ThreadPoolExecutor f54063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap<Long, com.mbridge.msdk.foundation.same.task.a> f54064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    WeakReference<Context> f54065c;

    class a implements com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.same.task.a f54066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a f54067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f54068c;

        a(b r3, com.mbridge.msdk.foundation.same.task.a r4, com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a r5) {
            this.f54068c = r3;
            this.f54066a = r4;
            this.f54067b = r5;
        }

        @Override // com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a
        public void a(com.mbridge.msdk.foundation.same.task.a.b r4) {
            if (r4 != com.mbridge.msdk.foundation.same.task.a.b.f54060d) goto L6;
            this.f54068c.f54064b.remove(Long.valueOf(this.f54066a.getId()));
        L13:
            com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a r3 = this.f54067b;
            if (r3 == null) goto L17;
            r3.a(r4);
            return;
        L17:
            return;
        L6:
            if (r4 != com.mbridge.msdk.foundation.same.task.a.b.f54061e) goto L9;
            this.f54068c.f54064b.remove(Long.valueOf(this.f54066a.getId()));
            goto L13
        L9:
            if (r4 != com.mbridge.msdk.foundation.same.task.a.b.f54058b) goto L13;
            if (this.f54068c.f54065c.get() != null) goto L13;
            this.f54068c.a();
            goto L13
        }
    }

    @SuppressLint({"UseSparseArrays"})
    public b(Context r13, int r14) {
        if (s0.a().a("c_t_l_t_p", true) == false) goto L5;
        this.f54063a = c.b();
    L9:
        this.f54064b = new HashMap();
        this.f54065c = new WeakReference(r13);
        return;
    L5:
        if (r14 != 0) goto L7;
        this.f54063a = new ThreadPoolExecutor(1, 5, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
    L8:
        this.f54063a.allowCoreThreadTimeOut(true);
        goto L9
    L7:
        this.f54063a = new ThreadPoolExecutor(r14, (r14 * 2) + 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        goto L8
    }

    public void a(com.mbridge.msdk.foundation.same.task.a r3) {
        a(r3, null);
        this.f54063a.execute(r3);
    }

    public void b(com.mbridge.msdk.foundation.same.task.a r3, com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a r4) {
        a(r3, r4);
        this.f54063a.execute(r3);
    }

    private synchronized void a(com.mbridge.msdk.foundation.same.task.a r4, com.mbridge.msdk.foundation.same.task.a.InterfaceC0261a r5) {
        monitor-enter(this);
        this.f54064b.put(Long.valueOf(r4.getId()), r4);     // Catch: Throwable -> L6
        r4.setOnStateChangeListener(new a(this, r4, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a() {
        monitor-enter(this);
        Iterator<Map.Entry<Long, com.mbridge.msdk.foundation.same.task.a>> r3 = this.f54064b.entrySet().iterator();     // Catch: Throwable -> L7 Exception -> L15
    L5:
        if (r3.hasNext() == false) goto L9;
        r3.next().getValue().cancel();     // Catch: Throwable -> L7 Exception -> L15
        goto L5
    L9:
        this.f54064b.clear();     // Catch: Throwable -> L7 Exception -> L15
    L7:
        th = move-exception;
        throw th;
    L13:
        monitor-exit(this);
    }

    @SuppressLint({"UseSparseArrays"})
    public b(Context r13) {
        if (s0.a().a("c_t_l_t_p", true) == false) goto L6;
        this.f54063a = c.b();
    L10:
        this.f54064b = new HashMap();
        this.f54065c = new WeakReference(r13);
        return;
    L6:
        if (s0.a().a("c_t_p_t_l", true) == false) goto L8;
        int r4 = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        this.f54063a = new ThreadPoolExecutor(r4, r4, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
    L9:
        this.f54063a.allowCoreThreadTimeOut(true);
        goto L10
    L8:
        this.f54063a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        goto L9
    }
}
