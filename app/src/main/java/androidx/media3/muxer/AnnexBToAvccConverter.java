package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface AnnexBToAvccConverter {
    public static final AnnexBToAvccConverter DEFAULT = null;

    static {
        DEFAULT = new AnonymousClass1();
    }

    ByteBuffer process(ByteBuffer r3);

    default ByteBuffer process(ByteBuffer r3, ByteBufferAllocator r4) {
        return process(r3);
    }
}
