package org.chromium.net.internal;

import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.UploadDataProvider;

/* JADX INFO: loaded from: classes7.dex */
final class zzax extends zzbi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final zzbf f98582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final UploadDataProvider f98583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f98584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f98585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f98586i;

    zzax(zzbf r3) {
        this.f98583f = new zzav(this, null);
        Objects.requireNonNull(r3);
        this.f98582e = r3;
        this.f98581d = -1;
        this.f98584g = ByteBuffer.allocate(16384);
    }

    static /* bridge */ /* synthetic */ int q(zzax r3) {
        return r3.f98581d;
    }

    static /* bridge */ /* synthetic */ ByteBuffer r(zzax r3) {
        return r3.f98584g;
    }

    static /* bridge */ /* synthetic */ boolean t(zzax r3) {
        return r3.f98586i;
    }

    private final void y(int r4) {
        int r3 = this.f98581d;
        if (r3 == (-1)) goto L10;
        if ((this.f98584g.position() + r4) > r3) goto L8;
        return;
    L8:
        throw new ProtocolException("exceeded content-length limit of " + r3 + " bytes");
    L10:
        if ((this.f98584g.limit() - this.f98584g.position()) > r4) goto L13;
        int r5 = this.f98584g.capacity();
        ByteBuffer r6 = ByteBuffer.allocate(Math.max(r5 + r5, this.f98584g.capacity() + r4));
        ByteBuffer r7 = (ByteBuffer) this.f98584g.flip();
        r6.put(this.f98584g);
        this.f98584g = r6;
        return;
    }

    @Override // org.chromium.net.internal.zzbi, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.f98585h == false) goto L6;
        this.f98582e.connect();
        this.f98585h = false;
        return;
    }

    @Override // org.chromium.net.internal.zzbi
    final UploadDataProvider d() {
        return this.f98583f;
    }

    @Override // org.chromium.net.internal.zzbi
    final void h() {
    }

    @Override // org.chromium.net.internal.zzbi
    final boolean k() {
        if (p() == true) goto L6;
        this.f98585h = true;
        return false;
    L6:
        this.f98586i = true;
        if (this.f98584g.position() < this.f98581d) goto L11;
        ByteBuffer r3 = (ByteBuffer) this.f98584g.flip();
        return true;
    L11:
        throw new ProtocolException("Content received is less than Content-Length");
    }

    @Override // java.io.OutputStream
    public final void write(int r3) {
        m();
        y(1);
        this.f98584g.put((byte) r3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r3, int r4, int r5) {
        m();
        y(r5);
        this.f98584g.put(r3, r4, r5);
    }

    zzax(zzbf r3, long r4) {
        this.f98583f = new zzav(this, null);
        Objects.requireNonNull(r3, "Argument connection cannot be null.");
        if (r4 > 2147483647L) goto L11;
        if (r4 < 0) goto L9;
        this.f98582e = r3;
        int r5 = (int) r4;
        this.f98581d = r5;
        this.f98584g = ByteBuffer.allocate(r5);
        return;
    L9:
        throw new IllegalArgumentException("Content length < 0.");
    L11:
        throw new IllegalArgumentException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2GB.");
    }
}
