package org.chromium.net.internal;

import android.os.Trace;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.UploadDataProvider;

/* JADX INFO: loaded from: classes7.dex */
final class zzbd extends zzbi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzbk f98596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f98597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ByteBuffer f98598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final UploadDataProvider f98599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f98600h;

    zzbd(zzbf r5, long r6, zzbk r8) {
        this.f98599g = new zzbb(this, null);
        Objects.requireNonNull(r5);
        if (r6 < 0) goto L7;
        this.f98597e = r6;
        this.f98598f = ByteBuffer.allocate((int) Math.min(r6, 16384));
        this.f98596d = r8;
        this.f98600h = 0;
        return;
    L7:
        throw new IllegalArgumentException("Content length must be larger than 0 for non-chunked upload.");
    }

    private final void B() {
        if (this.f98598f.hasRemaining() == true) goto L6;
        D();
        return;
    }

    private final void D() {
        zzd.b("CronetFixedModeOutputStream#uploadBufferInternal");
        m();     // Catch: Throwable -> L6
        ByteBuffer r3 = (ByteBuffer) this.f98598f.flip();     // Catch: Throwable -> L6
        this.f98596d.a(0);     // Catch: Throwable -> L6
        l();     // Catch: Throwable -> L6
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

    private final void H() {
        if (this.f98600h != this.f98597e) goto L6;
        D();
        return;
    }

    static /* bridge */ /* synthetic */ long q(zzbd r3) {
        return r3.f98597e;
    }

    static /* bridge */ /* synthetic */ ByteBuffer r(zzbd r3) {
        return r3.f98598f;
    }

    static /* bridge */ /* synthetic */ zzbk t(zzbd r3) {
        return r3.f98596d;
    }

    private final void y(int r7) {
        long r3 = this.f98600h + ((long) r7);
        long r4 = this.f98597e;
        if (r3 > r4) goto L6;
        return;
    L6:
        throw new ProtocolException("expected " + (r4 - this.f98600h) + " bytes but received " + r7);
    }

    @Override // org.chromium.net.internal.zzbi
    final UploadDataProvider d() {
        return this.f98599g;
    }

    @Override // org.chromium.net.internal.zzbi
    final void h() {
        if (this.f98600h < this.f98597e) goto L6;
        return;
    L6:
        throw new ProtocolException("Content received is less than Content-Length.");
    }

    @Override // org.chromium.net.internal.zzbi
    final boolean k() {
        return true;
    }

    @Override // java.io.OutputStream
    public final void write(int r5) {
        m();
        y(1);
        B();
        this.f98598f.put((byte) r5);
        this.f98600h++;
        H();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r5, int r6, int r7) {
        m();
        if ((r5.length - r6) < r7) goto L12;
        if (r6 < 0) goto L12;
        if (r7 < 0) goto L12;
        y(r7);
        int r3 = r7;
    L7:
        if (r3 <= 0) goto L9;
        B();
        ByteBuffer r4 = this.f98598f;
        int r8 = Math.min(r3, r4.remaining());
        r4.put(r5, (r6 + r7) - r3, r8);
        r3 = r3 - r8;
        goto L7
    L9:
        this.f98600h += (long) r7;
        H();
        return;
    L12:
        throw new IndexOutOfBoundsException();
    }
}
