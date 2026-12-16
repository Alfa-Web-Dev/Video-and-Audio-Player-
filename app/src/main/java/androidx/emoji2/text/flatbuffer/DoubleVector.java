package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class DoubleVector extends BaseVector {
    public DoubleVector() {
    }

    public DoubleVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 8, r4);
        return this;
    }

    public double get(int r3) {
        return this.bb.getDouble(__element(r3));
    }
}
