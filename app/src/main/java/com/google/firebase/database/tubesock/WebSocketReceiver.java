package com.google.firebase.database.tubesock;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
class WebSocketReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DataInputStream f43717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebSocket f43718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebSocketEventHandler f43719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f43720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MessageBuilderFactory.Builder f43721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f43722f;

    WebSocketReceiver(WebSocket r3) {
        this.f43717a = null;
        this.f43718b = null;
        this.f43719c = null;
        this.f43720d = new byte[Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE];
        this.f43722f = false;
        this.f43718b = r3;
    }

    private void a(boolean r3, byte r4, byte[] r5) {
        if (r4 != 9) goto L9;
        if (r3 == false) goto L8;
        c(r5);
        return;
    L8:
        throw new WebSocketException("PING must not fragment across frames");
    L9:
        MessageBuilderFactory.Builder r6 = this.f43721e;
        if (r6 == null) goto L15;
        if (r4 == 0) goto L15;
        throw new WebSocketException("Failed to continue outstanding frame");
    L15:
        if (r6 != null) goto L20;
        if (r4 != 0) goto L20;
        throw new WebSocketException("Received continuing frame, but there's nothing to continue");
    L20:
        if (r6 != null) goto L23;
        this.f43721e = MessageBuilderFactory.a(r4);
    L23:
        if (this.f43721e.a(r5) == false) goto L33;
        if (r3 == false) goto L31;
        WebSocketMessage r7 = this.f43721e.b();
        this.f43721e = null;
        if (r7 == null) goto L30;
        this.f43719c.a(r7);
        return;
    L30:
        throw new WebSocketException("Failed to decode whole message");
    L31:
        return;
    L33:
        throw new WebSocketException("Failed to decode frame");
    }

    private void b(WebSocketException r3) {
        h();
        this.f43718b.k(r3);
    }

    private void c(byte[] r3) {
        if (r3.length > 125) goto L7;
        this.f43718b.m(r3);
        return;
    L7:
        throw new WebSocketException("PING frame too long");
    }

    private long d(byte[] r6, int r7) {
        return (((((((((long) r6[r7]) << 56) + (((long) (r6[r7 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 48)) + (((long) (r6[r7 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 40)) + (((long) (r6[r7 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 32)) + (((long) (r6[r7 + 4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 24)) + ((long) ((r6[r7 + 5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16))) + ((long) ((r6[r7 + 6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8))) + ((long) (r6[r7 + 7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    private int e(byte[] r3, int r4, int r5) {
        this.f43717a.readFully(r3, r4, r5);
        return r5;
    }

    void f() {
        this.f43719c = this.f43718b.g();
    L4:
        if (this.f43722f == true) goto L43;
        int r3 = e(this.f43720d, 0, 1);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        byte[] r4 = this.f43720d;     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        byte r5 = r4[0];     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        if ((r5 & 128) == 0) goto L8;
        boolean r6 = true;
    L10:
        if ((r5 & 112) != 0) goto L40;
        byte r7 = (byte) (r5 & 15);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        int r8 = r3 + e(r4, r3, 1);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        byte[] r9 = this.f43720d;     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        byte r10 = r9[1];     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        if (r10 >= 126) goto L14;
        long r11 = r10;
    L24:
        int r12 = (int) r11;     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        byte[] r13 = new byte[r12];     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        e(r13, 0, r12);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        if (r7 == 8) goto L26;
        if (r7 == 10) goto L4;
        if (r7 == 1) goto L38;
        if (r7 == 2) goto L38;
        if (r7 == 9) goto L38;
        if (r7 == 0) goto L38;
        throw new WebSocketException("Unsupported opcode: " + r7);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
    L38:
        a(r6, r7, r13);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        goto L4
    L26:
        this.f43718b.l();     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        goto L4
    L14:
        if (r10 != 126) goto L21;
        e(r9, r8, 2);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        byte[] r14 = this.f43720d;     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        r11 = (((long) (r14[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8) | ((long) (r14[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        goto L24
    L21:
        if (r10 != 127) goto L23;
        r11 = d(this.f43720d, (r8 + e(r9, r8, 8)) - 8);     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
        goto L24
    L23:
        r11 = 0;
        goto L24
    L40:
        throw new WebSocketException("Invalid frame received");     // Catch: SocketTimeoutException -> L44 WebSocketException -> L16 IOException -> L18
    L8:
        r6 = false;
    L16:
        e = move-exception;
        b(e);
    L18:
        e = move-exception;
        b(new WebSocketException("IO Error", e));
        goto L4
    }

    void g(DataInputStream r3) {
        this.f43717a = r3;
    }

    void h() {
        this.f43722f = true;
    }
}
