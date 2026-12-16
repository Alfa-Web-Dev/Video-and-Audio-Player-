package com.facebook.ads;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public interface MediaViewListener {
    void onComplete(MediaView r3);

    void onEnterFullscreen(MediaView r3);

    void onExitFullscreen(MediaView r3);

    void onFullscreenBackground(MediaView r3);

    void onFullscreenForeground(MediaView r3);

    void onPause(MediaView r3);

    void onPlay(MediaView r3);

    void onVolumeChange(MediaView r3, float r4);
}
