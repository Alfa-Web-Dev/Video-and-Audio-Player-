package androidx.media3.muxer;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class BoxUtils {
    private static final int BOX_SIZE_BYTES = 4;
    private static final int BOX_TYPE_BYTES = 4;

    private BoxUtils() {
    }

    public static ByteBuffer concatenateBuffers(ByteBuffer... r5) {
        int r3 = r5.length;
        int r4 = 0;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r7 = r7 + r5[r6].remaining();
        r6 = r6 + 1;
        goto L3
    L5:
        ByteBuffer r8 = ByteBuffer.allocate(r7);
        int r9 = r5.length;
    L6:
        if (r4 >= r9) goto L8;
        r8.put(r5[r4]);
        r4 = r4 + 1;
        goto L6
    L8:
        r8.flip();
        return r8;
    }

    public static ByteBuffer wrapBoxesIntoBox(String r4, List<ByteBuffer> r5) {
        int r3 = 8;
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r7 >= r5.size()) goto L6;
        r3 = r3 + r5.get(r7).remaining();
        r7 = r7 + 1;
        goto L4
    L6:
        ByteBuffer r8 = ByteBuffer.allocate(r3);
        r8.putInt(r3);
        r8.put(r4.getBytes(StandardCharsets.UTF_8), 0, 4);
    L8:
        if (r6 >= r5.size()) goto L10;
        r8.put(r5.get(r6));
        r6 = r6 + 1;
        goto L8
    L10:
        r8.flip();
        return r8;
    }

    public static ByteBuffer wrapIntoBox(String r3, ByteBuffer r4) {
        return wrapIntoBox(r3.getBytes(StandardCharsets.UTF_8), r4);
    }

    public static ByteBuffer wrapIntoBox(byte[] r3, ByteBuffer r4) {
        ByteBuffer r5 = ByteBuffer.allocate(r4.remaining() + 8);
        r5.putInt(r4.remaining() + 8);
        r5.put(r3, 0, 4);
        r5.put(r4);
        r5.flip();
        return r5;
    }
}
