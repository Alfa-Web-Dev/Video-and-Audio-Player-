package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import cz.msebera.android.httpclient.message.TokenParser;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonStringEncoder {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f31908c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f31909d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final ThreadLocal f31910e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ByteArrayBuilder f31911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final char[] f31912b;

    static {
        f31908c = CharTypes.d();
        f31909d = CharTypes.c();
        f31910e = new ThreadLocal();
    }

    public JsonStringEncoder() {
        this.f31912b = new char[]{TokenParser.ESCAPE, 0, '0', '0', 0, 0};
    }

    private int a(int r4, int r5) {
        if (r5 < 56320) goto L9;
        if (r5 > 57343) goto L9;
        return (((r4 - 55296) << 10) + 65536) + (r5 - 56320);
    L9:
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(r4) + ", second 0x" + Integer.toHexString(r5) + "; illegal combination");
    }

    private void b(int r5) {
        if (r5 > 1114111) goto L15;
        if (r5 < 55296) goto L13;
        if (r5 > 56319) goto L11;
        throw new IllegalArgumentException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(r5) + ")");
    L11:
        throw new IllegalArgumentException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(r5) + ")");
    L13:
        throw new IllegalArgumentException("Illegal character point (0x" + Integer.toHexString(r5) + ") to output");
    L15:
        throw new IllegalArgumentException("Illegal character point (0x" + Integer.toHexString(r5) + ") to output; max is 0x10FFFF as per RFC 4627");
    }

    public static JsonStringEncoder d() {
        ThreadLocal r3 = f31910e;
        SoftReference r4 = (SoftReference) r3.get();
        if (r4 != null) goto L5;
        JsonStringEncoder r5 = null;
    L6:
        if (r5 != null) goto L9;
        JsonStringEncoder r6 = new JsonStringEncoder();
        r3.set(new SoftReference(r6));
        return r6;
    L9:
        return r5;
    L5:
        r5 = (JsonStringEncoder) r4.get();
        goto L6
    }

    public byte[] c(String r11) {
        ByteArrayBuilder r3 = this.f31911a;
        if (r3 != null) goto L5;
        r3 = new ByteArrayBuilder(null);
        this.f31911a = r3;
    L5:
        int r4 = r11.length();
        byte[] r5 = r3.k();
        int r6 = r5.length;
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r4) goto L50;
        int r9 = r7 + 1;
        char r10 = r11.charAt(r7);
    L9:
        if (r10 > 127) goto L16;
        if (r8 < r6) goto L12;
        r5 = r3.h();
        r6 = r5.length;
        r8 = 0;
    L12:
        int r12 = r8 + 1;
        r5[r8] = (byte) r10;
        if (r9 >= r4) goto L14;
        char r13 = r11.charAt(r9);
        r9 = r9 + 1;
        r10 = r13;
        r8 = r12;
        goto L9
    L14:
        r8 = r12;
        goto L50
    L16:
        if (r8 < r6) goto L19;
        r5 = r3.h();
        r6 = r5.length;
        r8 = 0;
    L19:
        if (r10 >= 2048) goto L23;
        int r14 = r8 + 1;
        r5[r8] = (byte) ((r10 >> 6) | 192);
    L21:
        int r15 = r10;
        r7 = r9;
    L46:
        if (r14 < r6) goto L48;
        r5 = r3.h();
        r6 = r5.length;
        r14 = 0;
    L48:
        r5[r14] = (byte) ((r15 & 63) | 128);
        r8 = r14 + 1;
        goto L6
    L23:
        if (r10 >= 55296) goto L25;
    L42:
        int r16 = r8 + 1;
        r5[r8] = (byte) ((r10 >> '\f') | 224);
        if (r16 < r6) goto L45;
        r5 = r3.h();
        r6 = r5.length;
        r16 = 0;
    L45:
        r5[r16] = (byte) (((r10 >> 6) & 63) | 128);
        r14 = r16 + 1;
        goto L21
    L25:
        if (r10 > 57343) goto L42;
        if (r10 <= 56319) goto L30;
        b(r10);
    L30:
        if (r9 < r4) goto L32;
        b(r10);
    L32:
        int r17 = r9 + 1;
        int r18 = a(r10, r11.charAt(r9));
        if (r18 <= 1114111) goto L35;
        b(r18);
    L35:
        int r19 = r8 + 1;
        r5[r8] = (byte) ((r18 >> 18) | 240);
        if (r19 < r6) goto L38;
        r5 = r3.h();
        r6 = r5.length;
        r19 = 0;
    L38:
        int r20 = r19 + 1;
        r5[r19] = (byte) (((r18 >> 12) & 63) | 128);
        if (r20 < r6) goto L41;
        r5 = r3.h();
        r6 = r5.length;
        r20 = 0;
    L41:
        int r21 = r20 + 1;
        r5[r20] = (byte) (((r18 >> 6) & 63) | 128);
        r15 = r18;
        r7 = r17;
        r14 = r21;
    L50:
        return this.f31911a.g(r8);
    }
}
