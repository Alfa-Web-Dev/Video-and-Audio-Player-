package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
@Deprecated
public final class DummyExtractorOutput implements ExtractorOutput {
    public DummyExtractorOutput() {
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void seekMap(SeekMap r3) {
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int r3, int r4) {
        return new DiscardingTrackOutput();
    }
}
