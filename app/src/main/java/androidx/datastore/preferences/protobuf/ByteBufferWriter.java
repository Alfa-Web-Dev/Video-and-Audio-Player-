package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
final class ByteBufferWriter {
    private static final ThreadLocal<SoftReference<byte[]>> BUFFER = null;
    private static final float BUFFER_REALLOCATION_THRESHOLD = 0.5f;
    private static final long CHANNEL_FIELD_OFFSET = 0;
    private static final Class<?> FILE_OUTPUT_STREAM_CLASS = null;
    private static final int MAX_CACHED_BUFFER_SIZE = 16384;
    private static final int MIN_CACHED_BUFFER_SIZE = 1024;

    static {
        BUFFER = new ThreadLocal();
        Class<?> r3 = safeGetClass("java.io.FileOutputStream");
        FILE_OUTPUT_STREAM_CLASS = r3;
        CHANNEL_FIELD_OFFSET = getChannelFieldOffset(r3);
    }

    private ByteBufferWriter() {
    }

    static void clearCachedBuffer() {
        BUFFER.set(null);
    }

    private static byte[] getBuffer() {
        SoftReference<byte[]> r3 = BUFFER.get();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    private static long getChannelFieldOffset(Class<?> r3) {
        if (r3 != null) goto L10;
        return -1;
    L10:
        if (UnsafeUtil.hasUnsafeArrayOperations() == false) goto L12;
        return UnsafeUtil.objectFieldOffset(r3.getDeclaredField("channel"));
    L12:
        return -1;
    L13:
        return -1;
    }

    private static byte[] getOrCreateBuffer(int r3) {
        int r4 = Math.max(r3, 1024);
        byte[] r5 = getBuffer();
        if (r5 != null) goto L5;
    L8:
        byte[] r6 = new byte[r4];
        if (r4 > 16384) goto L11;
        setBuffer(r6);
    L11:
        return r6;
    L5:
        if (needToReallocate(r4, r5.length) == true) goto L8;
        return r5;
    }

    private static boolean needToReallocate(int r3, int r4) {
        if (r4 < r3) goto L4;
        return false;
    L4:
        if (r4 >= (r3 * 0.5f)) goto L9;
        return true;
    L9:
        return false;
    }

    private static Class<?> safeGetClass(String r3) {
        return Class.forName(r3);
    L4:
        return null;
    }

    private static void setBuffer(byte[] r3) {
        BUFFER.set(new SoftReference(r3));
    }

    static void write(ByteBuffer r4, OutputStream r5) throws IOException {
        int r3 = r4.position();
    L6:
        th = move-exception;
        Java8Compatibility.position(r4, r3);
        throw th;
    L4:
        if (r4.hasArray() == false) goto L9;
        r5.write(r4.array(), r4.arrayOffset() + r4.position(), r4.remaining());     // Catch: Throwable -> L6
    L15:
        Java8Compatibility.position(r4, r3);
        return;
    L9:
        if (writeToChannel(r4, r5) == true) goto L15;
        byte[] r6 = getOrCreateBuffer(r4.remaining());     // Catch: Throwable -> L6
    L12:
        if (r4.hasRemaining() == false) goto L15;
        int r7 = Math.min(r4.remaining(), r6.length);     // Catch: Throwable -> L6
        r4.get(r6, 0, r7);     // Catch: Throwable -> L6
        r5.write(r6, 0, r7);     // Catch: Throwable -> L6
        goto L12
    }

    private static boolean writeToChannel(ByteBuffer r4, OutputStream r5) throws IOException {
        long r3 = CHANNEL_FIELD_OFFSET;
        if (r3 >= 0) goto L5;
        return false;
    L5:
        if (FILE_OUTPUT_STREAM_CLASS.isInstance(r5) == false) goto L16;
        WritableByteChannel r6 = (WritableByteChannel) UnsafeUtil.getObject(r5, r3);     // Catch: ClassCastException -> L8
    L9:
        if (r6 == null) goto L17;
        r6.write(r4);
        return true;
    L17:
        return false;
    L8:
        r6 = null;
        goto L9
    L16:
        return false;
    }
}
