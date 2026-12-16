package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class UnionVector extends BaseVector {
    public UnionVector() {
    }

    public UnionVector __assign(int r3, int r4, ByteBuffer r5) {
        __reset(r3, r4, r5);
        return this;
    }

    public Table get(Table r3, int r4) {
        return Table.__union(r3, __element(r4), this.bb);
    }
}
