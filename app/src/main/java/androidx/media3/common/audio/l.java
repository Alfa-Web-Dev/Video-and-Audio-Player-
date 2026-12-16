package androidx.media3.common.audio;

import android.media.AudioFocusRequest;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ int a(AudioManager r3, AudioFocusRequest r4) {
        return r3.abandonAudioFocusRequest(r4);
    }
}
