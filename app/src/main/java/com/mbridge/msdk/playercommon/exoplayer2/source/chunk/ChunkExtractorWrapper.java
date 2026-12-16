package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DummyTrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ChunkExtractorWrapper implements ExtractorOutput {
    private final SparseArray<BindingTrackOutput> bindingTrackOutputs;
    public final Extractor extractor;
    private boolean extractorInitialized;
    private final Format primaryTrackManifestFormat;
    private final int primaryTrackType;
    private Format[] sampleFormats;
    private SeekMap seekMap;
    private TrackOutputProvider trackOutputProvider;

    private static final class BindingTrackOutput implements TrackOutput {
        private final int id;
        private final Format manifestFormat;
        public Format sampleFormat;
        private TrackOutput trackOutput;
        private final int type;

        public BindingTrackOutput(int r3, int r4, Format r5) {
            this.id = r3;
            this.type = r4;
            this.manifestFormat = r5;
        }

        public void bind(TrackOutputProvider r3) {
            if (r3 != null) goto L5;
            this.trackOutput = new DummyTrackOutput();
            return;
        L5:
            TrackOutput r4 = r3.track(this.id, this.type);
            this.trackOutput = r4;
            Format r5 = this.sampleFormat;
            if (r5 == null) goto L9;
            r4.format(r5);
            return;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
        public void format(Format r3) {
            Format r4 = this.manifestFormat;
            if (r4 == null) goto L5;
            r3 = r3.copyWithManifestFormatInfo(r4);
        L5:
            this.sampleFormat = r3;
            this.trackOutput.format(r3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
        public int sampleData(ExtractorInput r3, int r4, boolean r5) throws IOException, InterruptedException {
            return this.trackOutput.sampleData(r3, r4, r5);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
        public void sampleMetadata(long r8, int r10, int r11, int r12, TrackOutput.CryptoData r13) {
            this.trackOutput.sampleMetadata(r8, r10, r11, r12, r13);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
        public void sampleData(ParsableByteArray r3, int r4) {
            this.trackOutput.sampleData(r3, r4);
        }
    }

    public interface TrackOutputProvider {
        TrackOutput track(int r3, int r4);
    }

    public ChunkExtractorWrapper(Extractor r3, int r4, Format r5) {
        this.extractor = r3;
        this.primaryTrackType = r4;
        this.primaryTrackManifestFormat = r5;
        this.bindingTrackOutputs = new SparseArray();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        Format[] r3 = new Format[this.bindingTrackOutputs.size()];
        int r4 = 0;
    L4:
        if (r4 >= this.bindingTrackOutputs.size()) goto L6;
        r3[r4] = this.bindingTrackOutputs.valueAt(r4).sampleFormat;
        r4 = r4 + 1;
        goto L4
    L6:
        this.sampleFormats = r3;
    }

    public Format[] getSampleFormats() {
        return this.sampleFormats;
    }

    public SeekMap getSeekMap() {
        return this.seekMap;
    }

    public void init(TrackOutputProvider r6, long r7) {
        this.trackOutputProvider = r6;
        if (this.extractorInitialized == true) goto L9;
        this.extractor.init(this);
        if (r7 == (-9223372036854775807L)) goto L7;
        this.extractor.seek(0, r7);
    L7:
        this.extractorInitialized = true;
        return;
    L9:
        Extractor r3 = this.extractor;
        if (r7 != (-9223372036854775807L)) goto L12;
        r7 = 0;
    L12:
        r3.seek(0, r7);
        int r8 = 0;
    L14:
        if (r8 >= this.bindingTrackOutputs.size()) goto L16;
        this.bindingTrackOutputs.valueAt(r8).bind(r6);
        r8 = r8 + 1;
        goto L14
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
    public void seekMap(SeekMap r3) {
        this.seekMap = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int r3, int r4) {
        BindingTrackOutput r5 = this.bindingTrackOutputs.get(r3);
        if (r5 == null) goto L5;
    L13:
        return r5;
    L5:
        if (this.sampleFormats != null) goto L7;
        boolean r6 = true;
    L8:
        Assertions.checkState(r6);
        if (r4 != this.primaryTrackType) goto L11;
        Format r7 = this.primaryTrackManifestFormat;
    L12:
        r5 = new BindingTrackOutput(r3, r4, r7);
        r5.bind(this.trackOutputProvider);
        this.bindingTrackOutputs.put(r3, r5);
        goto L13
    L11:
        r7 = null;
        goto L12
    L7:
        r6 = false;
        goto L8
    }
}
