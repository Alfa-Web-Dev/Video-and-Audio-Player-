package androidx.media3.exoplayer.analytics;

import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackSession;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class v1 {
    public static /* bridge */ /* synthetic */ void a(PlaybackSession r3, NetworkEvent r4) {
        r3.reportNetworkEvent(r4);
    }
}
