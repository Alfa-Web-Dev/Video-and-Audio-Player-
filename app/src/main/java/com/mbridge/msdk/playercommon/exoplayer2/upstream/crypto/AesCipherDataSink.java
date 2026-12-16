package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AesCipherDataSink implements DataSink {
    private AesFlushingCipher cipher;
    private final byte[] scratch;
    private final byte[] secretKey;
    private final DataSink wrappedDataSink;

    public AesCipherDataSink(byte[] r3, DataSink r4) {
        this(r3, r4, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void close() throws IOException {
        this.cipher = null;
        this.wrappedDataSink.close();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void open(DataSpec r9) throws IOException {
        this.wrappedDataSink.open(r9);
        long r4 = CryptoUtil.getFNV64Hash(r9.key);
        this.cipher = new AesFlushingCipher(1, this.secretKey, r4, r9.absoluteStreamPosition);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void write(byte[] r11, int r12, int r13) throws IOException {
        if (this.scratch != null) goto L6;
        this.cipher.updateInPlace(r11, r12, r13);
        this.wrappedDataSink.write(r11, r12, r13);
        return;
    L6:
        int r3 = 0;
    L7:
        if (r3 >= r13) goto L9;
        int r7 = Math.min(r13 - r3, this.scratch.length);
        byte[] r5 = r11;
        this.cipher.update(r5, r12 + r3, r7, this.scratch, 0);
        this.wrappedDataSink.write(this.scratch, 0, r7);
        r3 = r3 + r7;
        r11 = r5;
        goto L7
    }

    public AesCipherDataSink(byte[] r3, DataSink r4, byte[] r5) {
        this.wrappedDataSink = r4;
        this.secretKey = r3;
        this.scratch = r5;
    }
}
