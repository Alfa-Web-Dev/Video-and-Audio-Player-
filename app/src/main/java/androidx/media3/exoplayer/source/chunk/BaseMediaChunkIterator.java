package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class BaseMediaChunkIterator implements MediaChunkIterator {
    private long currentIndex;
    private final long fromIndex;
    private final long toIndex;

    public BaseMediaChunkIterator(long r3, long r4) {
        this.fromIndex = r3;
        this.toIndex = r4;
        reset();
    }

    protected final void checkInBounds() {
        long r3 = this.currentIndex;
        if (r3 < this.fromIndex) goto L8;
        if (r3 > this.toIndex) goto L8;
        return;
    L8:
        throw new NoSuchElementException();
    }

    protected final long getCurrentIndex() {
        return this.currentIndex;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
    public boolean isEnded() {
        if (this.currentIndex <= this.toIndex) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
    public boolean next() {
        this.currentIndex++;
        return !isEnded();
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
    public void reset() {
        this.currentIndex = this.fromIndex - 1;
    }
}
