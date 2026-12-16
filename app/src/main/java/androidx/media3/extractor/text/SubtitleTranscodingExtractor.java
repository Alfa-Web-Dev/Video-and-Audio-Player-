package androidx.media3.extractor.text;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
@Deprecated
public class SubtitleTranscodingExtractor implements Extractor {
    private final Extractor delegate;
    private final SubtitleParser.Factory subtitleParserFactory;
    private SubtitleTranscodingExtractorOutput transcodingExtractorOutput;

    public SubtitleTranscodingExtractor(Extractor r3, SubtitleParser.Factory r4) {
        this.delegate = r3;
        this.subtitleParserFactory = r4;
    }

    @Override // androidx.media3.extractor.Extractor
    public Extractor getUnderlyingImplementation() {
        return this.delegate;
    }

    @Override // androidx.media3.extractor.Extractor
    public void init(ExtractorOutput r3) {
        SubtitleTranscodingExtractorOutput r4 = new SubtitleTranscodingExtractorOutput(r3, this.subtitleParserFactory);
        this.transcodingExtractorOutput = r4;
        this.delegate.init(r4);
    }

    @Override // androidx.media3.extractor.Extractor
    public int read(ExtractorInput r3, PositionHolder r4) throws IOException {
        return this.delegate.read(r3, r4);
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
        this.delegate.release();
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long r3, long r4) {
        SubtitleTranscodingExtractorOutput r5 = this.transcodingExtractorOutput;
        if (r5 == null) goto L5;
        r5.resetSubtitleParsers();
    L5:
        this.delegate.seek(r3, r4);
    }

    @Override // androidx.media3.extractor.Extractor
    public boolean sniff(ExtractorInput r3) throws IOException {
        return this.delegate.sniff(r3);
    }
}
