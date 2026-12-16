package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
final class VorbisReader extends StreamReader {
    private VorbisUtil.CommentHeader commentHeader;
    private int previousPacketBlockSize;
    private boolean seenFirstAudioPacket;
    private VorbisUtil.VorbisIdHeader vorbisIdHeader;
    private VorbisSetup vorbisSetup;

    static final class VorbisSetup {
        public final VorbisUtil.CommentHeader commentHeader;
        public final int iLogModes;
        public final VorbisUtil.VorbisIdHeader idHeader;
        public final VorbisUtil.Mode[] modes;
        public final byte[] setupHeaderData;

        public VorbisSetup(VorbisUtil.VorbisIdHeader r3, VorbisUtil.CommentHeader r4, byte[] r5, VorbisUtil.Mode[] r6, int r7) {
            this.idHeader = r3;
            this.commentHeader = r4;
            this.setupHeaderData = r5;
            this.modes = r6;
            this.iLogModes = r7;
        }
    }

    VorbisReader() {
    }

    static void appendNumberOfSamples(ParsableByteArray r6, long r7) {
        r6.setLimit(r6.limit() + 4);
        r6.data[r6.limit() - 4] = (byte) (r7 & 255);
        r6.data[r6.limit() - 3] = (byte) ((r7 >>> 8) & 255);
        r6.data[r6.limit() - 2] = (byte) ((r7 >>> 16) & 255);
        r6.data[r6.limit() - 1] = (byte) ((r7 >>> 24) & 255);
    }

    private static int decodeBlockSize(byte r3, VorbisSetup r4) {
        int r5 = readBits(r3, r4.iLogModes, 1);
        if (r4.modes[r5].blockFlag == true) goto L7;
        return r4.idHeader.blockSize0;
    L7:
        return r4.idHeader.blockSize1;
    }

    static int readBits(byte r3, int r4, int r5) {
        return (r3 >> r5) & (255 >>> (8 - r4));
    }

    public static boolean verifyBitstreamType(ParsableByteArray r3) {
        return VorbisUtil.verifyVorbisHeaderCapturePattern(1, r3, true);
    L5:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
    protected void onSeekEnd(long r3) {
        super.onSeekEnd(r3);
        int r4 = 0;
        if (r3 == 0) goto L5;
        boolean r5 = true;
    L6:
        this.seenFirstAudioPacket = r5;
        VorbisUtil.VorbisIdHeader r6 = this.vorbisIdHeader;
        if (r6 == null) goto L9;
        r4 = r6.blockSize0;
    L9:
        this.previousPacketBlockSize = r4;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
    protected long preparePayload(ParsableByteArray r5) {
        int r3 = 0;
        byte r4 = r5.data[0];
        if ((r4 & 1) != 1) goto L6;
        return -1;
    L6:
        int r6 = decodeBlockSize(r4, this.vorbisSetup);
        if (this.seenFirstAudioPacket == false) goto L9;
        r3 = (this.previousPacketBlockSize + r6) / 4;
    L9:
        long r7 = r3;
        appendNumberOfSamples(r5, r7);
        this.seenFirstAudioPacket = true;
        this.previousPacketBlockSize = r6;
        return r7;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
    protected boolean readHeaders(ParsableByteArray r12, long r13, StreamReader.SetupData r15) throws IOException, InterruptedException {
        if (this.vorbisSetup == null) goto L6;
        return false;
    L6:
        VorbisSetup r14 = readSetupHeaders(r12);
        this.vorbisSetup = r14;
        if (r14 != null) goto L9;
        return true;
    L9:
        ArrayList r7 = new ArrayList();
        r7.add(this.vorbisSetup.idHeader.data);
        r7.add(this.vorbisSetup.setupHeaderData);
        VorbisUtil.VorbisIdHeader r16 = this.vorbisSetup.idHeader;
        r15.format = Format.createAudioSampleFormat(null, "audio/vorbis", null, r16.bitrateNominal, -1, r16.channels, (int) r16.sampleRate, r7, null, 0, null);
        return true;
    }

    VorbisSetup readSetupHeaders(ParsableByteArray r8) throws IOException {
        if (this.vorbisIdHeader != null) goto L7;
        this.vorbisIdHeader = VorbisUtil.readVorbisIdentificationHeader(r8);
        return null;
    L7:
        if (this.commentHeader != null) goto L10;
        this.commentHeader = VorbisUtil.readVorbisCommentHeader(r8);
        return null;
    L10:
        byte[] r4 = new byte[r8.limit()];
        System.arraycopy(r8.data, 0, r4, 0, r8.limit());
        VorbisUtil.Mode[] r5 = VorbisUtil.readVorbisModes(r8, this.vorbisIdHeader.channels);
        return new VorbisSetup(this.vorbisIdHeader, this.commentHeader, r4, r5, VorbisUtil.iLog(r5.length - 1));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
    protected void reset(boolean r3) {
        super.reset(r3);
        if (r3 == false) goto L5;
        this.vorbisSetup = null;
        this.vorbisIdHeader = null;
        this.commentHeader = null;
    L5:
        this.previousPacketBlockSize = 0;
        this.seenFirstAudioPacket = false;
    }
}
