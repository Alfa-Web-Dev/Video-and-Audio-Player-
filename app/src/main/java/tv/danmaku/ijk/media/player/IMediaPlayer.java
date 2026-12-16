package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.misc.IMediaDataSource;
import tv.danmaku.ijk.media.player.misc.ITrackInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface IMediaPlayer {
    public static final int MEDIA_ERROR_IO = -1004;
    public static final int MEDIA_ERROR_MALFORMED = -1007;
    public static final int MEDIA_ERROR_NOT_VALID_FOR_PROGRESSIVE_PLAYBACK = 200;
    public static final int MEDIA_ERROR_SERVER_DIED = 100;
    public static final int MEDIA_ERROR_TIMED_OUT = -110;
    public static final int MEDIA_ERROR_UNKNOWN = 1;
    public static final int MEDIA_ERROR_UNSUPPORTED = -1010;
    public static final int MEDIA_INFO_AUDIO_RENDERING_START = 10002;
    public static final int MEDIA_INFO_BAD_INTERLEAVING = 800;
    public static final int MEDIA_INFO_BUFFERING_END = 702;
    public static final int MEDIA_INFO_BUFFERING_START = 701;
    public static final int MEDIA_INFO_METADATA_UPDATE = 802;
    public static final int MEDIA_INFO_NETWORK_BANDWIDTH = 703;
    public static final int MEDIA_INFO_NOT_SEEKABLE = 801;
    public static final int MEDIA_INFO_STARTED_AS_NEXT = 2;
    public static final int MEDIA_INFO_SUBTITLE_TIMED_OUT = 902;
    public static final int MEDIA_INFO_TIMED_TEXT_ERROR = 900;
    public static final int MEDIA_INFO_UNKNOWN = 1;
    public static final int MEDIA_INFO_UNSUPPORTED_SUBTITLE = 901;
    public static final int MEDIA_INFO_VIDEO_RENDERING_START = 3;
    public static final int MEDIA_INFO_VIDEO_ROTATION_CHANGED = 10001;
    public static final int MEDIA_INFO_VIDEO_TRACK_LAGGING = 700;

    public interface OnBufferingUpdateListener {
        void onBufferingUpdate(IMediaPlayer r3, int r4);
    }

    public interface OnCompletionListener {
        void onCompletion(IMediaPlayer r3);
    }

    public interface OnErrorListener {
        boolean onError(IMediaPlayer r3, int r4, int r5);
    }

    public interface OnInfoListener {
        boolean onInfo(IMediaPlayer r3, int r4, int r5);
    }

    public interface OnPreparedListener {
        void onPrepared(IMediaPlayer r3);
    }

    public interface OnSeekCompleteListener {
        void onSeekComplete(IMediaPlayer r3);
    }

    public interface OnTimedTextListener {
        void onTimedText(IMediaPlayer r3, IjkTimedText r4);
    }

    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(IMediaPlayer r3, int r4, int r5, int r6, int r7);
    }

    int getAudioSessionId();

    long getCurrentPosition();

    String getDataSource();

    long getDuration();

    MediaInfo getMediaInfo();

    ITrackInfo[] getTrackInfo();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    boolean isLooping();

    @Deprecated
    boolean isPlayable();

    boolean isPlaying();

    void pause() throws IllegalStateException;

    void prepareAsync() throws IllegalStateException;

    void release();

    void reset();

    void seekTo(long r3) throws IllegalStateException;

    void setAudioStreamType(int r3);

    void setDataSource(Context r3, Uri r4) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    @TargetApi(14)
    void setDataSource(Context r3, Uri r4, Map<String, String> r5) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    void setDataSource(FileDescriptor r3) throws IOException, IllegalArgumentException, IllegalStateException;

    void setDataSource(String r3) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    void setDataSource(IMediaDataSource r3);

    void setDisplay(SurfaceHolder r3);

    @Deprecated
    void setKeepInBackground(boolean r3);

    @Deprecated
    void setLogEnabled(boolean r3);

    void setLooping(boolean r3);

    void setOnBufferingUpdateListener(OnBufferingUpdateListener r3);

    void setOnCompletionListener(OnCompletionListener r3);

    void setOnErrorListener(OnErrorListener r3);

    void setOnInfoListener(OnInfoListener r3);

    void setOnPreparedListener(OnPreparedListener r3);

    void setOnSeekCompleteListener(OnSeekCompleteListener r3);

    void setOnTimedTextListener(OnTimedTextListener r3);

    void setOnVideoSizeChangedListener(OnVideoSizeChangedListener r3);

    void setScreenOnWhilePlaying(boolean r3);

    void setSurface(Surface r3);

    void setVolume(float r3, float r4);

    @Deprecated
    void setWakeMode(Context r3, int r4);

    void start() throws IllegalStateException;

    void stop() throws IllegalStateException;
}
