package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;

/* JADX INFO: loaded from: classes5.dex */
final class VideoTagPayloadReader extends TagPayloadReader {
    private static final int AVC_PACKET_TYPE_AVC_NALU = 1;
    private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int VIDEO_CODEC_AVC = 7;
    private static final int VIDEO_FRAME_KEYFRAME = 1;
    private static final int VIDEO_FRAME_VIDEO_INFO = 5;
    private int frameType;
    private boolean hasOutputFormat;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int nalUnitLengthFieldLength;

    public VideoTagPayloadReader(TrackOutput r3) {
        super(r3);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray r4) throws TagPayloadReader.UnsupportedFormatException {
        int r5 = r4.readUnsignedByte();
        int r3 = (r5 >> 4) & 15;
        int r6 = r5 & 15;
        if (r6 != 7) goto L11;
        this.frameType = r3;
        if (r3 == 5) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + r6);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray r13, long r14) throws ParserException {
        int r3 = r13.readUnsignedByte();
        long r4 = r14 + (((long) r13.readInt24()) * 1000);
        if (r3 == 0) goto L5;
    L8:
        if (r3 == 1) goto L10;
        return;
    L10:
        if (this.hasOutputFormat == false) goto L23;
        byte[] r5 = this.nalLength.data;
        r5[0] = 0;
        r5[1] = 0;
        r5[2] = 0;
        int r6 = 4 - this.nalUnitLengthFieldLength;
        int r7 = 0;
    L13:
        if (r13.bytesLeft() <= 0) goto L15;
        r13.readBytes(this.nalLength.data, r6, this.nalUnitLengthFieldLength);
        this.nalLength.setPosition(0);
        int r8 = this.nalLength.readUnsignedIntToInt();
        this.nalStartCode.setPosition(0);
        this.output.sampleData(this.nalStartCode, 4);
        this.output.sampleData(r13, r8);
        r7 = (r7 + 4) + r8;
        goto L13
    L15:
        TrackOutput r9 = this.output;
        if (this.frameType != 1) goto L18;
        int r10 = 1;
    L19:
        r9.sampleMetadata(r4, r10, r7, 0, null);
        return;
    L18:
        r10 = 0;
        goto L19
    L23:
        return;
    L5:
        if (this.hasOutputFormat == true) goto L8;
        ParsableByteArray r11 = new ParsableByteArray(new byte[r13.bytesLeft()]);
        r13.readBytes(r11.data, 0, r13.bytesLeft());
        AvcConfig r15 = AvcConfig.parse(r11);
        this.nalUnitLengthFieldLength = r15.nalUnitLengthFieldLength;
        this.output.format(Format.createVideoSampleFormat(null, "video/avc", null, -1, -1, r15.width, r15.height, -1.0f, r15.initializationData, -1, r15.pixelWidthAspectRatio, null));
        this.hasOutputFormat = true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
