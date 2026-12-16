package androidx.media3.common.audio;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ AudioFocusRequest.Builder a(AudioFocusRequest.Builder r3, AudioManager.OnAudioFocusChangeListener r4, Handler r5) {
        return r3.setOnAudioFocusChangeListener(r4, r5);
    }
}
