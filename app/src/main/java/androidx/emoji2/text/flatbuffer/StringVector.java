package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class StringVector extends BaseVector {
    private Utf8 utf8;

    public StringVector() {
        this.utf8 = Utf8.getDefault();
    }

    public StringVector __assign(int r3, int r4, ByteBuffer r5) {
        __reset(r3, r4, r5);
        return this;
    }

    public String get(int r3) {
        return Table.__string(__element(r3), this.bb, this.utf8);
    }
}
