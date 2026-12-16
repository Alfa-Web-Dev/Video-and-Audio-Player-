package androidx.media3.common.util;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ConstantRateTimestampIterator implements TimestampIterator {
    private final long endPositionUs;
    private final float frameRate;
    private int framesAdded;
    private final double framesDurationUs;
    private final long startPositionUs;
    private final int totalNumberOfFramesToAdd;

    public ConstantRateTimestampIterator(@IntRange(from = 1) long r7, @FloatRange(from = 0.0d, fromInclusive = false) float r9) {
        this(0, r7, r9);
    }

    private long getTimestampUsAfter(int r7) {
        long r3 = this.startPositionUs + Math.round(this.framesDurationUs * ((double) r7));
        if (r3 < 0) goto L5;
        boolean r8 = true;
    L6:
        Preconditions.z(r8);
        return r3;
    L5:
        r8 = false;
        goto L6
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public /* bridge */ /* synthetic */ TimestampIterator copyOf() {
        return copyOf();
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public long getLastTimestampUs() {
        int r3 = this.totalNumberOfFramesToAdd;
        if (r3 != 0) goto L7;
        return -9223372036854775807L;
    L7:
        return getTimestampUsAfter(r3 - 1);
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public boolean hasNext() {
        if (this.framesAdded >= this.totalNumberOfFramesToAdd) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public long next() {
        Preconditions.z(hasNext());
        int r3 = this.framesAdded;
        this.framesAdded = r3 + 1;
        return getTimestampUsAfter(r3);
    }

    public ConstantRateTimestampIterator(@IntRange(from = 0) long r6, @IntRange(from = 1) long r8, @FloatRange(from = 0.0d, fromInclusive = false) float r10) {
        boolean r3 = false;
        if (r8 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r10 <= 0.0f) goto L9;
        boolean r5 = true;
    L10:
        Preconditions.d(r5);
        if (0 <= r6) goto L13;
    L15:
        Preconditions.d(r3);
        this.startPositionUs = r6;
        this.endPositionUs = r8;
        this.frameRate = r10;
        this.totalNumberOfFramesToAdd = Math.max(Math.round(((r8 - r6) / 1000000.0f) * r10), 1);
        this.framesDurationUs = 1000000.0f / r10;
        return;
    L13:
        if (r6 >= r8) goto L15;
        r3 = true;
        goto L15
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public ConstantRateTimestampIterator copyOf() {
        return new ConstantRateTimestampIterator(this.startPositionUs, this.endPositionUs, this.frameRate);
    }
}
