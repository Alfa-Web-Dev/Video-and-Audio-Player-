package org.chromium.net.internal;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
final class zzbh extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbf f98620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f98621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f98622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOException f98623d;

    public zzbh(zzbf r3) {
        this.f98620a = r3;
    }

    private final void d() {
        if (this.f98621b == false) goto L9;
        IOException r3 = this.f98623d;
        if (r3 == null) goto L22;
        throw r3;
    L22:
        return;
    L9:
        if (h() == false) goto L11;
        return;
    L11:
        if (this.f98622c != null) goto L13;
        this.f98622c = ByteBuffer.allocateDirect(32768);
    L13:
        ByteBuffer r4 = (ByteBuffer) this.f98622c.clear();
        this.f98620a.k(this.f98622c);
        IOException r5 = this.f98623d;
        if (r5 != null) goto L19;
        ByteBuffer r6 = this.f98622c;
        if (r6 == null) goto L21;
        ByteBuffer r7 = (ByteBuffer) r6.flip();
        return;
    L21:
        return;
    L19:
        throw r5;
    }

    private final boolean h() {
        ByteBuffer r3 = this.f98622c;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.hasRemaining() == false) goto L10;
        return true;
    L10:
        return false;
    }

    final void a(IOException r3) {
        this.f98623d = r3;
        this.f98621b = true;
        this.f98622c = null;
    }

    @Override // java.io.InputStream
    public final int available() {
        if (this.f98621b == false) goto L9;
        IOException r3 = this.f98623d;
        if (r3 == null) goto L14;
        throw r3;
    L14:
        return 0;
    L9:
        if (h() == true) goto L11;
        return 0;
    L11:
        return this.f98622c.remaining();
    }

    @Override // java.io.InputStream
    public final int read() {
        d();
        if (h() == true) goto L5;
        return -1;
    L5:
        return this.f98622c.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.InputStream
    public final int read(byte[] r3, int r4, int r5) {
        if (r4 < 0) goto L16;
        if (r5 < 0) goto L16;
        if ((r4 + r5) > r3.length) goto L16;
        if (r5 != 0) goto L9;
        return 0;
    L9:
        d();
        if (h() == false) goto L13;
        int r6 = Math.min(this.f98622c.limit() - this.f98622c.position(), r5);
        this.f98622c.get(r3, r4, r6);
        return r6;
    L13:
        return -1;
    L16:
        throw new IndexOutOfBoundsException();
    }
}
