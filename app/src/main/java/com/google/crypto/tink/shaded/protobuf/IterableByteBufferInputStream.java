package com.google.crypto.tink.shaded.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class IterableByteBufferInputStream extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f40505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f40506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f40511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f40513i;

    IterableByteBufferInputStream(Iterable r3) {
        this.f40505a = r3.iterator();
        this.f40507c = 0;
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ByteBuffer r5 = (ByteBuffer) r4.next();
        this.f40507c++;
        goto L4
    L6:
        this.f40508d = -1;
        if (d() == true) goto L11;
        this.f40506b = Internal.f40487d;
        this.f40508d = 0;
        this.f40509e = 0;
        this.f40513i = 0;
        return;
    }

    private boolean d() {
    L2:
        this.f40508d++;
        if (this.f40505a.hasNext() == false) goto L4;
        ByteBuffer r3 = (ByteBuffer) this.f40505a.next();
        this.f40506b = r3;
        if (r3.hasRemaining() == false) goto L2;
        this.f40509e = this.f40506b.position();
        if (this.f40506b.hasArray() == false) goto L10;
        this.f40510f = true;
        this.f40511g = this.f40506b.array();
        this.f40512h = this.f40506b.arrayOffset();
    L11:
        return true;
    L10:
        this.f40510f = false;
        this.f40513i = UnsafeUtil.k(this.f40506b);
        this.f40511g = null;
        goto L11
    L4:
        return false;
    }

    private void e(int r3) {
        int r4 = this.f40509e + r3;
        this.f40509e = r4;
        if (r4 != this.f40506b.limit()) goto L6;
        d();
        return;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f40508d != this.f40507c) goto L7;
        return -1;
    L7:
        if (this.f40510f == false) goto L10;
        int r3 = this.f40511g[this.f40509e + this.f40512h] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        e(1);
        return r3;
    L10:
        int r4 = UnsafeUtil.x(((long) this.f40509e) + this.f40513i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        e(1);
        return r4;
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) {
        if (this.f40508d != this.f40507c) goto L6;
        return -1;
    L6:
        int r3 = this.f40506b.limit();
        int r7 = this.f40509e;
        int r8 = r3 - r7;
        if (r6 <= r8) goto L10;
        r6 = r8;
    L10:
        if (this.f40510f == false) goto L13;
        System.arraycopy(this.f40511g, r7 + this.f40512h, r4, r5, r6);
        e(r6);
        return r6;
    L13:
        int r9 = this.f40506b.position();
        Java8Compatibility.c(this.f40506b, this.f40509e);
        this.f40506b.get(r4, r5, r6);
        Java8Compatibility.c(this.f40506b, r9);
        e(r6);
        return r6;
    }
}
