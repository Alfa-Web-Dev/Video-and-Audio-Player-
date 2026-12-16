package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
abstract class zzcn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f98473a = 100;

    static {
    }

    zzcn() {
    }

    abstract Object a();

    abstract Object b(Object r3);

    abstract void c(Object r3, int r4, int r5);

    abstract void d(Object r3, int r4, long r5);

    abstract void e(Object r3, int r4, Object r5);

    abstract void f(Object r3, int r4, zzp r5);

    abstract void g(Object r3, int r4, long r5);

    final boolean h(Object r9, zzv r10, int r11) {
        int r3 = r10.B();
        int r4 = r3 >>> 3;
        int r5 = r3 & 7;
        if (r5 == 0) goto L39;
        if (r5 != 1) goto L6;
        d(r9, r4, r10.I());
        return true;
    L6:
        if (r5 != 2) goto L8;
        f(r9, r4, r10.P());
        return true;
    L8:
        if (r5 == 3) goto L21;
        if (r5 != 4) goto L11;
        if (r11 == 0) goto L20;
        return false;
    L20:
        throw new zzbe("Protocol message end-group tag did not match expected tag.");
    L11:
        if (r5 != 5) goto L15;
        c(r9, r4, r10.D());
        return true;
    L15:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L21:
        Object r6 = a();
        int r7 = r4 << 3;
        int r12 = r11 + 1;
        if (r12 >= f98473a) goto L34;
    L24:
        if (r10.A() == Integer.MAX_VALUE) goto L28;
        if (h(r6, r10, r12) == true) goto L24;
    L28:
        if ((r7 | 4) != r10.B()) goto L32;
        e(r9, r4, b(r6));
        return true;
    L32:
        throw new zzbe("Protocol message end-group tag did not match expected tag.");
    L34:
        throw new zzbe("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    L39:
        g(r9, r4, r10.J());
        return true;
    }
}
