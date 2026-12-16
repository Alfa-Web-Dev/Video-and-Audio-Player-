package androidx.media3.exoplayer.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class s0 {
    public static /* bridge */ /* synthetic */ int a(AudioFormat r3, AudioAttributes r4) {
        return AudioManager.getPlaybackOffloadSupport(r3, r4);
    }
}
