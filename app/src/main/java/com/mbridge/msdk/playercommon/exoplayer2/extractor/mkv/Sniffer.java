package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class Sniffer {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch;

    public Sniffer() {
        this.scratch = new ParsableByteArray(8);
    }

    private long readUint(ExtractorInput r7) throws IOException, InterruptedException {
        int r3 = 0;
        r7.peekFully(this.scratch.data, 0, 1);
        int r4 = this.scratch.data[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r4 != 0) goto L6;
        return Long.MIN_VALUE;
    L6:
        int r5 = 128;
        int r6 = 0;
    L8:
        if ((r4 & r5) != 0) goto L10;
        r5 = r5 >> 1;
        r6 = r6 + 1;
        goto L8
    L10:
        int r8 = r4 & (~r5);
        r7.peekFully(this.scratch.data, 1, r6);
    L11:
        if (r3 >= r6) goto L13;
        r3 = r3 + 1;
        r8 = (this.scratch.data[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (r8 << 8);
        goto L11
    L13:
        this.peekLength += r6 + 1;
        return r8;
    }

    public boolean sniff(ExtractorInput r14) throws IOException, InterruptedException {
        long r3 = r14.getLength();
        long r4 = 1024;
        if (r3 != (-1)) goto L5;
    L8:
        int r5 = (int) r4;
        r14.peekFully(this.scratch.data, 0, 4);
        long r7 = this.scratch.readUnsignedInt();
        this.peekLength = 4;
    L10:
        if (r7 == 440786851) goto L15;
        int r6 = this.peekLength + 1;
        this.peekLength = r6;
        if (r6 == r5) goto L13;
        r14.peekFully(this.scratch.data, 0, 1);
        r7 = ((r7 << 8) & (-256)) | ((long) (this.scratch.data[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        goto L10
    L13:
        return false;
    L15:
        long r8 = readUint(r14);
        long r9 = this.peekLength;
        if (r8 == Long.MIN_VALUE) goto L36;
        if (r3 == (-1)) goto L21;
        if ((r9 + r8) >= r3) goto L36;
    L21:
        long r10 = this.peekLength;
        long r11 = r9 + r8;
        if (r10 >= r11) goto L34;
        if (readUint(r14) == Long.MIN_VALUE) goto L25;
        long r12 = readUint(r14);
        if (r12 < 0) goto L33;
        if (r12 > 2147483647L) goto L33;
        if (r12 == 0) goto L21;
        int r13 = (int) r12;
        r14.advancePeekPosition(r13);
        this.peekLength += r13;
    L33:
        return false;
    L25:
        return false;
    L34:
        if (r10 != r11) goto L36;
        return true;
    L36:
        return false;
    L5:
        if (r3 > 1024) goto L8;
        r4 = r3;
        goto L8
    }
}
