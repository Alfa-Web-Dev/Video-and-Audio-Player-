package tv.danmaku.ijk.media.player;

import tv.danmaku.ijk.media.player.misc.IMediaDataSource;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractMediaPlayer implements IMediaPlayer {
    private IMediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    private IMediaPlayer.OnCompletionListener mOnCompletionListener;
    private IMediaPlayer.OnErrorListener mOnErrorListener;
    private IMediaPlayer.OnInfoListener mOnInfoListener;
    private IMediaPlayer.OnPreparedListener mOnPreparedListener;
    private IMediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    private IMediaPlayer.OnTimedTextListener mOnTimedTextListener;
    private IMediaPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener;

    public AbstractMediaPlayer() {
    }

    protected final void notifyOnBufferingUpdate(int r3) {
        IMediaPlayer.OnBufferingUpdateListener r4 = this.mOnBufferingUpdateListener;
        if (r4 == null) goto L6;
        r4.onBufferingUpdate(this, r3);
        return;
    }

    protected final void notifyOnCompletion() {
        IMediaPlayer.OnCompletionListener r3 = this.mOnCompletionListener;
        if (r3 == null) goto L6;
        r3.onCompletion(this);
        return;
    }

    protected final boolean notifyOnError(int r3, int r4) {
        IMediaPlayer.OnErrorListener r5 = this.mOnErrorListener;
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.onError(this, r3, r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    protected final boolean notifyOnInfo(int r3, int r4) {
        IMediaPlayer.OnInfoListener r5 = this.mOnInfoListener;
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.onInfo(this, r3, r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    protected final void notifyOnPrepared() {
        IMediaPlayer.OnPreparedListener r3 = this.mOnPreparedListener;
        if (r3 == null) goto L6;
        r3.onPrepared(this);
        return;
    }

    protected final void notifyOnSeekComplete() {
        IMediaPlayer.OnSeekCompleteListener r3 = this.mOnSeekCompleteListener;
        if (r3 == null) goto L6;
        r3.onSeekComplete(this);
        return;
    }

    protected final void notifyOnTimedText(IjkTimedText r3) {
        IMediaPlayer.OnTimedTextListener r4 = this.mOnTimedTextListener;
        if (r4 == null) goto L6;
        r4.onTimedText(this, r3);
        return;
    }

    protected final void notifyOnVideoSizeChanged(int r7, int r8, int r9, int r10) {
        IMediaPlayer.OnVideoSizeChangedListener r3 = this.mOnVideoSizeChangedListener;
        if (r3 == null) goto L6;
        r3.onVideoSizeChanged(this, r7, r8, r9, r10);
        return;
    }

    public void resetListeners() {
        this.mOnPreparedListener = null;
        this.mOnBufferingUpdateListener = null;
        this.mOnCompletionListener = null;
        this.mOnSeekCompleteListener = null;
        this.mOnVideoSizeChangedListener = null;
        this.mOnErrorListener = null;
        this.mOnInfoListener = null;
        this.mOnTimedTextListener = null;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(IMediaDataSource r3) {
        throw new UnsupportedOperationException();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnBufferingUpdateListener(IMediaPlayer.OnBufferingUpdateListener r3) {
        this.mOnBufferingUpdateListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnCompletionListener(IMediaPlayer.OnCompletionListener r3) {
        this.mOnCompletionListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnErrorListener(IMediaPlayer.OnErrorListener r3) {
        this.mOnErrorListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnInfoListener(IMediaPlayer.OnInfoListener r3) {
        this.mOnInfoListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnPreparedListener(IMediaPlayer.OnPreparedListener r3) {
        this.mOnPreparedListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnSeekCompleteListener(IMediaPlayer.OnSeekCompleteListener r3) {
        this.mOnSeekCompleteListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnTimedTextListener(IMediaPlayer.OnTimedTextListener r3) {
        this.mOnTimedTextListener = r3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public final void setOnVideoSizeChangedListener(IMediaPlayer.OnVideoSizeChangedListener r3) {
        this.mOnVideoSizeChangedListener = r3;
    }
}
