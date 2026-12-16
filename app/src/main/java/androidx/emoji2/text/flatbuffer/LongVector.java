package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class LongVector extends BaseVector {
    public LongVector() {
    }

    public LongVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 8, r4);
        return this;
    }

    public long get(int r3) {
        return this.bb.getLong(__element(r3));
    }
}
