package androidx.media3.exoplayer.drm;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class WidevineUtil {
    public static final String PROPERTY_LICENSE_DURATION_REMAINING = "LicenseDurationRemaining";
    public static final String PROPERTY_PLAYBACK_DURATION_REMAINING = "PlaybackDurationRemaining";

    private WidevineUtil() {
    }

    private static long getDurationRemainingSec(Map<String, String> r3, String r4) {
        if (r3 != null) goto L10;
        return -9223372036854775807L;
    L10:
        String r5 = r3.get(r4);     // Catch: NumberFormatException -> L9
        if (r5 == null) goto L12;
        return Long.parseLong(r5);
    L12:
        return -9223372036854775807L;
    L13:
        return -9223372036854775807L;
    }

    @Nullable
    public static Pair<Long, Long> getLicenseDurationRemainingSec(DrmSession r4) {
        Map<String, String> r5 = r4.queryKeyStatus();
        if (r5 != null) goto L7;
        return null;
    L7:
        return new Pair(Long.valueOf(getDurationRemainingSec(r5, "LicenseDurationRemaining")), Long.valueOf(getDurationRemainingSec(r5, "PlaybackDurationRemaining")));
    }
}
