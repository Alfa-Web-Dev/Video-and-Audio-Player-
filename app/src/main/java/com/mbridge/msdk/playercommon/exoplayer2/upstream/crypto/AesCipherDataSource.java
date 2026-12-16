package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AesCipherDataSource implements DataSource {
    private AesFlushingCipher cipher;
    private final byte[] secretKey;
    private final DataSource upstream;

    public AesCipherDataSource(byte[] r3, DataSource r4) {
        this.upstream = r4;
        this.secretKey = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.cipher = null;
        this.upstream.close();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.upstream.getUri();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r11) throws IOException {
        long r3 = this.upstream.open(r11);
        long r6 = CryptoUtil.getFNV64Hash(r11.key);
        this.cipher = new AesFlushingCipher(2, this.secretKey, r6, r11.absoluteStreamPosition);
        return r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws IOException {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r6 = this.upstream.read(r3, r4, r5);
        if (r6 != (-1)) goto L8;
        return -1;
    L8:
        this.cipher.updateInPlace(r3, r4, r6);
        return r6;
    }
}
