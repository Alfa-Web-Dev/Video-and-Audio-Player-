package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataSource dataSource;
    private byte[] peekBuffer;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final byte[] scratchSpace;
    private final long streamLength;

    public DefaultExtractorInput(DataSource r3, long r4, long r5) {
        this.dataSource = r3;
        this.position = r4;
        this.streamLength = r5;
        this.peekBuffer = new byte[65536];
        this.scratchSpace = new byte[4096];
    }

    private void commitBytesRead(int r5) {
        if (r5 == (-1)) goto L6;
        this.position += (long) r5;
        return;
    }

    private void ensureSpaceForPeek(int r4) {
        int r3 = this.peekBufferPosition + r4;
        byte[] r5 = this.peekBuffer;
        if (r3 <= r5.length) goto L6;
        int r6 = Util.constrainValue(r5.length * 2, 65536 + r3, r3 + 524288);
        this.peekBuffer = Arrays.copyOf(this.peekBuffer, r6);
        return;
    }

    private int readFromDataSource(byte[] r3, int r4, int r5, int r6, boolean r7) throws InterruptedException, IOException {
        if (Thread.interrupted() == true) goto L14;
        int r8 = this.dataSource.read(r3, r4 + r6, r5 - r6);
        if (r8 != (-1)) goto L12;
        if (r6 != 0) goto L10;
        if (r7 == false) goto L10;
        return -1;
    L10:
        throw new EOFException();
    L12:
        return r6 + r8;
    L14:
        throw new InterruptedException();
    }

    private int readFromPeekBuffer(byte[] r3, int r4, int r5) {
        int r6 = this.peekBufferLength;
        if (r6 != 0) goto L5;
        return 0;
    L5:
        int r7 = Math.min(r6, r5);
        System.arraycopy(this.peekBuffer, 0, r3, r4, r7);
        updatePeekBuffer(r7);
        return r7;
    }

    private int skipFromPeekBuffer(int r3) {
        int r4 = Math.min(this.peekBufferLength, r3);
        updatePeekBuffer(r4);
        return r4;
    }

    private void updatePeekBuffer(int r6) {
        int r3 = this.peekBufferLength - r6;
        this.peekBufferLength = r3;
        this.peekBufferPosition = 0;
        byte[] r4 = this.peekBuffer;
        if (r3 >= (r4.length - 524288)) goto L5;
        byte[] r5 = new byte[65536 + r3];
    L6:
        System.arraycopy(r4, r6, r5, 0, r3);
        this.peekBuffer = r5;
        return;
    L5:
        r5 = r4;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean advancePeekPosition(int r8, boolean r9) throws IOException, InterruptedException {
        ensureSpaceForPeek(r8);
        int r5 = Math.min(this.peekBufferLength - this.peekBufferPosition, r8);
    L3:
        if (r5 >= r8) goto L9;
        int r4 = r8;
        boolean r6 = r9;
        r5 = readFromDataSource(this.peekBuffer, this.peekBufferPosition, r4, r5, r6);
        if (r5 == (-1)) goto L6;
        r8 = r4;
        r9 = r6;
        goto L3
    L6:
        return false;
    L9:
        int r7 = r8;
        int r10 = this.peekBufferPosition + r7;
        this.peekBufferPosition = r10;
        this.peekBufferLength = Math.max(this.peekBufferLength, r10);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.streamLength;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.position;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean peekFully(byte[] r3, int r4, int r5, boolean r6) throws IOException, InterruptedException {
        if (advancePeekPosition(r5, r6) == true) goto L6;
        return false;
    L6:
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - r5, r3, r4, r5);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public int read(byte[] r8, int r9, int r10) throws IOException, InterruptedException {
        int r3 = readFromPeekBuffer(r8, r9, r10);
        if (r3 != 0) goto L6;
        r3 = readFromDataSource(r8, r9, r10, 0, true);
    L6:
        commitBytesRead(r3);
        return r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean readFully(byte[] r8, int r9, int r10, boolean r11) throws IOException, InterruptedException {
        int r5 = readFromPeekBuffer(r8, r9, r10);
    L4:
        if (r5 >= r10) goto L7;
        if (r5 == (-1)) goto L7;
        r5 = readFromDataSource(r8, r9, r10, r5, r11);
    L7:
        commitBytesRead(r5);
        if (r5 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long r3, E r5) throws Throwable {
        if (r3 < 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        this.position = r3;
        throw r5;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public int skip(int r8) throws IOException, InterruptedException {
        int r3 = skipFromPeekBuffer(r8);
        if (r3 != 0) goto L6;
        byte[] r4 = this.scratchSpace;
        r3 = readFromDataSource(r4, 0, Math.min(r8, r4.length), 0, true);
    L6:
        commitBytesRead(r3);
        return r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean skipFully(int r8, boolean r9) throws IOException, InterruptedException {
        int r5 = skipFromPeekBuffer(r8);
    L4:
        if (r5 >= r8) goto L7;
        if (r5 == (-1)) goto L7;
        int r4 = Math.min(r8, this.scratchSpace.length + r5);
        r5 = readFromDataSource(this.scratchSpace, -r5, r4, r5, r9);
    L7:
        commitBytesRead(r5);
        if (r5 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void peekFully(byte[] r3, int r4, int r5) throws IOException, InterruptedException {
        peekFully(r3, r4, r5, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] r3, int r4, int r5) throws IOException, InterruptedException {
        readFully(r3, r4, r5, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void advancePeekPosition(int r3) throws IOException, InterruptedException {
        advancePeekPosition(r3, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void skipFully(int r3) throws IOException, InterruptedException {
        skipFully(r3, false);
    }
}
