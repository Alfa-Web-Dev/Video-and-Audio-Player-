package androidx.media3.exoplayer.video;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.ObuParser;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Av1SampleDependencyParser {
    private static final int MAX_BYTES_FROM_KEYFRAME_TO_READ = 500;
    private static final int MAX_OBU_COUNT_FOR_PARTIAL_SKIP = 8;
    private final ByteBuffer delayedKeyFrameTruncatedSample;

    @Nullable
    private ObuParser.SequenceHeader sequenceHeader;

    public Av1SampleDependencyParser() {
        this.delayedKeyFrameTruncatedSample = ByteBuffer.allocateDirect(500);
    }

    private boolean canSkipObu(ObuParser.Obu r5, boolean r6) {
        int r3 = r5.type;
        if (r3 != 2) goto L5;
    L22:
        return true;
    L5:
        if (r3 == 15) goto L22;
        if (r3 != 3) goto L12;
        if (r6 == true) goto L12;
        return false;
    L12:
        if (r3 == 6) goto L14;
        if (r3 == 3) goto L14;
    L21:
        return false;
    L14:
        ObuParser.SequenceHeader r7 = this.sequenceHeader;
        if (r7 == null) goto L21;
        ObuParser.FrameHeader r8 = ObuParser.FrameHeader.parse(r7, r5);
        if (r8 == null) goto L21;
        if (r8.isDependedOn() == true) goto L21;
        return true;
    }

    private void emptyDelayedKeyFrameTruncatedSample() {
        ByteBuffer r3 = this.delayedKeyFrameTruncatedSample;
        r3.position(r3.limit());
    }

    private void updateSequenceHeaders(List<ObuParser.Obu> r4) {
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L9;
        if (r4.get(r3).type != 1) goto L8;
        this.sequenceHeader = ObuParser.SequenceHeader.parse(r4.get(r3));
    L8:
        r3 = r3 + 1;
        goto L4
    }

    public void queueInputBuffer(ByteBuffer r4) {
        int r3 = r4.position();
        int r5 = r4.limit();
        r4.limit(Math.min(r5, r3 + 500));
        this.delayedKeyFrameTruncatedSample.clear();
        this.delayedKeyFrameTruncatedSample.put(r4);
        this.delayedKeyFrameTruncatedSample.flip();
        r4.position(r3);
        r4.limit(r5);
    }

    public void reset() {
        this.sequenceHeader = null;
        emptyDelayedKeyFrameTruncatedSample();
    }

    public int sampleLimitAfterSkippingNonReferenceFrame(ByteBuffer r7, boolean r8) {
        if (this.delayedKeyFrameTruncatedSample.hasRemaining() == false) goto L5;
        updateSequenceHeaders(ObuParser.split(this.delayedKeyFrameTruncatedSample));
        emptyDelayedKeyFrameTruncatedSample();
    L5:
        List<ObuParser.Obu> r3 = ObuParser.split(r7);
        updateSequenceHeaders(r3);
        int r4 = r3.size() - 1;
        int r5 = 0;
    L6:
        if (r4 < 0) goto L15;
        if (canSkipObu(r3.get(r4), r8) == false) goto L15;
        if (r3.get(r4).type != 6) goto L12;
    L13:
        r5 = r5 + 1;
    L14:
        r4 = r4 - 1;
        goto L6
    L12:
        if (r3.get(r4).type != 3) goto L14;
    L15:
        if (r5 > 1) goto L25;
        if ((r4 + 1) >= 8) goto L25;
        if (r4 < 0) goto L23;
        return r3.get(r4).payload.limit();
    L23:
        return r7.position();
    L25:
        return r7.limit();
    }
}
