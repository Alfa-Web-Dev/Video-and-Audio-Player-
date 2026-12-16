package androidx.media3.muxer;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class LinearByteBufferAllocator implements ByteBufferAllocator {
    private ByteBuffer memoryPool;

    public LinearByteBufferAllocator(int r3) {
        if (r3 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        this.memoryPool = ByteBuffer.allocateDirect(r3);
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.muxer.ByteBufferAllocator
    public ByteBuffer allocate(int r4) {
        if (r4 < 0) goto L4;
        boolean r3 = true;
    L5:
        Preconditions.d(r3);
        if (this.memoryPool.remaining() >= r4) goto L8;
        this.memoryPool = ByteBuffer.allocateDirect(Math.max(r4, this.memoryPool.capacity() * 2));
    L8:
        ByteBuffer r5 = this.memoryPool.slice();
        ByteBuffer r6 = this.memoryPool;
        r6.position(r6.position() + r4);
        r5.limit(r4);
        return r5;
    L4:
        r3 = false;
        goto L5
    }

    public void reset() {
        this.memoryPool.clear();
    }
}
