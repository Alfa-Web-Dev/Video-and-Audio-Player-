package org.chromium.net.internal;

import android.os.Trace;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
final class zzbe extends UrlRequest.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ zzbf f98601k;

    public zzbe(zzbf r3) {
        Objects.requireNonNull(r3);
        this.f98601k = r3;
    }

    private final void a(IOException r3) {
        zzbf r4 = this.f98601k;
        zzbf.g(r4, r3);
        if (zzbf.d(r4) == null) goto L6;
        zzbf.d(r4).a(r3);
    L6:
        if (zzbf.e(r4) == null) goto L8;
        zzbf.e(r4).n(r3);
    L8:
        zzbf.h(r4, true);
        zzbf.f(r4).b();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest r3, UrlResponseInfo r4) {
        zzd.b("CronetHttpURLConnection.CronetUrlRequestCallback#onCanceled");
        zzbf.j(this.f98601k, r4);     // Catch: Throwable -> L6
        a(new IOException("disconnect() called"));     // Catch: Throwable -> L6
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

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest r3, UrlResponseInfo r4, CronetException r5) {
        zzd.b("CronetHttpURLConnection.CronetUrlRequestCallback#onFailed");
        if (r5 == null) goto L10;
        zzbf.j(this.f98601k, r4);     // Catch: Throwable -> L7
        a(r5);     // Catch: Throwable -> L7
        Trace.endSection();
        return;
    L10:
        throw new IllegalStateException("Exception cannot be null in onFailed.");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest r3, UrlResponseInfo r4, ByteBuffer r5) {
        zzd.b("CronetHttpURLConnection.CronetUrlRequestCallback#onReadCompleted");
        zzbf r6 = this.f98601k;     // Catch: Throwable -> L6
        zzbf.j(r6, r4);     // Catch: Throwable -> L6
        zzbf.f(r6).b();     // Catch: Throwable -> L6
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

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest r3, UrlResponseInfo r4, String r5) {
        zzd.b("CronetHttpURLConnection.CronetUrlRequestCallback#onRedirectReceived");
        zzbf r6 = this.f98601k;     // Catch: Throwable -> L7
        zzbf.i(r6, true);     // Catch: Throwable -> L7
        URL r7 = new URL(r5);     // Catch: Throwable -> L7 MalformedURLException -> L22
        boolean r8 = r7.getProtocol().equals(zzbf.a(r6).getProtocol());     // Catch: Throwable -> L7 MalformedURLException -> L22
        if (zzbf.l(r6) == false) goto L10;
        zzbf.b(r6, r7);     // Catch: Throwable -> L7 MalformedURLException -> L22
    L10:
        if (zzbf.m(r6) == false) goto L14;
        if (r8 == false) goto L14;
        zzbf.c(r6).followRedirect();     // Catch: Throwable -> L7 MalformedURLException -> L22
    L15:
        Trace.endSection();
        return;
    L14:
        zzbf r9 = this.f98601k;     // Catch: Throwable -> L7
        zzbf.j(r9, r4);     // Catch: Throwable -> L7
        zzbf.c(r9).cancel();     // Catch: Throwable -> L7
        a(null);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L19
    L21:
        throw th;
    L19:
        th = move-exception;
        th.addSuppressed(th);
        goto L21
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest r3, UrlResponseInfo r4) {
        zzd.b("CronetHttpURLConnection.CronetUrlRequestCallback#onResponseStarted");
        zzbf r5 = this.f98601k;     // Catch: Throwable -> L6
        zzbf.j(r5, r4);     // Catch: Throwable -> L6
        zzbf.h(r5, true);     // Catch: Throwable -> L6
        zzbf.f(r5).b();     // Catch: Throwable -> L6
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

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest r3, UrlResponseInfo r4) {
        zzd.b("CronetHttpURLConnection.CronetUrlRequestCallback#onSucceeded");
        zzbf.j(this.f98601k, r4);     // Catch: Throwable -> L6
        a(null);     // Catch: Throwable -> L6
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
}
