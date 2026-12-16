package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableList;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface SubtitleParser {

    public interface Factory {
        public static final Factory UNSUPPORTED = null;

        static {
            UNSUPPORTED = new AnonymousClass1();
        }

        SubtitleParser create(Format r3);

        int getCueReplacementBehavior(Format r3);

        boolean supportsFormat(Format r3);
    }

    public static class OutputOptions {
        private static final OutputOptions ALL = null;
        public final boolean outputAllCues;
        public final long startTimeUs;

        static {
            ALL = new OutputOptions(-9223372036854775807L, false);
        }

        private OutputOptions(long r3, boolean r4) {
            this.startTimeUs = r3;
            this.outputAllCues = r4;
        }

        static /* synthetic */ OutputOptions access$000() {
            return ALL;
        }

        public static OutputOptions allCues() {
            return ALL;
        }

        public static OutputOptions cuesAfterThenRemainingCuesBefore(long r3) {
            return new OutputOptions(r3, true);
        }

        public static OutputOptions onlyCuesAfter(long r3) {
            return new OutputOptions(r3, false);
        }
    }

    int getCueReplacementBehavior();

    void parse(byte[] r3, int r4, int r5, OutputOptions r6, Consumer<CuesWithTiming> r7);

    default void parse(byte[] r7, OutputOptions r8, Consumer<CuesWithTiming> r9) {
        parse(r7, 0, r7.length, r8, r9);
    }

    default Subtitle parseToLegacySubtitle(byte[] r8, int r9, int r10) {
        final ImmutableList.Builder r3 = ImmutableList.u();
        OutputOptions r5 = OutputOptions.access$000();
        Objects.requireNonNull(r3);
        parse(r8, r9, r10, r5, new d(r3));
        return new CuesWithTimingSubtitle(r3.m());
    }

    default void reset() {
    }
}
