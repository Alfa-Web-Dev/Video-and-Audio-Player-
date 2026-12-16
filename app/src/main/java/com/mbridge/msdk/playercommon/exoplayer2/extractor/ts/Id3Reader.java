package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes5.dex */
public final class Id3Reader implements ElementaryStreamReader {
    private static final int ID3_HEADER_SIZE = 10;
    private static final String TAG = "Id3Reader";
    private final ParsableByteArray id3Header;
    private TrackOutput output;
    private int sampleBytesRead;
    private int sampleSize;
    private long sampleTimeUs;
    private boolean writingSample;

    public Id3Reader() {
        this.id3Header = new ParsableByteArray(10);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray r8) {
        if (this.writingSample == true) goto L5;
        return;
    L5:
        int r3 = r8.bytesLeft();
        int r4 = this.sampleBytesRead;
        if (r4 >= 10) goto L19;
        int r5 = Math.min(r3, 10 - r4);
        System.arraycopy(r8.data, r8.getPosition(), this.id3Header.data, this.sampleBytesRead, r5);
        if ((this.sampleBytesRead + r5) != 10) goto L19;
        this.id3Header.setPosition(0);
        if (73 == this.id3Header.readUnsignedByte()) goto L12;
    L17:
        Log.w(TAG, "Discarding invalid ID3 tag");
        this.writingSample = false;
        return;
    L12:
        if (68 != this.id3Header.readUnsignedByte()) goto L17;
        if (51 != this.id3Header.readUnsignedByte()) goto L17;
        this.id3Header.skipBytes(3);
        this.sampleSize = this.id3Header.readSynchSafeInt() + 10;
    L19:
        int r6 = Math.min(r3, this.sampleSize - this.sampleBytesRead);
        this.output.sampleData(r8, r6);
        this.sampleBytesRead += r6;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput r4, TsPayloadReader.TrackIdGenerator r5) {
        r5.generateNewId();
        TrackOutput r6 = r4.track(r5.getTrackId(), 4);
        this.output = r6;
        r6.format(Format.createSampleFormat(r5.getFormatId(), "application/id3", null, -1, null));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
        if (this.writingSample == false) goto L11;
        int r5 = this.sampleSize;
        if (r5 != 0) goto L7;
        return;
    L7:
        if (this.sampleBytesRead != r5) goto L13;
        this.output.sampleMetadata(this.sampleTimeUs, 1, r5, 0, null);
        this.writingSample = false;
        return;
    L13:
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r3, boolean r4) {
        if (r4 == true) goto L4;
        return;
    L4:
        this.writingSample = true;
        this.sampleTimeUs = r3;
        this.sampleSize = 0;
        this.sampleBytesRead = 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.writingSample = false;
    }
}
