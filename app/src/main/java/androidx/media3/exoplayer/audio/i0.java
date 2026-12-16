package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class i0 {
    public static /* bridge */ /* synthetic */ void a(AudioTrack r3, AudioTrack$StreamEventCallback r4) {
        r3.unregisterStreamEventCallback(r4);
    }
}
