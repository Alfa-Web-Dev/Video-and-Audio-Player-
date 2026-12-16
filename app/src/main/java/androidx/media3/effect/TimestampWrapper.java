package androidx.media3.effect;

import android.content.Context;
import androidx.annotation.IntRange;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TimestampWrapper implements GlEffect {
    public final long endTimeUs;
    public final GlEffect glEffect;
    public final long startTimeUs;

    public TimestampWrapper(GlEffect r6, @IntRange(from = 0) long r7, @IntRange(from = 0) long r9) {
        boolean r3 = false;
        if (r7 >= 0) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Preconditions.e(r4, "startTimeUs and endTimeUs must be non-negative.");
        if (r9 <= r7) goto L11;
        r3 = true;
    L11:
        Preconditions.e(r3, "endTimeUs should be after startTimeUs.");
        this.glEffect = r6;
        this.startTimeUs = r7;
        this.endTimeUs = r9;
        return;
    L5:
        if (r9 < 0) goto L7;
        r4 = true;
        goto L8
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        return this.glEffect.isNoOp(r3, r4);
    }

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return new TimestampWrapperShaderProgram(r3, r4, this);
    }
}
