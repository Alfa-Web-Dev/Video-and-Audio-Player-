package com.mbridge.msdk.playercommon.exoplayer2.source.ads;

import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface AdsLoader {

    public interface EventListener {
        void onAdClicked();

        void onAdLoadError(AdsMediaSource.AdLoadException r3, DataSpec r4);

        void onAdPlaybackState(AdPlaybackState r3);

        void onAdTapped();
    }

    void attachPlayer(ExoPlayer r3, EventListener r4, ViewGroup r5);

    void detachPlayer();

    void handlePrepareError(int r3, int r4, IOException r5);

    void release();

    void setSupportedContentTypes(int... r3);
}
