package androidx.media3.exoplayer.mediacodec;

import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class m {
    public static /* bridge */ /* synthetic */ android.media.LoudnessCodecController a(int r3, Executor r4, LoudnessCodecController$OnLoudnessCodecUpdateListener r5) {
        return android.media.LoudnessCodecController.create(r3, r4, r5);
    }
}
