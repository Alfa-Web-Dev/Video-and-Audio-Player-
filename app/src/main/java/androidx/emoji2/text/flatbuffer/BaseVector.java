package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class BaseVector {
    protected ByteBuffer bb;
    private int element_size;
    private int length;
    private int vector;

    public BaseVector() {
    }

    protected int __element(int r3) {
        return this.vector + (r3 * this.element_size);
    }

    protected void __reset(int r3, int r4, ByteBuffer r5) {
        this.bb = r5;
        if (r5 == null) goto L6;
        this.vector = r3;
        this.length = r5.getInt(r3 - 4);
        this.element_size = r4;
        return;
    L6:
        this.vector = 0;
        this.length = 0;
        this.element_size = 0;
    }

    protected int __vector() {
        return this.vector;
    }

    public int length() {
        return this.length;
    }

    public void reset() {
        __reset(0, 0, null);
    }
}
