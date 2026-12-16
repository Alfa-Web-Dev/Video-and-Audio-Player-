package androidx.emoji2.text.flatbuffer;

import androidx.media3.muxer.MuxerUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class IntVector extends BaseVector {
    public IntVector() {
    }

    public IntVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 4, r4);
        return this;
    }

    public int get(int r3) {
        return this.bb.getInt(__element(r3));
    }

    public long getAsUnsigned(int r5) {
        return ((long) get(r5)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }
}
