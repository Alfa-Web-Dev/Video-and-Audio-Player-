package org.chromium.net.internal;

import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.UploadDataProvider;

/* JADX INFO: loaded from: classes7.dex */
final class zzba extends zzbi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzbk f98591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ByteBuffer f98592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final UploadDataProvider f98593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f98594g;

    zzba(zzbf r3, int r4, zzbk r5) {
        this.f98593f = new zzay(this, null);
        Objects.requireNonNull(r3);
        if (r4 <= 0) goto L7;
        this.f98592e = ByteBuffer.allocate(r4);
        this.f98591d = r5;
        return;
    L7:
        throw new IllegalArgumentException("chunkLength should be greater than 0");
    }

    static /* bridge */ /* synthetic */ ByteBuffer q(zzba r3) {
        return r3.f98592e;
    }

    static /* bridge */ /* synthetic */ zzbk r(zzba r3) {
        return r3.f98591d;
    }

    static /* bridge */ /* synthetic */ boolean t(zzba r3) {
        return r3.f98594g;
    }

    private final void y() {
        ByteBuffer r3 = this.f98592e;
        if (r3.hasRemaining() == true) goto L14;
        zzd.b("CronetChunkedOutputStream#uploadBufferInternal");
        m();     // Catch: Throwable -> L8
        ByteBuffer r4 = (ByteBuffer) r3.flip();     // Catch: Throwable -> L8
        this.f98591d.a(0);     // Catch: Throwable -> L8
        l();     // Catch: Throwable -> L8
        Trace.endSection();
        return;
    L8:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L11
    L13:
        throw th;
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    @Override // org.chromium.net.internal.zzbi, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.f98594g == true) goto L6;
        this.f98594g = true;
        ByteBuffer r3 = (ByteBuffer) this.f98592e.flip();
        return;
    }

    @Override // org.chromium.net.internal.zzbi
    final UploadDataProvider d() {
        return this.f98593f;
    }

    @Override // org.chromium.net.internal.zzbi
    final void h() {
    }

    @Override // org.chromium.net.internal.zzbi
    final boolean k() {
        return true;
    }

    @Override // java.io.OutputStream
    public final void write(int r3) {
        y();
        this.f98592e.put((byte) r3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r5, int r6, int r7) {
        m();
        if ((r5.length - r6) < r7) goto L11;
        if (r6 < 0) goto L11;
        if (r7 < 0) goto L11;
        int r3 = r7;
    L7:
        if (r3 <= 0) goto L9;
        ByteBuffer r4 = this.f98592e;
        int r8 = Math.min(r3, r4.remaining());
        r4.put(r5, (r6 + r7) - r3, r8);
        r3 = r3 - r8;
        y();
        goto L7
    L9:
        return;
    L11:
        throw new IndexOutOfBoundsException();
    }
}
