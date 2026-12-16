package ads_mobile_sdk;

import android.util.Pair;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class wd4 {
    public static Pair a(RandomAccessFile r10, int r11) {
        if (r11 < 0) goto L29;
        if (r11 > 65535) goto L29;
        long r3 = r10.length();
        if (r3 >= 22) goto L8;
        return null;
    L8:
        ByteBuffer r12 = ByteBuffer.allocate(((int) Math.min(r11, r3 - 22)) + 22);
        ByteOrder r4 = ByteOrder.LITTLE_ENDIAN;
        r12.order(r4);
        long r5 = r3 - ((long) r12.capacity());
        r10.seek(r5);
        r10.readFully(r12.array(), r12.arrayOffset(), r12.capacity());
        if (r12.order() != r4) goto L27;
        int r13 = r12.capacity();
        if (r13 < 22) goto L21;
        int r14 = r13 - 22;
        int r6 = Math.min(r14, 65535);
        int r7 = 0;
    L14:
        if (r7 >= r6) goto L21;
        int r8 = r14 - r7;
        if (r12.getInt(r8) != 101010256) goto L20;
        if ((r12.getShort(r8 + 20) & 65535) != r7) goto L20;
    L22:
        if (r8 != (-1)) goto L24;
        return null;
    L24:
        r12.position(r8);
        ByteBuffer r15 = r12.slice();
        r15.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(r15, Long.valueOf(r5 + ((long) r8)));
    L20:
        r7 = r7 + 1;
    L21:
        r8 = -1;
        goto L22
    L27:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    L29:
        throw new IllegalArgumentException(pk.a("maxCommentSize: ", r11));
    }
}
