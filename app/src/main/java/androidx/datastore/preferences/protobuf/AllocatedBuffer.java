package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
abstract class AllocatedBuffer {
    AllocatedBuffer() {
    }

    public static AllocatedBuffer wrap(byte[] r3) {
        return wrapNoCheck(r3, 0, r3.length);
    }

    private static AllocatedBuffer wrapNoCheck(final byte[] r3, final int r4, final int r5) {
        return new AnonymousClass2(r3, r4, r5);
    }

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract boolean hasArray();

    public abstract boolean hasNioBuffer();

    public abstract int limit();

    public abstract ByteBuffer nioBuffer();

    public abstract int position();

    @CanIgnoreReturnValue
    public abstract AllocatedBuffer position(int r3);

    public abstract int remaining();

    public static AllocatedBuffer wrap(byte[] r3, int r4, int r5) {
        if (r4 < 0) goto L9;
        if (r5 < 0) goto L9;
        if ((r4 + r5) > r3.length) goto L9;
        return wrapNoCheck(r3, r4, r5);
    L9:
        throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r3.length), Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    public static AllocatedBuffer wrap(final ByteBuffer r3) {
        Internal.checkNotNull(r3, "buffer");
        return new AnonymousClass1(r3);
    }
}
