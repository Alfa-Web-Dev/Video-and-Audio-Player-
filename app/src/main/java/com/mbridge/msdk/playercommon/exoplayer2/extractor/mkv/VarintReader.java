package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class VarintReader {
    private static final int STATE_BEGIN_READING = 0;
    private static final int STATE_READ_CONTENTS = 1;
    private static final long[] VARINT_LENGTH_MASKS = null;
    private int length;
    private final byte[] scratch;
    private int state;

    static {
        VARINT_LENGTH_MASKS = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public VarintReader() {
        this.scratch = new byte[8];
    }

    public static long assembleVarint(byte[] r6, int r7, boolean r8) {
        long r3 = ((long) r6[0]) & 255;
        if (r8 == false) goto L5;
        r3 = r3 & (~VARINT_LENGTH_MASKS[r7 - 1]);
    L5:
        int r9 = 1;
    L6:
        if (r9 >= r7) goto L8;
        r3 = (r3 << 8) | (((long) r6[r9]) & 255);
        r9 = r9 + 1;
        goto L6
    L8:
        return r3;
    }

    public static int parseUnsignedVarintLength(int r6) {
        int r3 = 0;
    L3:
        long[] r4 = VARINT_LENGTH_MASKS;
        if (r3 >= r4.length) goto L8;
        long r5 = r4[r3] & ((long) r6);
        r3 = r3 + 1;
        if (r5 == 0) goto L3;
        return r3;
    L8:
        return -1;
    }

    public int getLastLength() {
        return this.length;
    }

    public long readUnsignedVarint(ExtractorInput r4, boolean r5, boolean r6, int r7) throws IOException, InterruptedException {
        if (this.state == 0) goto L5;
    L13:
        int r8 = this.length;
        if (r8 <= r7) goto L17;
        this.state = 0;
        return -2;
    L17:
        if (r8 == 1) goto L19;
        r4.readFully(this.scratch, 1, r8 - 1);
    L19:
        this.state = 0;
        return assembleVarint(this.scratch, this.length, r6);
    L5:
        if (r4.readFully(this.scratch, 0, 1, r5) == true) goto L8;
        return -1;
    L8:
        int r9 = parseUnsignedVarintLength(this.scratch[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.length = r9;
        if (r9 == (-1)) goto L12;
        this.state = 1;
        goto L13
    L12:
        throw new IllegalStateException("No valid varint length mask found");
    }

    public void reset() {
        this.state = 0;
        this.length = 0;
    }
}
