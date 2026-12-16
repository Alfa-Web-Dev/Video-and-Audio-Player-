package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleOutputBuffer extends OutputBuffer {
    public ByteBuffer data;
    private final SimpleDecoder<?, SimpleOutputBuffer, ?> owner;

    public SimpleOutputBuffer(SimpleDecoder<?, SimpleOutputBuffer, ?> r3) {
        this.owner = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Buffer
    public void clear() {
        super.clear();
        ByteBuffer r3 = this.data;
        if (r3 == null) goto L6;
        r3.clear();
        return;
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

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer
    public void release() {
        this.owner.releaseOutputBuffer(this);
    }
}
