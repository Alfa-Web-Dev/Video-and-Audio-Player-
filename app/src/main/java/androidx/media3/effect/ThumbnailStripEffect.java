package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class ThumbnailStripEffect implements GlEffect {
    private int currentThumbnailIndex;
    final int stripHeight;
    final int stripWidth;
    private final List<Long> timestampsMs;

    public ThumbnailStripEffect(int r3, int r4) {
        this.stripWidth = r3;
        this.stripHeight = r4;
        this.timestampsMs = new ArrayList();
    }

    public int getNextThumbnailIndex() {
        return this.currentThumbnailIndex;
    }

    public long getNextTimestampMs() {
        if (isDone() == false) goto L7;
        return Long.MIN_VALUE;
    L7:
        return this.timestampsMs.get(this.currentThumbnailIndex).longValue();
    }

    public int getNumberOfThumbnails() {
        return this.timestampsMs.size();
    }

    public boolean isDone() {
        if (this.currentThumbnailIndex < this.timestampsMs.size()) goto L6;
        return true;
    L6:
        return false;
    }

    void onThumbnailDrawn() {
        this.currentThumbnailIndex++;
    }

    public void setTimestampsMs(List<Long> r3) {
        this.timestampsMs.clear();
        this.timestampsMs.addAll(r3);
        this.currentThumbnailIndex = 0;
    }

    @Override // androidx.media3.effect.GlEffect
    public /* bridge */ /* synthetic */ GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return toGlShaderProgram(r3, r4);
    }

    @Override // androidx.media3.effect.GlEffect
    public ThumbnailStripShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return new ThumbnailStripShaderProgram(r3, r4, this);
    }
}
