package com.mbridge.msdk.thrid.okhttp.internal.http2;

import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.mbridge.msdk.thrid.okio.f f56539a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f56540b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f56541c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String[] f56542d = null;

    static {
        f56539a = com.mbridge.msdk.thrid.okio.f.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f56540b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f56541c = new String[64];
        f56542d = new String[256];
        int r3 = 0;
        int r4 = 0;
    L3:
        String[] r5 = f56542d;
        if (r4 >= r5.length) goto L6;
        r5[r4] = com.mbridge.msdk.thrid.okhttp.internal.c.a("%8s", new Object[]{Integer.toBinaryString(r4)}).replace(TokenParser.SP, '0');
        r4 = r4 + 1;
        goto L3
    L6:
        String[] r6 = f56541c;
        r6[0] = "";
        r6[1] = "END_STREAM";
        int[] r7 = {1};
        r6[8] = "PADDED";
        r6[9] = r6[1] + "|PADDED";
        r6[4] = "END_HEADERS";
        r6[32] = "PRIORITY";
        r6[36] = "END_HEADERS|PRIORITY";
        int[] r8 = {4, 32, 36};
        int r9 = 0;
    L8:
        if (r9 >= 3) goto L10;
        int r10 = r8[r9];
        int r11 = r7[0];
        String[] r12 = f56541c;
        int r13 = r11 | r10;
        r12[r13] = r12[r11] + '|' + r12[r10];
        r12[r13 | 8] = r12[r11] + '|' + r12[r10] + "|PADDED";
        r9 = r9 + 1;
    L10:
        String[] r14 = f56541c;
        if (r3 >= r14.length) goto L16;
        if (r14[r3] != null) goto L15;
        r14[r3] = f56542d[r3];
    L15:
        r3 = r3 + 1;
        goto L10
    }

    private e() {
    }

    static IllegalArgumentException a(String r3, Object... r4) {
        throw new IllegalArgumentException(com.mbridge.msdk.thrid.okhttp.internal.c.a(r3, r4));
    }

    static IOException b(String r3, Object... r4) throws IOException {
        throw new IOException(com.mbridge.msdk.thrid.okhttp.internal.c.a(r3, r4));
    }

    static String a(boolean r3, int r4, int r5, byte r6, byte r7) {
        String[] r8 = f56540b;
        if (r6 >= r8.length) goto L5;
        String r9 = r8[r6];
    L6:
        String r10 = a(r6, r7);
        if (r3 == false) goto L9;
        String r11 = "<<";
    L11:
        return com.mbridge.msdk.thrid.okhttp.internal.c.a("%s 0x%08x %5d %-13s %s", new Object[]{r11, Integer.valueOf(r4), Integer.valueOf(r5), r9, r10});
    L9:
        r11 = ">>";
        goto L11
    L5:
        r9 = com.mbridge.msdk.thrid.okhttp.internal.c.a("0x%02x", new Object[]{Byte.valueOf(r6)});
        goto L6
    }

    static String a(byte r3, byte r4) {
        if (r4 != 0) goto L6;
        return "";
    L6:
        if (r3 == 2) goto L40;
        if (r3 == 3) goto L40;
        if (r3 == 4) goto L34;
        if (r3 == 6) goto L34;
        if (r3 == 7) goto L40;
        if (r3 == 8) goto L40;
        String[] r5 = f56541c;
        if (r4 >= r5.length) goto L20;
        String r6 = r5[r4];
    L22:
        if (r3 == 5) goto L24;
    L27:
        if (r3 == 0) goto L29;
    L32:
        return r6;
    L29:
        if ((r4 & 32) == 0) goto L32;
        return r6.replace("PRIORITY", "COMPRESSED");
    L24:
        if ((r4 & 4) == 0) goto L27;
        return r6.replace("HEADERS", "PUSH_PROMISE");
    L20:
        r6 = f56542d[r4];
    L34:
        if (r4 != 1) goto L38;
        return "ACK";
    L38:
        return f56542d[r4];
    L40:
        return f56542d[r4];
    }
}
