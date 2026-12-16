package androidx.media3.common.audio;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface AudioProcessorChain {
    PlaybackParameters applyPlaybackParameters(PlaybackParameters r3);

    boolean applySkipSilenceEnabled(boolean r3);

    AudioProcessor[] getAudioProcessors();

    long getMediaDuration(long r3);

    long getSkippedOutputFrameCount();
}
