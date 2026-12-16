package org.chromium.net.impl;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
final class zzci implements ReadableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f98100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f98101b;

    private zzci(InputStream r3) {
        this.f98101b = new AtomicBoolean(true);
        this.f98100a = r3;
    }

    static ReadableByteChannel a(InputStream r3) {
        if ((r3 instanceof FileInputStream) == false) goto L7;
        return ((FileInputStream) r3).getChannel();
    L7:
        return new zzci(r3);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f98101b.compareAndSet(true, false) == false) goto L6;
        this.f98100a.close();
        return;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f98101b.get();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer r5) {
        if (r5.hasArray() == false) goto L8;
        int r3 = this.f98100a.read(r5.array(), r5.arrayOffset() + r5.position(), r5.remaining());
        if (r3 <= 0) goto L7;
        ByteBuffer r6 = (ByteBuffer) r5.position(r5.position() + r3);
    L7:
        return r3;
    L8:
        InputStream r4 = this.f98100a;
        byte[] r7 = new byte[Math.min(16384, Math.min(Math.max(r4.available(), 4096), r5.remaining()))];
        int r8 = r4.read(r7);
        if (r8 > 0) goto L11;
        return r8;
    L11:
        r5.put(r7, 0, r8);
        return r8;
    }
}
