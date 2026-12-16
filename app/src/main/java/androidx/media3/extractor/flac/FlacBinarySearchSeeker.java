package androidx.media3.extractor.flac;

import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacStreamMetadata;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class FlacBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: renamed from: androidx.media3.extractor.flac.FlacBinarySearchSeeker$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {
        private final FlacStreamMetadata flacStreamMetadata;
        private final int frameStartMarker;
        private final FlacFrameReader.SampleNumberHolder sampleNumberHolder;

        /* synthetic */ FlacTimestampSeeker(FlacStreamMetadata r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private long findNextFrame(ExtractorInput r7) throws IOException {
        L3:
            if (r7.getPeekPosition() >= (r7.getLength() - 6)) goto L8;
            if (FlacFrameReader.checkFrameHeaderFromPeek(r7, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder) == true) goto L8;
            r7.advancePeekPosition(1);
        L8:
            if (r7.getPeekPosition() < (r7.getLength() - 6)) goto L12;
            r7.advancePeekPosition((int) (r7.getLength() - r7.getPeekPosition()));
            return this.flacStreamMetadata.totalSamples;
        L12:
            return this.sampleNumberHolder.sampleNumber;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput r11, long r12) throws IOException {
            long r3 = r11.getPosition();
            long r4 = findNextFrame(r11);
            long r5 = r11.getPeekPosition();
            r11.advancePeekPosition(Math.max(6, this.flacStreamMetadata.minFrameSize));
            long r6 = findNextFrame(r11);
            long r8 = r11.getPeekPosition();
            if (r4 > r12) goto L9;
            if (r6 <= r12) goto L9;
            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(r5);
        L9:
            if (r6 > r12) goto L13;
            return BinarySearchSeeker.TimestampSearchResult.underestimatedResult(r6, r8);
        L13:
            return BinarySearchSeeker.TimestampSearchResult.overestimatedResult(r4, r3);
        }

        private FlacTimestampSeeker(FlacStreamMetadata r3, int r4) {
            this.flacStreamMetadata = r3;
            this.frameStartMarker = r4;
            this.sampleNumberHolder = new FlacFrameReader.SampleNumberHolder();
        }
    }

    public FlacBinarySearchSeeker(final FlacStreamMetadata r17, int r18, long r19, long r21) {
        Objects.requireNonNull(r17);
        super(new a(r17), new FlacTimestampSeeker(r17, r18, null), r17.getDurationUs(), 0, r17.totalSamples, r19, r21, r17.getApproxBytesPerFrame(), Math.max(6, r17.minFrameSize));
    }
}
