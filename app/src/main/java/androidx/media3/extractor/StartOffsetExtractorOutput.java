package androidx.media3.extractor;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class StartOffsetExtractorOutput implements ExtractorOutput {
    private final ExtractorOutput extractorOutput;
    private final long startOffset;

    public StartOffsetExtractorOutput(long r3, ExtractorOutput r4) {
        this.startOffset = r3;
        this.extractorOutput = r4;
    }

    static /* synthetic */ long access$000(StartOffsetExtractorOutput r3) {
        return r3.startOffset;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.extractorOutput.endTracks();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void seekMap(final SeekMap r3) {
        this.extractorOutput.seekMap(new AnonymousClass1(this, r3, r3));
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int r3, int r4) {
        return this.extractorOutput.track(r3, r4);
    }
}
