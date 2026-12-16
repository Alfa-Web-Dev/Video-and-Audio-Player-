package androidx.media3.exoplayer.trackselection;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class w {
    public static /* bridge */ /* synthetic */ boolean a(Spatializer r3, AudioAttributes r4, AudioFormat r5) {
        return r3.canBeSpatialized(r4, r5);
    }
}
