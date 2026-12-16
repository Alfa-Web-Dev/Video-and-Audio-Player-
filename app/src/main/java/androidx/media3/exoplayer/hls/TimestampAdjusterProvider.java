package androidx.media3.exoplayer.hls;

import android.util.SparseArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TimestampAdjusterProvider {
    private final SparseArray<TimestampAdjuster> timestampAdjusters;

    public TimestampAdjusterProvider() {
        this.timestampAdjusters = new SparseArray();
    }

    public TimestampAdjuster getAdjuster(int r4) {
        TimestampAdjuster r3 = this.timestampAdjusters.get(r4);
        if (r3 != null) goto L6;
        TimestampAdjuster r5 = new TimestampAdjuster(TimestampAdjuster.MODE_SHARED);
        this.timestampAdjusters.put(r4, r5);
        return r5;
    L6:
        return r3;
    }

    public void reset() {
        this.timestampAdjusters.clear();
    }
}
