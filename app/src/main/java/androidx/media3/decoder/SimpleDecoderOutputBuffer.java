package androidx.media3.decoder;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class SimpleDecoderOutputBuffer extends DecoderOutputBuffer {

    @Nullable
    public ByteBuffer data;
    private final DecoderOutputBuffer.Owner<SimpleDecoderOutputBuffer> owner;

    public SimpleDecoderOutputBuffer(DecoderOutputBuffer.Owner<SimpleDecoderOutputBuffer> r3) {
        this.owner = r3;
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    public void clear() {
        super.clear();
        ByteBuffer r3 = this.data;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    public ByteBuffer grow(int r5) {
        ByteBuffer r3 = (ByteBuffer) Preconditions.t(this.data);
        if (r5 < r3.limit()) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        ByteBuffer r6 = ByteBuffer.allocateDirect(r5).order(ByteOrder.nativeOrder());
        int r7 = r3.position();
        r3.position(0);
        r6.put(r3);
        r6.position(r7);
        r6.limit(r5);
        this.data = r6;
        return r6;
    L5:
        r4 = false;
        goto L6
    }

    public ByteBuffer init(long r3, int r4) {
        this.timeUs = r3;
        ByteBuffer r5 = this.data;
        if (r5 != null) goto L5;
    L6:
        this.data = ByteBuffer.allocateDirect(r4).order(ByteOrder.nativeOrder());
    L7:
        this.data.position(0);
        this.data.limit(r4);
        return this.data;
    L5:
        if (r5.capacity() >= r4) goto L7;
        goto L6
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer
    public void release() {
        this.owner.releaseOutputBuffer(this);
    }
}
