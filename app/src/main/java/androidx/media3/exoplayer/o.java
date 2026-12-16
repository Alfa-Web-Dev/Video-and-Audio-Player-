package androidx.media3.exoplayer;

import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class o {
    public static /* bridge */ /* synthetic */ void a(MediaRouter2 r3, Executor r4, MediaRouter2$RouteCallback r5, RouteDiscoveryPreference r6) {
        r3.registerRouteCallback(r4, r5, r6);
    }
}
