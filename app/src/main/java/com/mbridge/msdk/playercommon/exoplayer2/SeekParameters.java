package com.mbridge.msdk.playercommon.exoplayer2;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class SeekParameters {
    public static final SeekParameters CLOSEST_SYNC = null;
    public static final SeekParameters DEFAULT = null;
    public static final SeekParameters EXACT = null;
    public static final SeekParameters NEXT_SYNC = null;
    public static final SeekParameters PREVIOUS_SYNC = null;
    public final long toleranceAfterUs;
    public final long toleranceBeforeUs;

    static {
        SeekParameters r3 = new SeekParameters(0, 0);
        EXACT = r3;
        CLOSEST_SYNC = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        PREVIOUS_SYNC = new SeekParameters(Long.MAX_VALUE, 0);
        NEXT_SYNC = new SeekParameters(0, Long.MAX_VALUE);
        DEFAULT = r3;
    }

    public SeekParameters(long r6, long r8) {
        boolean r3 = false;
        if (r6 < 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        if (r8 < 0) goto L9;
        r3 = true;
    L9:
        Assertions.checkArgument(r3);
        this.toleranceBeforeUs = r6;
        this.toleranceAfterUs = r8;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L15:
        return false;
    L8:
        if (SeekParameters.class != r7.getClass()) goto L15;
        SeekParameters r8 = (SeekParameters) r7;
        if (this.toleranceBeforeUs != r8.toleranceBeforeUs) goto L15;
        if (this.toleranceAfterUs != r8.toleranceAfterUs) goto L15;
        return true;
    }

    public int hashCode() {
        return (((int) this.toleranceBeforeUs) * 31) + ((int) this.toleranceAfterUs);
    }
}
