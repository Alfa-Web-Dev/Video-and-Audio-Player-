package androidx.media3.exoplayer;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class p {
    public static /* bridge */ /* synthetic */ void a(MediaRouter2 r3, Executor r4, MediaRouter2$ControllerCallback r5) {
        r3.registerControllerCallback(r4, r5);
    }
}
