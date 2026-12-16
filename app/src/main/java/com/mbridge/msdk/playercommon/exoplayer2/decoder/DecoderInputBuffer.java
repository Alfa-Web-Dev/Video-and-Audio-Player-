package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class DecoderInputBuffer extends Buffer {
    public static final int BUFFER_REPLACEMENT_MODE_DIRECT = 2;
    public static final int BUFFER_REPLACEMENT_MODE_DISABLED = 0;
    public static final int BUFFER_REPLACEMENT_MODE_NORMAL = 1;
    private final int bufferReplacementMode;
    public final CryptoInfo cryptoInfo;
    public ByteBuffer data;
    public long timeUs;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BufferReplacementMode {
    }

    public DecoderInputBuffer(int r3) {
        this.cryptoInfo = new CryptoInfo();
        this.bufferReplacementMode = r3;
    }

    private ByteBuffer createReplacementByteBuffer(int r5) {
        int r3 = this.bufferReplacementMode;
        if (r3 != 1) goto L7;
        return ByteBuffer.allocate(r5);
    L7:
        if (r3 == 2) goto L9;
        ByteBuffer r4 = this.data;
        if (r4 != null) goto L13;
        int r6 = 0;
    L15:
        throw new IllegalStateException("Buffer too small (" + r6 + " < " + r5 + ")");
    L13:
        r6 = r4.capacity();
        goto L15
    L9:
        return ByteBuffer.allocateDirect(r5);
    }

    public static DecoderInputBuffer newFlagsOnlyInstance() {
        return new DecoderInputBuffer(0);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Buffer
    public void clear() {
        super.clear();
        ByteBuffer r3 = this.data;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    public void ensureSpaceForWrite(int r4) throws IllegalStateException {
        ByteBuffer r3 = this.data;
        if (r3 != null) goto L6;
        this.data = createReplacementByteBuffer(r4);
        return;
    L6:
        int r5 = r3.capacity();
        int r6 = this.data.position();
        int r7 = r4 + r6;
        if (r5 < r7) goto L9;
        return;
    L9:
        ByteBuffer r8 = createReplacementByteBuffer(r7);
        if (r6 <= 0) goto L12;
        this.data.position(0);
        this.data.limit(r6);
        r8.put(this.data);
    L12:
        this.data = r8;
    }

    public final void flip() {
        this.data.flip();
    }

    public final boolean isEncrypted() {
        return getFlag(1073741824);
    }

    public final boolean isFlagsOnly() {
        if (this.data == null) goto L5;
        return false;
    L5:
        if (this.bufferReplacementMode != 0) goto L10;
        return true;
    L10:
        return false;
    }
}
