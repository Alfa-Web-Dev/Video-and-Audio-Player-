package androidx.media3.common.util;

import androidx.media3.common.audio.SpeedProvider;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class SpeedProviderUtil {
    private SpeedProviderUtil() {
    }

    public static long getDurationAfterSpeedProviderApplied(SpeedProvider r8, long r9) {
        long r3 = 0;
        double r4 = 0.0d;
    L4:
        if (r3 >= r9) goto L14;
        long r5 = r8.getNextSpeedChangeTimeUs(r3);
        if (r5 != (-9223372036854775807L)) goto L9;
        r5 = Long.MAX_VALUE;
    L9:
        if (r5 <= r3) goto L11;
        boolean r6 = true;
    L12:
        Preconditions.z(r6);
        r4 = r4 + ((Math.min(r5, r9) - r3) / ((double) r8.getSpeed(r3)));
        r3 = r5;
        goto L4
    L11:
        r6 = false;
        goto L12
    L14:
        return (long) Math.floor(r4);
    }

    public static long getNextSpeedChangeSamplePosition(SpeedProvider r3, long r4, int r6) {
        boolean r5 = false;
        if (r4 < 0) goto L5;
        boolean r7 = true;
    L6:
        Preconditions.d(r7);
        if (r6 <= 0) goto L9;
        r5 = true;
    L9:
        Preconditions.d(r5);
        long r8 = r3.getNextSpeedChangeTimeUs(Util.sampleCountToDurationUs(r4, r6));
        if (r8 != (-9223372036854775807L)) goto L14;
        return -1;
    L14:
        return Util.durationUsToSampleCount(r8, r6);
    L5:
        r7 = false;
        goto L6
    }

    public static float getSampleAlignedSpeed(SpeedProvider r3, long r4, int r6) {
        boolean r5 = false;
        if (r4 < 0) goto L5;
        boolean r7 = true;
    L6:
        Preconditions.d(r7);
        if (r6 <= 0) goto L9;
        r5 = true;
    L9:
        Preconditions.d(r5);
        return r3.getSpeed(Util.sampleCountToDurationUs(r4, r6));
    L5:
        r7 = false;
        goto L6
    }
}
