package hb.xvideoplayer;

/* JADX INFO: loaded from: classes7.dex */
public interface MxMediaPlayerListener {
    void autoFullscreen(float r3);

    void autoQuitFullscreen();

    int getScreenType();

    int getState();

    String getUrl();

    void goBackNormalListener();

    void onAutoCompletion();

    void onBufferingUpdate(int r3);

    void onCompletion();

    void onError(int r3, int r4);

    void onInfo(int r3, int r4);

    void onPrepared();

    void onScrollChange();

    void onSeekComplete();

    void onVideoSizeChanged();

    boolean quitFullscreenOrTinyListener();
}
