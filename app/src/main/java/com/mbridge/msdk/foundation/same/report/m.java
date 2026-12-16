package com.mbridge.msdk.foundation.same.report;

import android.util.Log;
import com.mbridge.msdk.tracker.network.t;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class m extends com.mbridge.msdk.tracker.network.toolbox.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicInteger f53999b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f54000a;

    static {
        f53999b = new AtomicInteger(1);
    }

    public m(byte r3) {
        this.f54000a = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // com.mbridge.msdk.tracker.network.toolbox.a
    public com.mbridge.msdk.tracker.network.toolbox.g a(t<?> r12, Map<String, String> r13) throws IOException {
        if (com.mbridge.msdk.tracker.a.f56954a == false) goto L5;
        Log.d("TrackManager_Volley", "SocketStack executeRequest " + r12.t() + ":" + r12.k());
    L5:
        Socket r14 = null;
        Socket r3 = new Socket(r12.t(), r12.k());     // Catch: Throwable -> L65
        r3.setSoTimeout(r12.q());     // Catch: Throwable -> L62
        OutputStream r4 = r3.getOutputStream();     // Catch: Throwable -> L62
        if (r4 == null) goto L61;
        ByteBuffer r5 = ByteBuffer.wrap(new byte[8]);     // Catch: Throwable -> L58
        ByteOrder r6 = ByteOrder.BIG_ENDIAN;     // Catch: Throwable -> L17
        r5.order(r6);     // Catch: Throwable -> L17
        r5.put(this.f54000a);     // Catch: Throwable -> L17
        byte[] r15 = r12.b();     // Catch: Throwable -> L17
        if (r15 != null) goto L14;
    L20:
        r5.put((byte) 1);     // Catch: Throwable -> L17
    L21:
        r5.putShort((short) f53999b.getAndIncrement());     // Catch: Throwable -> L17
        if (r15 != null) goto L24;
    L31:
        r5.putInt(0);     // Catch: Throwable -> L17
        r4.write(r5.array());     // Catch: Throwable -> L17
    L32:
        r4.flush();     // Catch: Throwable -> L17
        byte[] r7 = new byte[8];     // Catch: Throwable -> L17
        r3.getInputStream().read(r7, 0, 8);     // Catch: Throwable -> L17
        ByteBuffer r16 = ByteBuffer.wrap(r7);     // Catch: Throwable -> L17
        r16.order(r6);     // Catch: Throwable -> L43
        int r8 = r16.getInt(4);     // Catch: Throwable -> L43
        if (r7[1] != 2) goto L36;
        boolean r9 = true;
    L37:
        byte[] r10 = new byte[r8];     // Catch: Throwable -> L43
        new DataInputStream(r3.getInputStream()).readFully(r10);     // Catch: Throwable -> L43
        if (r9 == false) goto L46;
        if (r8 != 0) goto L46;
        com.mbridge.msdk.tracker.network.toolbox.g r11 = new com.mbridge.msdk.tracker.network.toolbox.g(204, new ArrayList(), r8, null);     // Catch: Throwable -> L43
        a(r4);
        a(r3);
        a(r5);
        a(r16);
        return r11;
    L46:
        if (r8 >= 1) goto L51;
        com.mbridge.msdk.tracker.network.toolbox.g r17 = new com.mbridge.msdk.tracker.network.toolbox.g(500, new ArrayList(), 0, null);     // Catch: Throwable -> L43
        a(r4);
        a(r3);
        a(r5);
        a(r16);
        return r17;
    L51:
        if (r10[0] != 1) goto L55;
        com.mbridge.msdk.tracker.network.toolbox.g r18 = new com.mbridge.msdk.tracker.network.toolbox.g(200, new ArrayList(), r8, null);     // Catch: Throwable -> L43
        a(r4);
        a(r3);
        a(r5);
        a(r16);
        return r18;
    L55:
        com.mbridge.msdk.tracker.network.toolbox.g r19 = new com.mbridge.msdk.tracker.network.toolbox.g(500, new ArrayList(), 0, null);     // Catch: Throwable -> L43
        a(r4);
        a(r3);
        a(r5);
        a(r16);
        return r19;
    L36:
        r9 = false;
    L43:
        th = move-exception;
        ByteBuffer r20 = r16;
        th = th;
    L19:
        r14 = r4;
    L64:
        ?? r21 = r14;
        r14 = r3;
    L72:
    L69:
        th = move-exception;
        a(r21);
        a(r14);
        a(r5);
        a(r20);
        throw th;
    L68:
        throw new IOException(th);     // Catch: Throwable -> L69
    L24:
        if (r15.length == 0) goto L31;
        byte[] r110 = a(r15);     // Catch: Throwable -> L17
        if (r110 != null) goto L29;
        int r22 = 0;
    L30:
        r5.putInt(r22);     // Catch: Throwable -> L17
        r4.write(r5.array());     // Catch: Throwable -> L17
        r4.write(r110);     // Catch: Throwable -> L17
        goto L32
    L29:
        r22 = r110.length;     // Catch: Throwable -> L17
        goto L30
    L14:
        if (r15.length == 0) goto L20;
        r5.put((byte) 3);     // Catch: Throwable -> L17
    L17:
        th = th;
        r20 = null;
        goto L19
    L61:
        throw new IOException("create outputStream exception");     // Catch: Throwable -> L58
    L58:
        th = th;
        r5 = null;
        r14 = r4;
        r20 = null;
    L62:
        th = th;
        r20 = null;
        r5 = null;
    L65:
        th = th;
        r21 = 0;
        r20 = null;
        r5 = null;
        goto L72
    }

    public byte[] a(byte[] r3) throws IOException {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length == 0) goto L10;
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        GZIPOutputStream r5 = new GZIPOutputStream(r4);
        r5.write(r3);
        r5.close();
        return r4.toByteArray();
    L10:
        return null;
    }

    private static void a(OutputStream r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    private static void a(Socket r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    private void a(ByteBuffer r3) {
        if (r3 == null) goto L8;
        r3.clear();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }
}
