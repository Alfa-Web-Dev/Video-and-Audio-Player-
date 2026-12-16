package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class BinarySearchSeeker {
    private static final long MAX_SKIP_BYTES = 262144;
    private final int minimumSearchRange;
    protected final BinarySearchSeekMap seekMap;

    @Nullable
    protected SeekOperationParams seekOperationParams;
    protected final TimestampSeeker timestampSeeker;

    public static class BinarySearchSeekMap implements SeekMap {
        private final long approxBytesPerFrame;
        private final long ceilingBytePosition;
        private final long ceilingTimePosition;
        private final long durationUs;
        private final long floorBytePosition;
        private final long floorTimePosition;
        private final SeekTimestampConverter seekTimestampConverter;

        public BinarySearchSeekMap(SeekTimestampConverter r3, long r4, long r5, long r6, long r8, long r10, long r12) {
            this.seekTimestampConverter = r3;
            this.durationUs = r4;
            this.floorTimePosition = r5;
            this.ceilingTimePosition = r6;
            this.floorBytePosition = r8;
            this.ceilingBytePosition = r10;
            this.approxBytesPerFrame = r12;
        }

        static /* synthetic */ long access$1000(BinarySearchSeekMap r3) {
            return r3.floorTimePosition;
        }

        static /* synthetic */ long access$1100(BinarySearchSeekMap r3) {
            return r3.ceilingTimePosition;
        }

        static /* synthetic */ long access$1200(BinarySearchSeekMap r3) {
            return r3.floorBytePosition;
        }

        static /* synthetic */ long access$1300(BinarySearchSeekMap r3) {
            return r3.ceilingBytePosition;
        }

        static /* synthetic */ long access$1400(BinarySearchSeekMap r3) {
            return r3.approxBytesPerFrame;
        }

        @Override // androidx.media3.extractor.SeekMap
        public long getDurationUs() {
            return this.durationUs;
        }

        @Override // androidx.media3.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long r14) {
            return new SeekMap.SeekPoints(new SeekPoint(r14, SeekOperationParams.calculateNextSearchBytePosition(this.seekTimestampConverter.timeUsToTargetTime(r14), this.floorTimePosition, this.ceilingTimePosition, this.floorBytePosition, this.ceilingBytePosition, this.approxBytesPerFrame)));
        }

        @Override // androidx.media3.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }

        public long timeUsToTargetTime(long r3) {
            return this.seekTimestampConverter.timeUsToTargetTime(r3);
        }
    }

    public static final class DefaultSeekTimestampConverter implements SeekTimestampConverter {
        public DefaultSeekTimestampConverter() {
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
        public long timeUsToTargetTime(long r3) {
            return r3;
        }
    }

    protected static class SeekOperationParams {
        private final long approxBytesPerFrame;
        private long ceilingBytePosition;
        private long ceilingTimePosition;
        private long floorBytePosition;
        private long floorTimePosition;
        private long nextSearchBytePosition;
        private final long seekTimeUs;
        private final long targetTimePosition;

        protected SeekOperationParams(long r3, long r4, long r5, long r7, long r9, long r11, long r13) {
            this.seekTimeUs = r3;
            this.targetTimePosition = r4;
            this.floorTimePosition = r5;
            this.ceilingTimePosition = r7;
            this.floorBytePosition = r9;
            this.ceilingBytePosition = r11;
            this.approxBytesPerFrame = r13;
            this.nextSearchBytePosition = calculateNextSearchBytePosition(r4, r5, r7, r9, r11, r13);
        }

        static /* synthetic */ long access$000(SeekOperationParams r3) {
            return r3.getSeekTimeUs();
        }

        static /* synthetic */ long access$100(SeekOperationParams r3) {
            return r3.getFloorBytePosition();
        }

        static /* synthetic */ long access$200(SeekOperationParams r3) {
            return r3.getCeilingBytePosition();
        }

        static /* synthetic */ long access$300(SeekOperationParams r3) {
            return r3.getNextSearchBytePosition();
        }

        static /* synthetic */ long access$400(SeekOperationParams r3) {
            return r3.getTargetTimePosition();
        }

        static /* synthetic */ void access$800(SeekOperationParams r3, long r4, long r5) {
            r3.updateSeekCeiling(r4, r5);
        }

        static /* synthetic */ void access$900(SeekOperationParams r3, long r4, long r5) {
            r3.updateSeekFloor(r4, r5);
        }

        protected static long calculateNextSearchBytePosition(long r4, long r6, long r8, long r10, long r12, long r14) {
            if ((r10 + 1) < r12) goto L5;
        L9:
            return r10;
        L5:
            if ((r6 + 1) >= r8) goto L9;
            long r5 = (long) ((r4 - r6) * ((r12 - r10) / (r8 - r6)));
            return Util.constrainValue(((r5 + r10) - r14) - (r5 / 20), r10, r12 - 1);
        }

        private long getCeilingBytePosition() {
            return this.ceilingBytePosition;
        }

        private long getFloorBytePosition() {
            return this.floorBytePosition;
        }

        private long getNextSearchBytePosition() {
            return this.nextSearchBytePosition;
        }

        private long getSeekTimeUs() {
            return this.seekTimeUs;
        }

        private long getTargetTimePosition() {
            return this.targetTimePosition;
        }

        private void updateNextSearchBytePosition() {
            this.nextSearchBytePosition = calculateNextSearchBytePosition(this.targetTimePosition, this.floorTimePosition, this.ceilingTimePosition, this.floorBytePosition, this.ceilingBytePosition, this.approxBytesPerFrame);
        }

        private void updateSeekCeiling(long r3, long r4) {
            this.ceilingTimePosition = r3;
            this.ceilingBytePosition = r4;
            updateNextSearchBytePosition();
        }

        private void updateSeekFloor(long r3, long r4) {
            this.floorTimePosition = r3;
            this.floorBytePosition = r4;
            updateNextSearchBytePosition();
        }
    }

    protected interface SeekTimestampConverter {
        long timeUsToTargetTime(long r3);
    }

    public static final class TimestampSearchResult {
        public static final TimestampSearchResult NO_TIMESTAMP_IN_RANGE_RESULT = null;
        public static final int TYPE_NO_TIMESTAMP = -3;
        public static final int TYPE_POSITION_OVERESTIMATED = -1;
        public static final int TYPE_POSITION_UNDERESTIMATED = -2;
        public static final int TYPE_TARGET_TIMESTAMP_FOUND = 0;
        private final long bytePositionToUpdate;
        private final long timestampToUpdate;
        private final int type;

        static {
            NO_TIMESTAMP_IN_RANGE_RESULT = new TimestampSearchResult(-3, -9223372036854775807L, -1);
        }

        private TimestampSearchResult(int r3, long r4, long r5) {
            this.type = r3;
            this.timestampToUpdate = r4;
            this.bytePositionToUpdate = r5;
        }

        static /* synthetic */ int access$500(TimestampSearchResult r3) {
            return r3.type;
        }

        static /* synthetic */ long access$600(TimestampSearchResult r3) {
            return r3.timestampToUpdate;
        }

        static /* synthetic */ long access$700(TimestampSearchResult r3) {
            return r3.bytePositionToUpdate;
        }

        public static TimestampSearchResult overestimatedResult(long r6, long r8) {
            return new TimestampSearchResult(-1, r6, r8);
        }

        public static TimestampSearchResult targetFoundResult(long r6) {
            return new TimestampSearchResult(0, -9223372036854775807L, r6);
        }

        public static TimestampSearchResult underestimatedResult(long r6, long r8) {
            return new TimestampSearchResult(-2, r6, r8);
        }
    }

    protected interface TimestampSeeker {
        default void onSeekFinished() {
        }

        TimestampSearchResult searchForTimestamp(ExtractorInput r3, long r4) throws IOException;
    }

    protected BinarySearchSeeker(SeekTimestampConverter r15, TimestampSeeker r16, long r17, long r19, long r21, long r23, long r25, long r27, int r29) {
        this.timestampSeeker = r16;
        this.minimumSearchRange = r29;
        this.seekMap = new BinarySearchSeekMap(r15, r17, r19, r21, r23, r25, r27);
    }

    protected SeekOperationParams createSeekParamsForTargetTimeUs(long r18) {
        return new SeekOperationParams(r18, this.seekMap.timeUsToTargetTime(r18), BinarySearchSeekMap.access$1000(this.seekMap), BinarySearchSeekMap.access$1100(this.seekMap), BinarySearchSeekMap.access$1200(this.seekMap), BinarySearchSeekMap.access$1300(this.seekMap), BinarySearchSeekMap.access$1400(this.seekMap));
    }

    public final SeekMap getSeekMap() {
        return this.seekMap;
    }

    public int handlePendingSeek(ExtractorInput r10, PositionHolder r11) throws IOException {
    L2:
        SeekOperationParams r3 = (SeekOperationParams) Preconditions.t(this.seekOperationParams);
        long r4 = SeekOperationParams.access$100(r3);
        long r5 = SeekOperationParams.access$200(r3);
        long r6 = SeekOperationParams.access$300(r3);
        if ((r5 - r4) <= this.minimumSearchRange) goto L4;
        if (skipInputUntilPosition(r10, r6) == false) goto L9;
        r10.resetPeekPosition();
        TimestampSearchResult r7 = this.timestampSeeker.searchForTimestamp(r10, SeekOperationParams.access$400(r3));
        int r8 = TimestampSearchResult.access$500(r7);
        if (r8 == (-3)) goto L23;
        if (r8 != (-2)) goto L15;
        SeekOperationParams.access$900(r3, TimestampSearchResult.access$600(r7), TimestampSearchResult.access$700(r7));
        goto L2
    L15:
        if (r8 != (-1)) goto L16;
        SeekOperationParams.access$800(r3, TimestampSearchResult.access$600(r7), TimestampSearchResult.access$700(r7));
        goto L2
    L16:
        if (r8 != 0) goto L20;
        skipInputUntilPosition(r10, TimestampSearchResult.access$700(r7));
        markSeekOperationFinished(true, TimestampSearchResult.access$700(r7));
        return seekToPosition(r10, TimestampSearchResult.access$700(r7), r11);
    L20:
        throw new IllegalStateException("Invalid case");
    L23:
        markSeekOperationFinished(false, r6);
        return seekToPosition(r10, r6, r11);
    L9:
        return seekToPosition(r10, r6, r11);
    L4:
        markSeekOperationFinished(false, r4);
        return seekToPosition(r10, r4, r11);
    }

    public final boolean isSeeking() {
        if (this.seekOperationParams == null) goto L6;
        return true;
    L6:
        return false;
    }

    protected final void markSeekOperationFinished(boolean r3, long r4) {
        this.seekOperationParams = null;
        this.timestampSeeker.onSeekFinished();
        onSeekOperationFinished(r3, r4);
    }

    protected void onSeekOperationFinished(boolean r3, long r4) {
    }

    protected final int seekToPosition(ExtractorInput r3, long r4, PositionHolder r6) {
        if (r4 != r3.getPosition()) goto L6;
        return 0;
    L6:
        r6.position = r4;
        return 1;
    }

    public final void setSeekTargetUs(long r3) {
        SeekOperationParams r4 = this.seekOperationParams;
        if (r4 != null) goto L5;
    L7:
        this.seekOperationParams = createSeekParamsForTargetTimeUs(r3);
        return;
    L5:
        if (SeekOperationParams.access$000(r4) != r3) goto L7;
    }

    protected final boolean skipInputUntilPosition(ExtractorInput r3, long r4) throws IOException {
        long r5 = r4 - r3.getPosition();
        if (r5 >= 0) goto L5;
        return false;
    L5:
        if (r5 > 262144) goto L10;
        r3.skipFully((int) r5);
        return true;
    L10:
        return false;
    }
}
