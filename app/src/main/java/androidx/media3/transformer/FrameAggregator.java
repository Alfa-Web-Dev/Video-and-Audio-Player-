package androidx.media3.transformer;

import android.util.SparseArray;
import androidx.media3.common.util.Consumer;
import androidx.media3.effect.GlTextureFrame;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
class FrameAggregator {
    private final Consumer<List<GlTextureFrame>> downstreamConsumer;
    private final SparseArray<Queue<GlTextureFrame>> inputFrames;
    private long lastQueuedPresentationTimeUs;
    private final int numSequences;

    public FrameAggregator(int r3, Consumer<List<GlTextureFrame>> r4) {
        this.numSequences = r3;
        this.downstreamConsumer = r4;
        this.inputFrames = new SparseArray();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        this.inputFrames.put(r5, new ArrayDeque());
        r5 = r5 + 1;
        goto L3
    }

    private void maybeAggregate() {
        int r3 = 0;
        GlTextureFrame r4 = (GlTextureFrame) ((Queue) Preconditions.t(this.inputFrames.get(0))).peek();
        if (r4 == null) goto L20;
        ImmutableList.Builder r5 = new ImmutableList.Builder();
        r5.i(r4);
        int r6 = 1;
    L7:
        if (r6 >= this.inputFrames.size()) goto L16;
        Queue<GlTextureFrame> r7 = this.inputFrames.get(r6);
        GlTextureFrame r8 = r7.peek();
    L9:
        if (r8 == null) goto L13;
        if (r8.presentationTimeUs >= r4.presentationTimeUs) goto L13;
        r8.release();
        r7.poll();
        r8 = r7.peek();
    L13:
        if (r8 == null) goto L26;
        r5.i(r8);
        r6 = r6 + 1;
        goto L7
    L26:
        return;
    L16:
        this.downstreamConsumer.accept(r5.m());
    L18:
        if (r3 >= this.numSequences) goto L27;
        ((Queue) Preconditions.t(this.inputFrames.get(r3))).poll();
        r3 = r3 + 1;
        goto L18
    L27:
        return;
    }

    public void queueFrame(GlTextureFrame r5, int r6) {
        boolean r3 = false;
        if (r6 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r6 >= this.numSequences) goto L9;
        r3 = true;
    L9:
        Preconditions.d(r3);
        if (r6 == 0) goto L12;
    L15:
        this.inputFrames.get(r6).add(r5);
        maybeAggregate();
        return;
    L12:
        if (r5.presentationTimeUs >= this.lastQueuedPresentationTimeUs) goto L14;
        releaseAllFrames();
    L14:
        this.lastQueuedPresentationTimeUs = r5.presentationTimeUs;
        goto L15
    L5:
        r4 = false;
        goto L6
    }

    public void releaseAllFrames() {
        int r3 = 0;
    L4:
        if (r3 >= this.inputFrames.size()) goto L9;
    L5:
        GlTextureFrame r4 = this.inputFrames.get(r3).poll();
        if (r4 == null) goto L8;
        r4.release();
        goto L5
    L8:
        r3 = r3 + 1;
        goto L4
    }
}
