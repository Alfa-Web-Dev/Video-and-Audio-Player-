package com.pgl.ssdk;

import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes5.dex */
public class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileChannel f58741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f58742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f58743c;

    public m(FileChannel r4, long r5, long r7) {
        if (r5 < 0) goto L11;
        if (r7 < 0) goto L9;
        this.f58741a = r4;
        this.f58742b = r5;
        this.f58743c = r7;
        return;
    L9:
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(r7)));
    L11:
        throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(r7)));
    }

    @Override // com.pgl.ssdk.q
    public long a() {
        long r3 = this.f58743c;
        if (r3 != (-1)) goto L10;
        return this.f58741a.size();
    L6:
        return 0;
    L10:
        return r3;
    }

    public m b(long r7, long r9) {
        long r4 = a();
        a(r7, r9, r4);
        if (r7 != 0) goto L8;
        if (r9 != r4) goto L8;
        return this;
    L8:
        return new m(this.f58741a, this.f58742b + r7, r9);
    }

    @Override // com.pgl.ssdk.q
    public /* synthetic */ q a(long r3, long r4) {
        return b(r3, r4);
    }

    @Override // com.pgl.ssdk.q
    public ByteBuffer a(long r3, int r4) {
        if (r4 < 0) goto L6;
        ByteBuffer r5 = ByteBuffer.allocate(r4);
        a(r3, r4, r5);
        r5.flip();
        return r5;
    L6:
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(r4)));
    }

    public void a(long r7, int r9, ByteBuffer r10) {
        a(r7, r9, a());
        if (r9 != 0) goto L6;
        return;
    L6:
        if (r9 > r10.remaining()) goto L26;
        long r8 = this.f58742b + r7;
        int r3 = r10.limit();
        r10.limit(r10.position() + r9);     // Catch: Throwable -> L19
    L9:
        if (r9 <= 0) goto L21;
        FileChannel r4 = this.f58741a;     // Catch: Throwable -> L19
        monitor-enter(r4);     // Catch: Throwable -> L19
        this.f58741a.position(r8);     // Catch: Throwable -> L15
        int r5 = this.f58741a.read(r10);     // Catch: Throwable -> L15
        monitor-exit(r4);
        r8 = r8 + ((long) r5);
        r9 = r9 - r5;
        goto L9
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L21:
        r10.limit(r3);
        return;
    L19:
        th = move-exception;
        r10.limit(r3);
        throw th;
    L26:
        throw new BufferOverflowException();
    }

    private static void a(long r7, long r9, long r11) {
        if (r7 < 0) goto L22;
        if (r9 < 0) goto L20;
        if (r7 > r11) goto L18;
        long r4 = r7 + r9;
        if (r4 < r7) goto L16;
        if (r4 > r11) goto L14;
        return;
    L14:
        throw new IndexOutOfBoundsException("offset (" + r7 + ") + size (" + r9 + ") > source size (" + r11 + ")");
    L16:
        throw new IndexOutOfBoundsException("offset (" + r7 + ") + size (" + r9 + ") overflow");
    L18:
        throw new IndexOutOfBoundsException("offset (" + r7 + ") > source size (" + r11 + ")");
    L20:
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(r9)));
    L22:
        throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(r7)));
    }
}
