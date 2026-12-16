package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.media.TimedText;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import tv.danmaku.ijk.media.player.misc.AndroidTrackInfo;
import tv.danmaku.ijk.media.player.misc.IMediaDataSource;
import tv.danmaku.ijk.media.player.misc.ITrackInfo;
import tv.danmaku.ijk.media.player.pragma.DebugLog;

/* JADX INFO: loaded from: classes8.dex */
public class AndroidMediaPlayer extends AbstractMediaPlayer {
    private static MediaInfo sMediaInfo;
    private String mDataSource;
    private final Object mInitLock;
    private final AndroidMediaPlayerListenerHolder mInternalListenerAdapter;
    private final MediaPlayer mInternalMediaPlayer;
    private boolean mIsReleased;
    private MediaDataSource mMediaDataSource;

    private class AndroidMediaPlayerListenerHolder implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnTimedTextListener {
        public final WeakReference<AndroidMediaPlayer> mWeakMediaPlayer;
        final /* synthetic */ AndroidMediaPlayer this$0;

        public AndroidMediaPlayerListenerHolder(AndroidMediaPlayer r3, AndroidMediaPlayer r4) {
            this.this$0 = r3;
            this.mWeakMediaPlayer = new WeakReference(r4);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer r3, int r4) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnBufferingUpdate(r4);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r3) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnCompletion();
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r3, int r4, int r5) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return false;
        L5:
            if (this.this$0.notifyOnError(r4, r5) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer r3, int r4, int r5) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return false;
        L5:
            if (this.this$0.notifyOnInfo(r4, r5) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r3) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnPrepared();
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer r3) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnSeekComplete();
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public void onTimedText(MediaPlayer r3, TimedText r4) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            IjkTimedText r5 = new IjkTimedText(r4.getBounds(), r4.getText());
            this.this$0.notifyOnTimedText(r5);
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer r3, int r4, int r5) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnVideoSizeChanged(r4, r5, 1, 1);
        }
    }

    @TargetApi(23)
    private static class MediaDataSourceProxy extends MediaDataSource {
        private final IMediaDataSource mMediaDataSource;

        public MediaDataSourceProxy(IMediaDataSource r3) {
            this.mMediaDataSource = r3;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mMediaDataSource.close();
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return this.mMediaDataSource.getSize();
        }

        @Override // android.media.MediaDataSource
        public int readAt(long r7, byte[] r9, int r10, int r11) throws IOException {
            return this.mMediaDataSource.readAt(r7, r9, r10, r11);
        }
    }

    public AndroidMediaPlayer() {
        Object r3 = new Object();
        this.mInitLock = r3;
        monitor-enter(r3);
        MediaPlayer r4 = new MediaPlayer();     // Catch: Throwable -> L8
        this.mInternalMediaPlayer = r4;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        r4.setAudioStreamType(3);
        this.mInternalListenerAdapter = new AndroidMediaPlayerListenerHolder(this, this);
        attachInternalListeners();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void attachInternalListeners() {
        this.mInternalMediaPlayer.setOnPreparedListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnBufferingUpdateListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnCompletionListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnSeekCompleteListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnVideoSizeChangedListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnErrorListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnInfoListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnTimedTextListener(this.mInternalListenerAdapter);
    }

    private void releaseMediaDataSource() {
        MediaDataSource r3 = this.mMediaDataSource;
        if (r3 == null) goto L12;
        r3.close();     // Catch: IOException -> L6
    L8:
        this.mMediaDataSource = null;
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.mInternalMediaPlayer.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        return this.mInternalMediaPlayer.getCurrentPosition();
    L5:
        e = move-exception;
        DebugLog.printStackTrace(e);
        return 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        return this.mInternalMediaPlayer.getDuration();
    L5:
        e = move-exception;
        DebugLog.printStackTrace(e);
        return 0;
    }

    public MediaPlayer getInternalMediaPlayer() {
        return this.mInternalMediaPlayer;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        if (sMediaInfo != null) goto L6;
        MediaInfo r3 = new MediaInfo();
        r3.mVideoDecoder = "android";
        r3.mVideoDecoderImpl = "HW";
        r3.mAudioDecoder = "android";
        r3.mAudioDecoderImpl = "HW";
        sMediaInfo = r3;
    L6:
        return sMediaInfo;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public ITrackInfo[] getTrackInfo() {
        return AndroidTrackInfo.fromMediaPlayer(this.mInternalMediaPlayer);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mInternalMediaPlayer.getVideoHeight();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mInternalMediaPlayer.getVideoWidth();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        return this.mInternalMediaPlayer.isLooping();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        return this.mInternalMediaPlayer.isPlaying();
    L4:
        e = move-exception;
        DebugLog.printStackTrace(e);
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        this.mInternalMediaPlayer.pause();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        this.mInternalMediaPlayer.prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        this.mIsReleased = true;
        this.mInternalMediaPlayer.release();
        releaseMediaDataSource();
        resetListeners();
        attachInternalListeners();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        this.mInternalMediaPlayer.reset();     // Catch: IllegalStateException -> L4
    L6:
        releaseMediaDataSource();
        resetListeners();
        attachInternalListeners();
        return;
    L4:
        e = move-exception;
        DebugLog.printStackTrace(e);
        goto L6
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long r3) throws IllegalStateException {
        this.mInternalMediaPlayer.seekTo((int) r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int r3) {
        this.mInternalMediaPlayer.setAudioStreamType(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context r3, Uri r4) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.mInternalMediaPlayer.setDataSource(r3, r4);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder r3) {
        Object r4 = this.mInitLock;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsReleased == true) goto L9;
        this.mInternalMediaPlayer.setDisplay(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean r3) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean r3) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean r3) {
        this.mInternalMediaPlayer.setLooping(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean r3) {
        this.mInternalMediaPlayer.setScreenOnWhilePlaying(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    public void setSurface(Surface r3) {
        this.mInternalMediaPlayer.setSurface(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float r3, float r4) {
        this.mInternalMediaPlayer.setVolume(r3, r4);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context r3, int r4) {
        this.mInternalMediaPlayer.setWakeMode(r3, r4);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        this.mInternalMediaPlayer.start();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        this.mInternalMediaPlayer.stop();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    public void setDataSource(Context r3, Uri r4, Map<String, String> r5) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.mInternalMediaPlayer.setDataSource(r3, r4, r5);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor r3) throws IOException, IllegalArgumentException, IllegalStateException {
        this.mInternalMediaPlayer.setDataSource(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String r4) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.mDataSource = r4;
        Uri r3 = Uri.parse(r4);
        String r5 = r3.getScheme();
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L8:
        this.mInternalMediaPlayer.setDataSource(r4);
        return;
    L5:
        if (r5.equalsIgnoreCase("file") == false) goto L8;
        this.mInternalMediaPlayer.setDataSource(r3.getPath());
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer, tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(23)
    public void setDataSource(IMediaDataSource r3) {
        releaseMediaDataSource();
        MediaDataSourceProxy r4 = new MediaDataSourceProxy(r3);
        this.mMediaDataSource = r4;
        this.mInternalMediaPlayer.setDataSource(r4);
    }
}
