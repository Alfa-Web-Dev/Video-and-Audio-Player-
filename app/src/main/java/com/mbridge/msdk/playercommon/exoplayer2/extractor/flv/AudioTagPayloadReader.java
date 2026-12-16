package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
final class AudioTagPayloadReader extends TagPayloadReader {
    private static final int AAC_PACKET_TYPE_AAC_RAW = 1;
    private static final int AAC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int AUDIO_FORMAT_AAC = 10;
    private static final int AUDIO_FORMAT_ALAW = 7;
    private static final int AUDIO_FORMAT_MP3 = 2;
    private static final int AUDIO_FORMAT_ULAW = 8;
    private static final int[] AUDIO_SAMPLING_RATE_TABLE = null;
    private int audioFormat;
    private boolean hasOutputFormat;
    private boolean hasParsedAudioDataHeader;

    static {
        AUDIO_SAMPLING_RATE_TABLE = new int[]{5512, 11025, 22050, 44100};
    }

    public AudioTagPayloadReader(TrackOutput r3) {
        super(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray r19) throws TagPayloadReader.UnsupportedFormatException {
        if (this.hasParsedAudioDataHeader == true) goto L27;
        int r3 = r19.readUnsignedByte();
        int r4 = (r3 >> 4) & 15;
        this.audioFormat = r4;
        if (r4 != 2) goto L8;
        this.output.format(Format.createAudioSampleFormat(null, "audio/mpeg", null, -1, -1, 1, AUDIO_SAMPLING_RATE_TABLE[(r3 >> 2) & 3], null, null, 0, null));
        this.hasOutputFormat = true;
    L26:
        this.hasParsedAudioDataHeader = true;
    L28:
        return true;
    L8:
        if (r4 != 7) goto L10;
    L17:
        if (r4 != 7) goto L20;
        String r5 = "audio/g711-alaw";
    L19:
        String r7 = r5;
        if ((r3 & 1) != 1) goto L24;
        int r13 = 2;
    L25:
        this.output.format(Format.createAudioSampleFormat(null, r7, null, -1, -1, 1, 8000, r13, null, null, 0, null));
        this.hasOutputFormat = true;
        goto L26
    L24:
        r13 = 3;
        goto L25
    L20:
        r5 = "audio/g711-mlaw";
        goto L19
    L10:
        if (r4 == 8) goto L17;
        if (r4 == 10) goto L26;
        throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.audioFormat);
    L27:
        r19.skipBytes(1);
        goto L28
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray r19, long r20) throws ParserException {
        if (this.audioFormat != 2) goto L6;
        int r8 = r19.bytesLeft();
        this.output.sampleData(r19, r8);
        this.output.sampleMetadata(r20, 1, r8, 0, null);
        return;
    L6:
        int r3 = r19.readUnsignedByte();
        if (r3 != 0) goto L13;
        if (this.hasOutputFormat == true) goto L13;
        int r4 = r19.bytesLeft();
        byte[] r5 = new byte[r4];
        r19.readBytes(r5, 0, r4);
        Pair<Integer, Integer> r6 = CodecSpecificDataUtil.parseAacAudioSpecificConfig(r5);
        Format r7 = Format.createAudioSampleFormat(null, "audio/mp4a-latm", null, -1, -1, ((Integer) r6.second).intValue(), ((Integer) r6.first).intValue(), Collections.singletonList(r5), null, 0, null);
        this.output.format(r7);
        this.hasOutputFormat = true;
        return;
    L13:
        if (this.audioFormat != 10) goto L17;
        if (r3 == 1) goto L17;
        return;
    L17:
        int r15 = r19.bytesLeft();
        this.output.sampleData(r19, r15);
        this.output.sampleMetadata(r20, 1, r15, 0, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
