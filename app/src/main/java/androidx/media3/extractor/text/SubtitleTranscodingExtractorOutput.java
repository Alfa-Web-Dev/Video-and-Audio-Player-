package androidx.media3.extractor.text;

import android.util.SparseArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SubtitleTranscodingExtractorOutput implements ExtractorOutput {
    private final ExtractorOutput delegate;
    private boolean hasNonTextTracks;
    private final SubtitleParser.Factory subtitleParserFactory;
    private final SparseArray<SubtitleTranscodingTrackOutput> textTrackOutputs;

    public SubtitleTranscodingExtractorOutput(ExtractorOutput r3, SubtitleParser.Factory r4) {
        this.delegate = r3;
        this.subtitleParserFactory = r4;
        this.textTrackOutputs = new SparseArray();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.delegate.endTracks();
        if (this.hasNonTextTracks == false) goto L8;
        int r3 = 0;
    L6:
        if (r3 >= this.textTrackOutputs.size()) goto L10;
        this.textTrackOutputs.valueAt(r3).shouldSuppressParsingErrors(true);
        r3 = r3 + 1;
        goto L6
    L10:
        return;
    }

    public void resetSubtitleParsers() {
        int r3 = 0;
    L4:
        if (r3 >= this.textTrackOutputs.size()) goto L6;
        this.textTrackOutputs.valueAt(r3).resetSubtitleParser();
        r3 = r3 + 1;
        goto L4
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void seekMap(SeekMap r3) {
        this.delegate.seekMap(r3);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int r3, int r4) {
        if (r4 == 3) goto L6;
        this.hasNonTextTracks = true;
        return this.delegate.track(r3, r4);
    L6:
        SubtitleTranscodingTrackOutput r5 = this.textTrackOutputs.get(r3);
        if (r5 == null) goto L9;
        return r5;
    L9:
        SubtitleTranscodingTrackOutput r6 = new SubtitleTranscodingTrackOutput(this.delegate.track(r3, r4), this.subtitleParserFactory);
        this.textTrackOutputs.put(r3, r6);
        return r6;
    }
}
