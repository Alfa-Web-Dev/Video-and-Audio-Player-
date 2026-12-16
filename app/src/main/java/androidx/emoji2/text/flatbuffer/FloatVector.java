package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class FloatVector extends BaseVector {
    public FloatVector() {
    }

    public FloatVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 4, r4);
        return this;
    }

    public float get(int r3) {
        return this.bb.getFloat(__element(r3));
    }
}
