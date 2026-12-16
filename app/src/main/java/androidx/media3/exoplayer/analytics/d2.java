package androidx.media3.exoplayer.analytics;

import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class d2 {
    public static /* bridge */ /* synthetic */ void a(PlaybackSession r3, PlaybackStateEvent r4) {
        r3.reportPlaybackStateEvent(r4);
    }
}
