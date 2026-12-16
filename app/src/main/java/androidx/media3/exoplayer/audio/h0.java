package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h0 {
    public static /* bridge */ /* synthetic */ void a(AudioTrack r3, Executor r4, AudioTrack$StreamEventCallback r5) {
        r3.registerStreamEventCallback(r4, r5);
    }
}
