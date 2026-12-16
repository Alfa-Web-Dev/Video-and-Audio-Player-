package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Struct {
    protected ByteBuffer bb;
    protected int bb_pos;

    public Struct() {
    }

    protected void __reset(int r3, ByteBuffer r4) {
        this.bb = r4;
        if (r4 == null) goto L6;
        this.bb_pos = r3;
        return;
    L6:
        this.bb_pos = 0;
    }

    public void __reset() {
        __reset(0, null);
    }
}
