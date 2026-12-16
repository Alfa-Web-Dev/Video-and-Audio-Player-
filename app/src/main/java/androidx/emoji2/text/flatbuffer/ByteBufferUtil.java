package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ByteBufferUtil {
    public ByteBufferUtil() {
    }

    public static int getSizePrefix(ByteBuffer r3) {
        return r3.getInt(r3.position());
    }

    public static ByteBuffer removeSizePrefix(ByteBuffer r3) {
        ByteBuffer r4 = r3.duplicate();
        r4.position(r4.position() + 4);
        return r4;
    }
}
