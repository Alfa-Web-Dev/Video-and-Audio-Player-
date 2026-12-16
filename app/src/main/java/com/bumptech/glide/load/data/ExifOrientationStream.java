package com.bumptech.glide.load.data;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ExifOrientationStream extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f24583c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24584d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f24585e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f24586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24587b;

    static {
        byte[] r3 = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f24583c = r3;
        int r4 = r3.length;
        f24584d = r4;
        f24585e = r4 + 2;
    }

    public ExifOrientationStream(InputStream r3, int r4) {
        super(r3);
        if (r4 < (-1)) goto L9;
        if (r4 > 8) goto L9;
        this.f24586a = (byte) r4;
        return;
    L9:
        throw new IllegalArgumentException("Cannot add invalid orientation: " + r4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int r3 = this.f24587b;
        if (r3 < 2) goto L10;
        int r4 = f24585e;
        if (r3 > r4) goto L10;
        if (r3 != r4) goto L9;
        int r5 = this.f24586a;
    L12:
        if (r5 == (-1)) goto L14;
        this.f24587b++;
    L14:
        return r5;
    L9:
        r5 = f24583c[r3 - 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L10:
        r5 = super.read();
        goto L12
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r3) {
        long r4 = super.skip(r3);
        if (r4 <= 0) goto L5;
        this.f24587b = (int) (((long) this.f24587b) + r4);
    L5:
        return r4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r4, int r5, int r6) {
        int r3 = this.f24587b;
        int r7 = f24585e;
        if (r3 <= r7) goto L5;
        int r8 = super.read(r4, r5, r6);
    L11:
        if (r8 <= 0) goto L13;
        this.f24587b += r8;
    L13:
        return r8;
    L5:
        if (r3 != r7) goto L8;
        r4[r5] = this.f24586a;
        r8 = 1;
        goto L11
    L8:
        if (r3 >= 2) goto L10;
        r8 = super.read(r4, r5, 2 - r3);
        goto L11
    L10:
        int r9 = Math.min(r7 - r3, r6);
        System.arraycopy(f24583c, this.f24587b - 2, r4, r5, r9);
        r8 = r9;
        goto L11
    }
}
