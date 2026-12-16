package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ForwardingExtractorOutput implements ExtractorOutput {
    private final ExtractorOutput output;

    public ForwardingExtractorOutput(ExtractorOutput r3) {
        this.output = r3;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.output.endTracks();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void seekMap(SeekMap r3) {
        this.output.seekMap(r3);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int r3, int r4) {
        return this.output.track(r3, r4);
    }
}
