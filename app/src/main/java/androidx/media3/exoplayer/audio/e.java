package androidx.media3.exoplayer.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ boolean a(AudioFormat r3, AudioAttributes r4) {
        return AudioTrack.isDirectPlaybackSupported(r3, r4);
    }
}
