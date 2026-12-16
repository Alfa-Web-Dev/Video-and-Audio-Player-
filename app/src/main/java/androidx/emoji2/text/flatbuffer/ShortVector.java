package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ShortVector extends BaseVector {
    public ShortVector() {
    }

    public ShortVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 2, r4);
        return this;
    }

    public short get(int r3) {
        return this.bb.getShort(__element(r3));
    }

    public int getAsUnsigned(int r3) {
        return get(r3) & 65535;
    }
}
