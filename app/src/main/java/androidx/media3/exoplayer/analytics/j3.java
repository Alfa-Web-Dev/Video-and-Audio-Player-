package androidx.media3.exoplayer.analytics;

import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class j3 {
    public static /* bridge */ /* synthetic */ void a(PlaybackSession r3, TrackChangeEvent r4) {
        r3.reportTrackChangeEvent(r4);
    }
}
