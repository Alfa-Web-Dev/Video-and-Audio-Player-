package androidx.media3.exoplayer.dash;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.dash.manifest.RangedUri;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface DashSegmentIndex {
    public static final int INDEX_UNBOUNDED = -1;

    long getAvailableSegmentCount(long r3, long r4);

    long getDurationUs(long r3, long r4);

    long getFirstAvailableSegmentNum(long r3, long r4);

    long getFirstSegmentNum();

    long getNextSegmentAvailableTimeUs(long r3, long r4);

    long getSegmentCount(long r3);

    long getSegmentNum(long r3, long r4);

    RangedUri getSegmentUrl(long r3);

    long getTimeUs(long r3);

    boolean isExplicit();
}
