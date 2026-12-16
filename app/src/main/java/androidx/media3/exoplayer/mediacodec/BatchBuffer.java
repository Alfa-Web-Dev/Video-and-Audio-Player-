package androidx.media3.exoplayer.mediacodec;

import androidx.annotation.IntRange;
import androidx.annotation.VisibleForTesting;
import androidx.media3.decoder.DecoderInputBuffer;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class BatchBuffer extends DecoderInputBuffer {
    public static final int DEFAULT_MAX_SAMPLE_COUNT = 32;

    @VisibleForTesting
    static final int MAX_SIZE_BYTES = 3072000;
    private long lastSampleTimeUs;
    private int maxSampleCount;
    private int sampleCount;

    public BatchBuffer() {
        super(2);
        this.maxSampleCount = 32;
    }

    private boolean canAppendSampleBuffer(DecoderInputBuffer r5) {
        if (hasSamples() == true) goto L6;
        return true;
    L6:
        if (this.sampleCount < this.maxSampleCount) goto L8;
        return false;
    L8:
        ByteBuffer r6 = r5.data;
        if (r6 == null) goto L15;
        ByteBuffer r3 = this.data;
        if (r3 == null) goto L15;
        if ((r3.position() + r6.remaining()) <= MAX_SIZE_BYTES) goto L15;
        return false;
    L15:
        return true;
    }

    public boolean append(DecoderInputBuffer r5) {
        Preconditions.d(!r5.isEncrypted());
        Preconditions.d(!r5.hasSupplementalData());
        Preconditions.d(!r5.isEndOfStream());
        if (canAppendSampleBuffer(r5) == true) goto L6;
        return false;
    L6:
        int r3 = this.sampleCount;
        this.sampleCount = r3 + 1;
        if (r3 != 0) goto L11;
        this.timeUs = r5.timeUs;
        if (r5.isKeyFrame() == false) goto L11;
        setFlags(1);
    L11:
        ByteBuffer r4 = r5.data;
        if (r4 == null) goto L14;
        ensureSpaceForWrite(r4.remaining());
        this.data.put(r4);
    L14:
        this.lastSampleTimeUs = r5.timeUs;
        return true;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, androidx.media3.decoder.Buffer
    public void clear() {
        super.clear();
        this.sampleCount = 0;
    }

    public long getFirstSampleTimeUs() {
        return this.timeUs;
    }

    public long getLastSampleTimeUs() {
        return this.lastSampleTimeUs;
    }

    public int getSampleCount() {
        return this.sampleCount;
    }

    public boolean hasSamples() {
        if (this.sampleCount <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void setMaxSampleCount(@IntRange(from = 1) int r3) {
        if (r3 <= 0) goto L4;
        boolean r4 = true;
    L5:
        Preconditions.d(r4);
        this.maxSampleCount = r3;
        return;
    L4:
        r4 = false;
        goto L5
    }
}
