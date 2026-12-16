package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ByteBufferAllocator {
    public static final ByteBufferAllocator DEFAULT = null;

    static {
        DEFAULT = new b();
    }

    ByteBuffer allocate(int r3);
}
