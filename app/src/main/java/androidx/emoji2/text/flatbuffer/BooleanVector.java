package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class BooleanVector extends BaseVector {
    public BooleanVector() {
    }

    public BooleanVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 1, r4);
        return this;
    }

    public boolean get(int r3) {
        if (this.bb.get(__element(r3)) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
