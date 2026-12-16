package com.google.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class IterableByteBufferInputStream extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f45290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f45291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f45296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f45297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f45298i;

    IterableByteBufferInputStream(Iterable r3) {
        this.f45290a = r3.iterator();
        this.f45292c = 0;
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ByteBuffer r5 = (ByteBuffer) r4.next();
        this.f45292c++;
        goto L4
    L6:
        this.f45293d = -1;
        if (d() == true) goto L11;
        this.f45291b = Internal.EMPTY_BYTE_BUFFER;
        this.f45293d = 0;
        this.f45294e = 0;
        this.f45298i = 0;
        return;
    }

    private boolean d() {
        this.f45293d++;
        if (this.f45290a.hasNext() == true) goto L5;
        return false;
    L5:
        ByteBuffer r3 = (ByteBuffer) this.f45290a.next();
        this.f45291b = r3;
        this.f45294e = r3.position();
        if (this.f45291b.hasArray() == false) goto L8;
        this.f45295f = true;
        this.f45296g = this.f45291b.array();
        this.f45297h = this.f45291b.arrayOffset();
    L9:
        return true;
    L8:
        this.f45295f = false;
        this.f45298i = UnsafeUtil.k(this.f45291b);
        this.f45296g = null;
        goto L9
    }

    private void e(int r3) {
        int r4 = this.f45294e + r3;
        this.f45294e = r4;
        if (r4 != this.f45291b.limit()) goto L6;
        d();
        return;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f45293d != this.f45292c) goto L7;
        return -1;
    L7:
        if (this.f45295f == false) goto L10;
        int r3 = this.f45296g[this.f45294e + this.f45297h] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        e(1);
        return r3;
    L10:
        int r4 = UnsafeUtil.x(((long) this.f45294e) + this.f45298i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        e(1);
        return r4;
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) {
        if (this.f45293d != this.f45292c) goto L6;
        return -1;
    L6:
        int r3 = this.f45291b.limit();
        int r7 = this.f45294e;
        int r8 = r3 - r7;
        if (r6 <= r8) goto L10;
        r6 = r8;
    L10:
        if (this.f45295f == false) goto L13;
        System.arraycopy(this.f45296g, r7 + this.f45297h, r4, r5, r6);
        e(r6);
        return r6;
    L13:
        int r9 = this.f45291b.position();
        Java8Compatibility.d(this.f45291b, this.f45294e);
        this.f45291b.get(r4, r5, r6);
        Java8Compatibility.d(this.f45291b, r9);
        e(r6);
        return r6;
    }
}
