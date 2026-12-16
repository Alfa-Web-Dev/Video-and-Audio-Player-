package androidx.media3.exoplayer.analytics;

import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackSession;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class c2 {
    public static /* bridge */ /* synthetic */ void a(PlaybackSession r3, PlaybackErrorEvent r4) {
        r3.reportPlaybackErrorEvent(r4);
    }
}
