package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class a extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f56876h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f56877i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    static a f56878j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f56879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private a f56880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f56881g;

    /* JADX INFO: renamed from: com.mbridge.msdk.thrid.okio.a$a, reason: collision with other inner class name */
    class C0321a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f56882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f56883b;

        C0321a(a r3, r r4) {
            this.f56883b = r3;
            this.f56882a = r4;
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c r7, long r8) throws IOException {
            u.a(r7.f56890b, 0, r8);
        L3:
            long r3 = 0;
            if (r8 <= 0) goto L23;
            o r4 = r7.f56889a;
        L7:
            if (r3 >= 65536) goto L12;
            r3 = r3 + ((long) (r4.f56924c - r4.f56923b));
            if (r3 >= r8) goto L10;
            r4 = r4.f56927f;
            goto L7
        L10:
            r3 = r8;
        L12:
            this.f56883b.h();
            this.f56882a.a(r7, r3);     // Catch: Throwable -> L15 IOException -> L17
            r8 = r8 - r3;
            this.f56883b.a(true);
            goto L3
        L15:
            th = move-exception;
            this.f56883b.a(false);
            throw th;
        L17:
            e = move-exception;
            throw this.f56883b.a(e);     // Catch: Throwable -> L15
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public t b() {
            return this.f56883b;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f56883b.h();
            this.f56882a.close();     // Catch: Throwable -> L6 IOException -> L8
            this.f56883b.a(true);
            return;
        L6:
            th = move-exception;
            this.f56883b.a(false);
            throw th;
        L8:
            e = move-exception;
            throw this.f56883b.a(e);     // Catch: Throwable -> L6
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public void flush() throws IOException {
            this.f56883b.h();
            this.f56882a.flush();     // Catch: Throwable -> L6 IOException -> L8
            this.f56883b.a(true);
            return;
        L6:
            th = move-exception;
            this.f56883b.a(false);
            throw th;
        L8:
            e = move-exception;
            throw this.f56883b.a(e);     // Catch: Throwable -> L6
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f56882a + ")";
        }
    }

    class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f56884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f56885b;

        b(a r3, s r4) {
            this.f56885b = r3;
            this.f56884a = r4;
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c r3, long r4) throws IOException {
            this.f56885b.h();
            long r5 = this.f56884a.b(r3, r4);     // Catch: Throwable -> L6 IOException -> L8
            this.f56885b.a(true);
            return r5;
        L6:
            th = move-exception;
            this.f56885b.a(false);
            throw th;
        L8:
            e = move-exception;
            throw this.f56885b.a(e);     // Catch: Throwable -> L6
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f56884a.close();     // Catch: Throwable -> L5 IOException -> L7
            this.f56885b.a(true);
            return;
        L5:
            th = move-exception;
            this.f56885b.a(false);
            throw th;
        L7:
            e = move-exception;
            throw this.f56885b.a(e);     // Catch: Throwable -> L5
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f56884a + ")";
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public t b() {
            return this.f56885b;
        }
    }

    private static final class c extends Thread {
        c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L21:
            monitor-enter(a.class);     // Catch: InterruptedException -> L20
            a r3 = a.g();     // Catch: Throwable -> L8
            if (r3 == null) goto L6;
            if (r3 != a.f56878j) goto L15;
            a.f56878j = null;     // Catch: Throwable -> L8
            monitor-exit(a.class);     // Catch: Throwable -> L8
            goto L21
        L14:
            return;
        L15:
            monitor-exit(a.class);     // Catch: Throwable -> L8
            r3.j();     // Catch: InterruptedException -> L20
            goto L21
        L6:
            monitor-exit(a.class);     // Catch: Throwable -> L8
        L8:
            th = move-exception;
            throw th;     // Catch: InterruptedException -> L20
        }
    }

    static {
        long r3 = TimeUnit.SECONDS.toMillis(60);
        f56876h = r3;
        f56877i = TimeUnit.MILLISECONDS.toNanos(r3);
    }

    public a() {
    }

    private static synchronized void a(a r5, long r6, boolean r8) {
        monitor-enter(a.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f56878j != null) goto L9;
        f56878j = new a();     // Catch: Throwable -> L7
        new c().start();     // Catch: Throwable -> L7
    L9:
        long r3 = System.nanoTime();     // Catch: Throwable -> L7
        if (r6 == 0) goto L13;
        if (r8 == false) goto L13;
        r5.f56881g = Math.min(r6, r5.c() - r3) + r3;     // Catch: Throwable -> L7
    L17:
        long r7 = r5.b(r3);     // Catch: Throwable -> L7
        a r9 = f56878j;     // Catch: Throwable -> L7
    L18:
        a r4 = r9.f56880f;     // Catch: Throwable -> L7
        if (r4 == null) goto L24;
        if (r7 < r4.b(r3)) goto L24;
        r9 = r9.f56880f;     // Catch: Throwable -> L7
    L24:
        r5.f56880f = r9.f56880f;     // Catch: Throwable -> L7
        r9.f56880f = r5;     // Catch: Throwable -> L7
        if (r9 != f56878j) goto L27;
        a.class.notify();     // Catch: Throwable -> L7
    L27:
        monitor-exit(a.class);
        return;
    L13:
        if (r6 == 0) goto L15;
        r5.f56881g = r6 + r3;     // Catch: Throwable -> L7
        goto L17
    L15:
        if (r8 == false) goto L30;
        r5.f56881g = r5.c();     // Catch: Throwable -> L7
        goto L17
    L30:
        throw new AssertionError();     // Catch: Throwable -> L7
    }

    private long b(long r3) {
        return this.f56881g - r3;
    }

    @Nullable
    static a g() throws InterruptedException {
        a r3 = f56878j.f56880f;
        if (r3 != null) goto L11;
        long r4 = System.nanoTime();
        a.class.wait(f56876h);
        if (f56878j.f56880f == null) goto L7;
    L10:
        return null;
    L7:
        if ((System.nanoTime() - r4) < f56877i) goto L10;
        return f56878j;
    L11:
        long r5 = r3.b(System.nanoTime());
        if (r5 <= 0) goto L15;
        long r7 = r5 / 1000000;
        a.class.wait(r7, (int) (r5 - (1000000 * r7)));
        return null;
    L15:
        a r6 = f56878j;
        r6.f56880f = r3.f56880f;
        r3.f56880f = null;
        return r3;
    }

    public final void h() {
        if (this.f56879e == true) goto L11;
        long r3 = f();
        boolean r4 = d();
        if (r3 != 0) goto L8;
        if (r4 == true) goto L8;
        return;
    L8:
        this.f56879e = true;
        a(this, r3, r4);
        return;
    L11:
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final boolean i() {
        if (this.f56879e == true) goto L5;
        return false;
    L5:
        this.f56879e = false;
        return a(this);
    }

    protected void j() {
    }

    protected IOException b(@Nullable IOException r3) {
        InterruptedIOException r4 = new InterruptedIOException("timeout");
        if (r3 == null) goto L5;
        r4.initCause(r3);
    L5:
        return r4;
    }

    private static synchronized boolean a(a r3) {
        monitor-enter(a.class);
        a r4 = f56878j;     // Catch: Throwable -> L12
    L5:
        if (r4 == null) goto L15;
        a r5 = r4.f56880f;     // Catch: Throwable -> L12
        if (r5 == r3) goto L8;
        r4 = r5;
        goto L5
    L8:
        r4.f56880f = r3.f56880f;     // Catch: Throwable -> L12
        r3.f56880f = null;     // Catch: Throwable -> L12
        monitor-exit(a.class);
        return false;
    L15:
        monitor-exit(a.class);
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public final r a(r r3) {
        return new C0321a(this, r3);
    }

    public final s a(s r3) {
        return new b(this, r3);
    }

    final void a(boolean r3) throws IOException {
        if (i() == false) goto L8;
        if (r3 == true) goto L7;
        return;
    L7:
        throw b(null);
    }

    final IOException a(IOException r3) throws IOException {
        if (i() == true) goto L6;
        return r3;
    L6:
        return b(r3);
    }
}
