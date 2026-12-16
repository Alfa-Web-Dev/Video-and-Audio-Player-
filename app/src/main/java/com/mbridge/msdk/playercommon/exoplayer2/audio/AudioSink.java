package com.mbridge.msdk.playercommon.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface AudioSink {
    public static final long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;

    public static final class ConfigurationException extends Exception {
        public ConfigurationException(Throwable r3) {
            super(r3);
        }

        public ConfigurationException(String r3) {
            super(r3);
        }
    }

    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        public InitializationException(int r3, int r4, int r5, int r6) {
            super("AudioTrack init failed: " + r3 + ", Config(" + r4 + ", " + r5 + ", " + r6 + ")");
            this.audioTrackState = r3;
        }
    }

    public interface Listener {
        void onAudioSessionId(int r3);

        void onPositionDiscontinuity();

        void onUnderrun(int r3, long r4, long r5);
    }

    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int r3) {
            super("AudioTrack write failed: " + r3);
            this.errorCode = r3;
        }
    }

    void configure(int r3, int r4, int r5, int r6, @Nullable int[] r7, int r8, int r9) throws ConfigurationException;

    void disableTunneling();

    void enableTunnelingV21(int r3);

    long getCurrentPositionUs(boolean r3);

    PlaybackParameters getPlaybackParameters();

    boolean handleBuffer(ByteBuffer r3, long r4) throws InitializationException, WriteException;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEncodingSupported(int r3);

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws WriteException;

    void release();

    void reset();

    void setAudioAttributes(AudioAttributes r3);

    void setAudioSessionId(int r3);

    void setListener(Listener r3);

    PlaybackParameters setPlaybackParameters(PlaybackParameters r3);

    void setVolume(float r3);
}
