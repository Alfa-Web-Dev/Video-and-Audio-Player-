package androidx.media3.exoplayer;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class v2 {
    public static /* bridge */ /* synthetic */ void a(Context r3, Executor r4, IntConsumer r5) {
        r3.registerDeviceIdChangeListener(r4, r5);
    }
}
