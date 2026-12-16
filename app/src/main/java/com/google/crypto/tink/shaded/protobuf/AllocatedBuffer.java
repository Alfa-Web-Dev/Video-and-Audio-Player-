package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
abstract class AllocatedBuffer {
    AllocatedBuffer() {
    }

    public static AllocatedBuffer i(final ByteBuffer r3) {
        Internal.b(r3, "buffer");
        return new AnonymousClass1(r3);
    }

    public static AllocatedBuffer j(byte[] r3) {
        return l(r3, 0, r3.length);
    }

    public static AllocatedBuffer k(byte[] r3, int r4, int r5) {
        if (r4 < 0) goto L9;
        if (r5 < 0) goto L9;
        if ((r4 + r5) > r3.length) goto L9;
        return l(r3, r4, r5);
    L9:
        throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r3.length), Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    private static AllocatedBuffer l(final byte[] r3, final int r4, final int r5) {
        return new AnonymousClass2(r3, r4, r5);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract int e();

    public abstract ByteBuffer f();

    public abstract int g();

    public abstract AllocatedBuffer h(int r3);
}
