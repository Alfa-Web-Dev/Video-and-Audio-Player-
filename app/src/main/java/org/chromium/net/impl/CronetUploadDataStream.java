package org.chromium.net.impl;

import android.os.Trace;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import internal.J.N;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class CronetUploadDataStream extends UploadDataSink {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f97883n = "CronetUploadDataStream";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f97884o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f97885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzey f97886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CronetUrlRequest f97887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f97888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f97889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f97890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f97891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f97892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ByteBuffer f97893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f97894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f97895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f97896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f97897m;

    static {
    }

    public CronetUploadDataStream(UploadDataProvider r3, Executor r4, CronetUrlRequest r5) {
        this.f97891g = new AtomicInteger();
        this.f97892h = new zzbi(this);
        this.f97894j = new Object();
        this.f97896l = 3;
        this.f97885a = r4;
        this.f97886b = new zzey(r3);
        this.f97887c = r5;
    }

    static /* bridge */ /* synthetic */ long b(CronetUploadDataStream r3) {
        return r3.f97895k;
    }

    static /* bridge */ /* synthetic */ Object c(CronetUploadDataStream r3) {
        return r3.f97894j;
    }

    static /* bridge */ /* synthetic */ String d() {
        return f97883n;
    }

    static /* bridge */ /* synthetic */ ByteBuffer e(CronetUploadDataStream r3) {
        return r3.f97893i;
    }

    static /* bridge */ /* synthetic */ AtomicInteger f(CronetUploadDataStream r3) {
        return r3.f97891g;
    }

    static /* bridge */ /* synthetic */ zzey g(CronetUploadDataStream r3) {
        return r3.f97886b;
    }

    static /* bridge */ /* synthetic */ void h(CronetUploadDataStream r3, int r4) {
        r3.f97896l = r4;
    }

    static /* synthetic */ void i(CronetUploadDataStream r3) {
        r3.f97887c.o();
    }

    static /* bridge */ /* synthetic */ void j(CronetUploadDataStream r3, int r4) {
        r3.o(3);
    }

    static /* bridge */ /* synthetic */ void k(CronetUploadDataStream r3, Throwable r4) {
        r3.r(r4);
    }

    private final void o(int r5) {
        int r3 = this.f97896l;
        if (r3 != r5) goto L6;
        return;
    L6:
        throw new IllegalStateException("Expected " + r5 + ", but was " + r3);
    }

    private final void p() {
        Object r3 = this.f97894j;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f97896l != 0) goto L11;
        this.f97897m = true;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L11:
        long r4 = this.f97895k;     // Catch: Throwable -> L9
        if (r4 != 0) goto L15;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L15:
        N.MMW1G0N1(r4);     // Catch: Throwable -> L9
        this.f97895k = 0;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        n(new zzbk(this), "destroyAdapter");
    }

    private final void q() {
        Object r3 = this.f97894j;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f97896l == 0) goto L14;
        if (this.f97897m == false) goto L11;
        p();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L14:
        throw new IllegalStateException("Method should not be called when read has not completed.");     // Catch: Throwable -> L9
    }

    private final void r(Throwable r4) {
        Object r3 = this.f97894j;
        monitor-enter(r3);
        int r5 = this.f97896l;     // Catch: Throwable -> L16
        if (r5 == 3) goto L19;
        this.f97896l = 3;     // Catch: Throwable -> L16
        this.f97893i = null;     // Catch: Throwable -> L16
        q();     // Catch: Throwable -> L16
        monitor-exit(r3);     // Catch: Throwable -> L16
        if (r5 == 2) goto L23;
    L14:
        this.f97887c.p(r4);
        return;
    L23:
        this.f97886b.close();     // Catch: Exception -> L12
    L12:
        e = move-exception;
        Log.e("cn_".concat(String.valueOf(f97883n)), "Failure closing data provider", e);
        goto L14
    L19:
        throw new IllegalStateException("There is no read or rewind or length check in progress.", r4);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    final int a() {
        return this.f97891g.get();
    }

    final void l(long r4) {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#attachNativeAdapterToRequest");
        Object r3 = this.f97894j;     // Catch: Throwable -> L12
        monitor-enter(r3);     // Catch: Throwable -> L12
        this.f97895k = N.MA4X1aZa(this, r4, this.f97888d);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        Trace.endSection();
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L15
    L17:
        throw th;
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    final void m() {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#initializeWithRequest");
        Object r3 = this.f97894j;     // Catch: Throwable -> L22
        monitor-enter(r3);     // Catch: Throwable -> L22
        this.f97896l = 2;     // Catch: Throwable -> L24
        monitor-exit(r3);     // Catch: Throwable -> L24
    L38:
        this.f97887c.o();     // Catch: Throwable -> L10
        long r4 = this.f97886b.getLength();     // Catch: Throwable -> L10
        this.f97888d = r4;     // Catch: Throwable -> L10
        this.f97889e = r4;     // Catch: Throwable -> L10
    L12:
        Object r5 = this.f97894j;     // Catch: Throwable -> L22
        monitor-enter(r5);     // Catch: Throwable -> L22
        this.f97896l = 3;     // Catch: Throwable -> L19
        monitor-exit(r5);     // Catch: Throwable -> L19
        Trace.endSection();
        return;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L10:
        th = move-exception;
        r(th);     // Catch: Throwable -> L22
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L29
    L31:
        throw th;
    L29:
        th = move-exception;
        th.addSuppressed(th);
        goto L31
    }

    final void n(final Runnable r3, final String r4) {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#postTaskToExecutor ".concat(r4));
        this.f97885a.execute(new zzbh(r4, r3));     // Catch: Throwable -> L5
    L7:
        Trace.endSection();
        return;
    L5:
        th = move-exception;
        this.f97887c.p(th);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L12
    L14:
        throw th;
    L12:
        th = move-exception;
        th.addSuppressed(th);
        goto L14
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadError(Exception r3) {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#onReadError");
        Object r4 = this.f97894j;     // Catch: Throwable -> L13
        monitor-enter(r4);     // Catch: Throwable -> L13
        o(0);     // Catch: Throwable -> L10
        r(r3);     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        Trace.endSection();
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L16
    L18:
        throw th;
    L16:
        th = move-exception;
        th.addSuppressed(th);
        goto L18
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadSucceeded(boolean r11) {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#onReadSucceeded");
        Object r3 = this.f97894j;     // Catch: Throwable -> L43
        monitor-enter(r3);     // Catch: Throwable -> L43
        o(0);     // Catch: Throwable -> L15
        if (this.f97890f != this.f97893i.limit()) goto L40;
        if (r11 == true) goto L11;
    L17:
        int r4 = this.f97893i.position();     // Catch: Throwable -> L15
        if (r4 != 0) goto L24;
        if (r11 == true) goto L23;
        r(new IllegalStateException("Bytes read can't be zero except for last chunk!"));     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
    L37:
        Trace.endSection();
        return;
    L23:
        r4 = 0;
    L24:
        long r5 = this.f97889e - ((long) r4);     // Catch: Throwable -> L15
        this.f97889e = r5;     // Catch: Throwable -> L15
        if (r5 >= 0) goto L31;
        long r7 = this.f97888d;     // Catch: Throwable -> L15
        if (r7 < 0) goto L31;
        throw new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", new Object[]{Long.valueOf(r7 - r5), Long.valueOf(this.f97888d)}));     // Catch: Throwable -> L15
    L31:
        ByteBuffer r6 = (ByteBuffer) this.f97893i.position(0);     // Catch: Throwable -> L15
        this.f97893i = null;     // Catch: Throwable -> L15
        this.f97896l = 3;     // Catch: Throwable -> L15
        q();     // Catch: Throwable -> L15
        long r8 = this.f97895k;     // Catch: Throwable -> L15
        if (r8 != 0) goto L35;
        monitor-exit(r3);     // Catch: Throwable -> L15
        goto L37
    L35:
        N.MpWH3VIr(r8, r4, r11);     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        goto L37
    L11:
        if (this.f97888d < 0) goto L17;
        throw new IllegalArgumentException("Non-chunked upload can't have last chunk");     // Catch: Throwable -> L15
    L40:
        throw new IllegalStateException("ByteBuffer limit changed");     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L46
    L48:
        throw th;
    L46:
        th = move-exception;
        th.addSuppressed(th);
        goto L48
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindError(Exception r3) {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#onRewindError");
        Object r4 = this.f97894j;     // Catch: Throwable -> L13
        monitor-enter(r4);     // Catch: Throwable -> L13
        o(1);     // Catch: Throwable -> L10
        r(r3);     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        Trace.endSection();
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L16
    L18:
        throw th;
    L16:
        th = move-exception;
        th.addSuppressed(th);
        goto L18
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindSucceeded() {
        org.chromium.net.internal.zzd.b("CronetUploadDataStream#onRewindSucceeded");
        Object r3 = this.f97894j;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        o(1);     // Catch: Throwable -> L10
        this.f97896l = 3;     // Catch: Throwable -> L10
        this.f97889e = this.f97888d;     // Catch: Throwable -> L10
        long r4 = this.f97895k;     // Catch: Throwable -> L10
        if (r4 != 0) goto L12;
        monitor-exit(r3);     // Catch: Throwable -> L10
    L14:
        Trace.endSection();
        return;
    L12:
        N.MFpRjSMv(r4);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L21
    L23:
        throw th;
    L21:
        th = move-exception;
        th.addSuppressed(th);
        goto L23
    }
}
