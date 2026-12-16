package androidx.emoji2.text.flatbuffer;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ByteVector extends BaseVector {
    public ByteVector() {
    }

    public ByteVector __assign(int r3, ByteBuffer r4) {
        __reset(r3, 1, r4);
        return this;
    }

    public byte get(int r3) {
        return this.bb.get(__element(r3));
    }

    public int getAsUnsigned(int r3) {
        return get(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
