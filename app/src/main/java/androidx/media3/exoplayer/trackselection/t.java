package androidx.media3.exoplayer.trackselection;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class t {
    public static /* bridge */ /* synthetic */ void a(Spatializer r3, Executor r4, Spatializer$OnSpatializerStateChangedListener r5) {
        r3.addOnSpatializerStateChangedListener(r4, r5);
    }
}
