package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
abstract class UnknownFieldSchema<T, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f40707a = 100;

    static {
    }

    UnknownFieldSchema() {
    }

    private final void l(Object r3, Reader r4, int r5) {
    L3:
        if (r4.getFieldNumber() == Integer.MAX_VALUE) goto L6;
        if (m(r3, r4, r5) == true) goto L3;
        return;
    }

    abstract void a(Object r3, int r4, int r5);

    abstract void b(Object r3, int r4, long r5);

    abstract void c(Object r3, int r4, Object r5);

    abstract void d(Object r3, int r4, ByteString r5);

    abstract void e(Object r3, int r4, long r5);

    abstract Object f(Object r3);

    abstract Object g(Object r3);

    abstract int h(Object r3);

    abstract int i(Object r3);

    abstract void j(Object r3);

    abstract Object k(Object r3, Object r4);

    final boolean m(Object r6, Reader r7, int r8) {
        int r3 = r7.getTag();
        int r4 = WireFormat.a(r3);
        int r5 = WireFormat.b(r3);
        if (r5 == 0) goto L35;
        if (r5 != 1) goto L6;
        b(r6, r4, r7.readFixed64());
        return true;
    L6:
        if (r5 != 2) goto L8;
        d(r6, r4, r7.readBytes());
        return true;
    L8:
        if (r5 == 3) goto L21;
        if (r5 != 4) goto L11;
        if (r8 == 0) goto L20;
        return false;
    L20:
        throw InvalidProtocolBufferException.g();
    L11:
        if (r5 != 5) goto L15;
        a(r6, r4, r7.readFixed32());
        return true;
    L15:
        throw InvalidProtocolBufferException.j();
    L21:
        Object r9 = n();
        int r10 = WireFormat.c(r4, 4);
        int r11 = r8 + 1;
        if (r11 >= f40707a) goto L30;
        l(r9, r7, r11);
        if (r10 != r7.getTag()) goto L28;
        c(r6, r4, r(r9));
        return true;
    L28:
        throw InvalidProtocolBufferException.g();
    L30:
        throw InvalidProtocolBufferException.o();
    L35:
        e(r6, r4, r7.readInt64());
        return true;
    }

    abstract Object n();

    abstract void o(Object r3, Object r4);

    abstract void p(Object r3, Object r4);

    abstract boolean q(Reader r3);

    abstract Object r(Object r3);

    abstract void s(Object r3, Writer r4);

    abstract void t(Object r3, Writer r4);
}
