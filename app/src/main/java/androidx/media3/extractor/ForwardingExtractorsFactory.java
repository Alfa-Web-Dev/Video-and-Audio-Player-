package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ForwardingExtractorsFactory implements ExtractorsFactory {
    private final ExtractorsFactory factory;

    public ForwardingExtractorsFactory(ExtractorsFactory r3) {
        this.factory = r3;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        return this.factory.createExtractors();
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public ExtractorsFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int r3) {
        return this.factory.experimentalSetCodecsToParseWithinGopSampleDependencies(r3);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public ExtractorsFactory experimentalSetTextTrackTranscodingEnabled(boolean r3) {
        return this.factory.experimentalSetTextTrackTranscodingEnabled(r3);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public ExtractorsFactory setSubtitleParserFactory(SubtitleParser.Factory r3) {
        return this.factory.setSubtitleParserFactory(r3);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public Extractor[] createExtractors(Uri r3, Map<String, List<String>> r4) {
        return this.factory.createExtractors(r3, r4);
    }
}
