package com.google.firebase.database.tubesock;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
class WebSocketWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BlockingQueue f43723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Random f43724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f43725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WebSocket f43727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WritableByteChannel f43728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Thread f43729g;

    WebSocketWriter(WebSocket r4, String r5, int r6) {
        this.f43724b = new Random();
        this.f43725c = false;
        this.f43726d = false;
        this.f43729g = WebSocket.j().newThread(new AnonymousClass1(this));
        WebSocket.i().a(d(), r5 + "Writer-" + r6);
        this.f43727e = r4;
        this.f43723a = new LinkedBlockingQueue();
    }

    static /* synthetic */ void a(WebSocketWriter r3) {
        r3.f();
    }

    private ByteBuffer b(byte r6, boolean r7, byte[] r8) {
        if (r7 == false) goto L4;
        int r3 = 6;
    L5:
        int r4 = r8.length;
        int r5 = Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE;
        if (r4 < 126) goto L11;
        if (r4 > 65535) goto L10;
        r3 = r3 + 2;
        goto L11
    L10:
        r3 = r3 + 8;
    L11:
        ByteBuffer r9 = ByteBuffer.allocate(r8.length + r3);
        r9.put((byte) (r6 | (-128)));
        int r10 = 0;
        if (r4 >= 126) goto L16;
        if (r7 == false) goto L15;
        r4 = r4 | 128;
    L15:
        r9.put((byte) r4);
    L24:
        if (r7 == false) goto L29;
        byte[] r11 = c();
        r9.put(r11);
    L27:
        if (r10 >= r8.length) goto L29;
        r9.put((byte) (r8[r10] ^ r11[r10 % 4]));
        r10 = r10 + 1;
    L29:
        r9.flip();
        return r9;
    L16:
        if (r4 > 65535) goto L20;
        if (r7 == false) goto L19;
        r5 = 254;
    L19:
        r9.put((byte) r5);
        r9.putShort((short) r4);
        goto L24
    L20:
        if (r7 == false) goto L22;
        int r12 = 255;
    L23:
        r9.put((byte) r12);
        r9.putInt(0);
        r9.putInt(r4);
        goto L24
    L22:
        r12 = 127;
        goto L23
    L4:
        r3 = 2;
        goto L5
    }

    private byte[] c() {
        byte[] r3 = new byte[4];
        this.f43724b.nextBytes(r3);
        return r3;
    }

    private void e(WebSocketException r3) {
        this.f43727e.k(r3);
    }

    private void f() {
    L17:
    L7:
        e = move-exception;
        e(new WebSocketException("IO Exception", e));
        return;
    L3:
        if (this.f43725c == true) goto L9;
        if (Thread.interrupted() == true) goto L9;
        j();     // Catch: IOException -> L7 InterruptedException -> L16
    L9:
        int r3 = 0;
    L10:
        if (r3 >= this.f43723a.size()) goto L23;
        j();     // Catch: IOException -> L7 InterruptedException -> L16
        r3 = r3 + 1;
        goto L10
    L23:
        return;
    }

    private void j() {
        ByteBuffer r3 = (ByteBuffer) this.f43723a.take();
        this.f43728f.write(r3);
    }

    Thread d() {
        return this.f43729g;
    }

    synchronized void g(byte r3, boolean r4, byte[] r5) {
        monitor-enter(this);
        ByteBuffer r6 = b(r3, r4, r5);     // Catch: Throwable -> L11
        if (this.f43725c == true) goto L6;
    L13:
        if (r3 != 8) goto L15;
        this.f43726d = true;     // Catch: Throwable -> L11
    L15:
        this.f43723a.add(r6);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L6:
        if (this.f43726d == true) goto L10;
        if (r3 == 8) goto L13;
    L10:
        throw new WebSocketException("Shouldn't be sending");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    void h(OutputStream r3) {
        this.f43728f = Channels.newChannel(r3);
    }

    void i() {
        this.f43725c = true;
    }
}
