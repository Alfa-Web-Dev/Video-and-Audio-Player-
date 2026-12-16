package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class c implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f25725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RandomAccessFile f25727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f25728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f25729e;

    c(long r3, File r5) throws IOException {
        this.f25728d = new AtomicBoolean(false);
        this.f25725a = r3;
        this.f25729e = r5;
        r5.getParentFile().mkdirs();
        RandomAccessFile r4 = new RandomAccessFile(r5, "rw");     // Catch: Exception -> L5
        this.f25727c = r4;     // Catch: Exception -> L5
        r4.setLength(r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        CloseableUtils.close(this.f25727c);
        throw new IOException("create raf swap failed! path: " + r5.getAbsolutePath() + " caused by: " + e.getMessage(), e);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.f25728d.get() == true) goto L6;
        return;
    L6:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() {
        return this.f25725a;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.f25728d.get() == true) goto L7;
        return this.f25726b;
    L7:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] r3 = new byte[1];
        if (b(r3) != 0) goto L7;
        return -1;
    L7:
        return r3[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.f25728d.getAndSet(true) == false) goto L5;
        return;
    L5:
        CloseableUtils.close(this.f25727c);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.f25729e;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void b(long r4) throws IOException {
        if (this.f25728d.get() == true) goto L13;
        long r3 = 0;
        if (r4 >= 0) goto L7;
    L6:
        r4 = r3;
    L10:
        this.f25726b = r4;
        this.f25727c.seek(r4);
        return;
    L7:
        r3 = this.f25725a;
        if (r4 <= r3) goto L10;
    L13:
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
        if (this.f25728d.get() == true) goto L16;
        int r3 = (int) r4;     // Catch: Throwable -> L11
        if (r3 != r4) goto L14;
        int r5 = this.f25727c.skipBytes(r3);     // Catch: Throwable -> L11
        this.f25726b = this.f25727c.getFilePointer();     // Catch: Throwable -> L11
        long r6 = r5;
        monitor-exit(this);
        return r6;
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
    public final int b(byte[] r9, int r10, int r11) throws IOException {
        if (this.f25728d.get() == true) goto L35;
        if (r9 == null) goto L32;
        if (r11 <= 0) goto L37;
        if (r10 >= 0) goto L8;
        return 0;
    L8:
        if (r10 < r9.length) goto L11;
        return 0;
    L11:
        if ((r10 + r11) <= r9.length) goto L13;
        r11 = r9.length - r10;
    L13:
        monitor-enter(this);
        long r3 = this.f25726b;     // Catch: Throwable -> L18
        long r4 = this.f25725a;     // Catch: Throwable -> L18
        if (r3 != r4) goto L21;
        monitor-exit(this);     // Catch: Throwable -> L18
        return -1;
    L21:
        if ((((long) r11) + r3) <= r4) goto L23;
        r11 = (int) (r4 - r3);     // Catch: Throwable -> L18
    L23:
        int r12 = this.f25727c.read(r9, r10, r11);     // Catch: Throwable -> L18
        if (r12 != (-1)) goto L27;
        monitor-exit(this);     // Catch: Throwable -> L18
        return -1;
    L27:
        this.f25726b += (long) r12;     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return r12;
    L18:
        th = move-exception;
        throw th;
    L37:
        return 0;
    L32:
        return 0;
    L35:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] r8, int r9, int r10) throws IOException {
        if (this.f25728d.get() == true) goto L34;
        if (r8 != null) goto L7;
    L32:
        return 0;
    L7:
        if (r8.length == 0) goto L32;
        if (r10 <= 0) goto L32;
        if (r9 < 0) goto L32;
        if (r9 >= r8.length) goto L32;
        if ((r9 + r10) <= r8.length) goto L17;
        r10 = r8.length - r9;
    L17:
        monitor-enter(this);
        long r3 = this.f25726b;     // Catch: Throwable -> L22
        long r4 = this.f25725a;     // Catch: Throwable -> L22
        if (r3 != r4) goto L25;
        monitor-exit(this);     // Catch: Throwable -> L22
        return 0;
    L25:
        if ((((long) r10) + r3) <= r4) goto L27;
        r10 = (int) (r4 - r3);     // Catch: Throwable -> L22
    L27:
        this.f25727c.write(r8, r9, r10);     // Catch: Throwable -> L22
        this.f25726b += (long) r10;     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        return r10;
    L22:
        th = move-exception;
        throw th;
    L34:
        throw new IOException("released!");
    }
}
