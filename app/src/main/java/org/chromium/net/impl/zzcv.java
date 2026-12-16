package org.chromium.net.impl;

import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzcv extends UploadDataSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f98118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f98119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f98120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzey f98121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f98122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f98123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f98124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f98125h;

    public zzcv(Executor r3, Executor r4, UploadDataProvider r5) {
        this.f98118a = new AtomicInteger(3);
        this.f98119b = new zzcu(this, r3);
        this.f98120c = r4;
        this.f98121d = new zzey(r5);
    }

    public static /* synthetic */ void e(zzcv r7, boolean r8) {
        zzey r3 = r7.f98121d;
        long r4 = r3.getLength();
        r7.f98123f = r4;
        if (r4 != 0) goto L7;
        r7.j();
        return;
    L7:
        if (r4 > 0) goto L9;
    L11:
        r7.f98122e = ByteBuffer.allocateDirect(8192);
    L12:
        r7.l(r7.f98123f);
        if (r8 == false) goto L16;
        r7.r();
        return;
    L16:
        r7.f98118a.set(1);
        r3.rewind(r7);
        return;
    L9:
        if (r4 >= 8192) goto L11;
        r7.f98122e = ByteBuffer.allocateDirect(((int) r4) + 1);
        goto L12
    }

    public static /* synthetic */ void f(zzcv r8, boolean r9) {
        ByteBuffer r3 = (ByteBuffer) r8.f98122e.flip();
        long r4 = r8.f98123f;
        if (r4 == (-1)) goto L9;
        if ((r4 - r8.f98124g) >= r8.f98122e.remaining()) goto L9;
        r8.m(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", new Object[]{Long.valueOf(r8.f98124g + ((long) r8.f98122e.remaining())), Long.valueOf(r8.f98123f)})));
        return;
    L9:
        if (r8.f98122e.remaining() != 0) goto L14;
        if (r9 == true) goto L14;
        r8.m(new IllegalStateException("Bytes read can't be zero except for last chunk!"));
        return;
    L14:
        long r5 = r8.f98124g + ((long) r8.b(r8.f98122e));
        r8.f98124g = r5;
        long r6 = r8.f98123f;
        if (r5 >= r6) goto L17;
    L30:
        ByteBuffer r10 = (ByteBuffer) r8.f98122e.clear();
        r8.f98118a.set(0);
        r8.q();
        return;
    L17:
        if (r6 != (-1)) goto L21;
        if (r9 == false) goto L30;
        r6 = -1;
    L21:
        if (r6 != (-1)) goto L25;
        r8.j();
        return;
    L25:
        if (r6 != r5) goto L28;
        r8.j();
        return;
    L28:
        r8.m(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", new Object[]{Long.valueOf(r8.f98124g), Long.valueOf(r8.f98123f)})));
    }

    public static /* synthetic */ void g(zzcv r3) {
        r3.k();
        r3.f98118a.set(0);
        r3.q();
    }

    public static /* synthetic */ void h(final zzcv r3) {
        ByteBuffer r4 = r3.f98122e;
        r3.f98121d.read(r3, r4);
        Runnable r5 = new zzct(r3);
        r3.f98120c.execute(r5);
    }

    public static /* synthetic */ void i(zzcv r3) {
        r3.f98125h++;
    }

    private final void o(final Runnable r3, final String r4) {
        org.chromium.net.internal.zzd.b("JavaUploadDataSinkBase#executeOnExecutor ".concat(r4));
        this.f98120c.execute(new zzcr(r4, r3));     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    private final void p(final zzed r3, final String r4) {
        org.chromium.net.internal.zzd.b("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + r4);     // Catch: RejectedExecutionException -> L6
        this.f98119b.execute(new zzco(this, r4, r3));     // Catch: Throwable -> L8
        Trace.endSection();     // Catch: RejectedExecutionException -> L6
        return;
    L8:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L11
    L13:
        throw th;     // Catch: RejectedExecutionException -> L6
    L11:
        th = move-exception;
        th.addSuppressed(th);     // Catch: RejectedExecutionException -> L6
    L6:
        e = move-exception;
        m(e);
    }

    private final void q() {
        p(new zzcp(this), "readFromProvider");
    }

    private final void r() {
        o(c(new zzcq(this)), "startRead");
    }

    final int a() {
        return this.f98125h;
    }

    protected abstract int b(ByteBuffer r3);

    protected abstract Runnable c(zzed r3);

    protected abstract Runnable d(zzed r3);

    protected abstract void j();

    protected abstract void k();

    protected abstract void l(long r3);

    protected abstract void m(Throwable r3);

    public final void n(final boolean r3) {
        p(new zzcn(this, r3), "start");
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadError(Exception r3) {
        m(r3);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadSucceeded(final boolean r4) {
        AtomicInteger r3 = this.f98118a;
        if (r3.compareAndSet(0, 2) == false) goto L7;
        o(c(new zzcs(this, r4)), "onReadSucceeded");
        return;
    L7:
        throw new IllegalStateException("onReadSucceeded() called when not awaiting a read result; in state: " + r3.get());
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindError(Exception r3) {
        m(r3);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindSucceeded() {
        AtomicInteger r3 = this.f98118a;
        if (r3.compareAndSet(1, 2) == false) goto L7;
        r();
        return;
    L7:
        throw new IllegalStateException("onRewindSucceeded() called when not awaiting a rewind; in state: " + r3.get());
    }
}
