package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public interface AudioOutput {

    public interface Listener {
        void onOffloadDataRequest();

        void onOffloadPresentationEnded();

        void onPositionAdvancing(long r3);

        void onReleased();

        void onUnderrun();
    }

    public static final class WriteException extends Exception {
        public final int errorCode;
        public final boolean isRecoverable;

        public WriteException(int r3, boolean r4) {
            super("AudioOutput write failed: " + r3);
            this.isRecoverable = r4;
            this.errorCode = r3;
        }
    }

    void addListener(Listener r3);

    void attachAuxEffect(int r3);

    void flush();

    int getAudioSessionId();

    long getBufferSizeInFrames();

    PlaybackParameters getPlaybackParameters();

    long getPositionUs();

    int getSampleRate();

    boolean isOffloadedPlayback();

    boolean isStalled();

    void pause();

    void play();

    void release();

    void removeListener(Listener r3);

    void setAuxEffectSendLevel(float r3);

    void setOffloadDelayPadding(int r3, int r4);

    void setOffloadEndOfStream();

    void setPlaybackParameters(PlaybackParameters r3);

    @UnstableApi
    default void setPlayerId(PlayerId r3) {
    }

    void setPreferredDevice(@Nullable AudioDeviceInfo r3);

    void setVolume(float r3);

    void stop();

    boolean write(ByteBuffer r3, int r4, long r5) throws WriteException;
}
