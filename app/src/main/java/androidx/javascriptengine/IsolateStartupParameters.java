package androidx.javascriptengine;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class IsolateStartupParameters {
    public static final long AUTOMATIC_MAX_HEAP_SIZE = 0;
    public static final int DEFAULT_MAX_EVALUATION_RETURN_SIZE_BYTES = 20971520;
    private int mMaxEvaluationReturnSizeBytes;
    private long mMaxHeapSizeBytes;

    public IsolateStartupParameters() {
        this.mMaxHeapSizeBytes = 0;
        this.mMaxEvaluationReturnSizeBytes = DEFAULT_MAX_EVALUATION_RETURN_SIZE_BYTES;
    }

    @IntRange(from = 0)
    public int getMaxEvaluationReturnSizeBytes() {
        return this.mMaxEvaluationReturnSizeBytes;
    }

    @IntRange(from = 0)
    public long getMaxHeapSizeBytes() {
        return this.mMaxHeapSizeBytes;
    }

    public void setMaxEvaluationReturnSizeBytes(@IntRange(from = 0) int r3) {
        if (r3 < 0) goto L6;
        this.mMaxEvaluationReturnSizeBytes = r3;
        return;
    L6:
        throw new IllegalArgumentException("maxEvaluationReturnSizeBytes must be >= 0");
    }

    public void setMaxHeapSizeBytes(@IntRange(from = 0) long r3) {
        if (r3 < 0) goto L7;
        this.mMaxHeapSizeBytes = r3;
        return;
    L7:
        throw new IllegalArgumentException("maxHeapSizeBytes should be >= 0");
    }
}
