package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class b implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f25722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f25723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f25724c;

    b(File r5) throws IOException {
        this.f25723b = new AtomicBoolean(false);
        this.f25724c = r5;
        r5.getParentFile().mkdirs();
        this.f25722a = new RandomAccessFile(r5, "rw");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        CloseableUtils.close(this.f25722a);
        throw new IOException("create raf mSwap failed! path: " + r5.getAbsolutePath() + " caused by: " + e.getMessage(), e);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.f25723b.get() == true) goto L6;
        return;
    L6:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() throws IOException {
        return this.f25722a.length();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.f25723b.get() == true) goto L7;
        return this.f25722a.getFilePointer();
    L7:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] r3 = new byte[1];
        if (b(r3) > 0) goto L7;
        return -1;
    L7:
        return r3[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.f25723b.getAndSet(true) == false) goto L5;
        return;
    L5:
        CloseableUtils.close(this.f25722a);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.f25724c;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void b(long r4) throws IOException {
        if (this.f25723b.get() == true) goto L10;
        if (r4 >= 0) goto L7;
        r4 = 0;
    L7:
        this.f25722a.seek(r4);
        return;
    L10:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(int r3) throws IOException {
        a(new byte[]{(byte) r3});
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(byte[] r3) throws IOException {
        a(r3, 0, r3.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final synchronized long a(long r4) throws IOException {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f25723b.get() == true) goto L16;
        int r3 = (int) r4;     // Catch: Throwable -> L11
        if (r3 != r4) goto L14;
        long r5 = this.f25722a.skipBytes(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L14:
        throw new IOException("too large:".concat(String.valueOf(r4)));     // Catch: Throwable -> L11
    L16:
        throw new IOException("released!");     // Catch: Throwable -> L11
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] r3) throws IOException {
        return b(r3, 0, r3.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] r3, int r4, int r5) throws IOException {
        if (this.f25723b.get() == true) goto L23;
        if (r3 == null) goto L20;
        if (r5 <= 0) goto L26;
        if (r4 >= 0) goto L8;
        return 0;
    L8:
        if (r4 < r3.length) goto L11;
        return 0;
    L11:
        if ((r4 + r5) <= r3.length) goto L13;
        r5 = r3.length - r4;
    L13:
        monitor-enter(this);
        int r6 = this.f25722a.read(r3, r4, r5);     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return r6;
    L17:
        th = move-exception;
        throw th;
    L26:
        return 0;
    L20:
        return 0;
    L23:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] r3, int r4, int r5) throws IOException {
        if (this.f25723b.get() == true) goto L26;
        if (r3 != null) goto L7;
    L24:
        return 0;
    L7:
        if (r3.length == 0) goto L24;
        if (r5 <= 0) goto L24;
        if (r4 < 0) goto L24;
        if (r4 >= r3.length) goto L24;
        if ((r4 + r5) <= r3.length) goto L17;
        r5 = r3.length - r4;
    L17:
        monitor-enter(this);
        this.f25722a.write(r3, r4, r5);     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return r5;
    L21:
        th = move-exception;
        throw th;
    L26:
        throw new IOException("released!");
    }
}
