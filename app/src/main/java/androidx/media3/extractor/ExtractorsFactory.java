package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ExtractorsFactory {
    public static final ExtractorsFactory EMPTY = null;

    static {
        EMPTY = new c();
    }

    static /* synthetic */ Extractor[] a() {
        return new Extractor[0];
    }

    Extractor[] createExtractors();

    default Extractor[] createExtractors(Uri r3, Map<String, List<String>> r4) {
        return createExtractors();
    }

    @CanIgnoreReturnValue
    default ExtractorsFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int r3) {
        return this;
    }

    @CanIgnoreReturnValue
    @Deprecated
    default ExtractorsFactory experimentalSetTextTrackTranscodingEnabled(boolean r3) {
        return this;
    }

    default ExtractorsFactory setSubtitleParserFactory(SubtitleParser.Factory r3) {
        return this;
    }
}
