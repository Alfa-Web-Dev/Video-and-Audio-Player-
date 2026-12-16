package hb.xvideoplayer;

import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Surface;
import com.rocks.themelibrary.MyLogsKt;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class MxMediaManager implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener {
    public static final int HANDLER_PREPARE = 0;
    public static final int HANDLER_RELEASE = 2;
    public static final int HANDLER_SET_DISPLAY = 1;
    private static String TAG = "MxVideoPlayer";
    public static MxTextureView mTextureView;
    private static MxMediaManager mxMediaManager;
    boolean SCALE_FULL;
    public int bufferPercent;
    public int mBackUpBufferState;
    public int mCurVideoHeight;
    public int mCurVideoWidth;
    public int mDisplayVideoHeight;
    public int mDisplayVideoWidth;
    public boolean mIsShowBottomProgressBar;
    public int mLastState;
    private MediaHandler mMediaHandler;
    private IjkMediaPlayer mMediaPlayer;
    public int mVideoRotation;
    private Handler mainThreadHandler;

    private class DataBean {
        boolean looping;
        Map<String, String> mapHeadData;
        final /* synthetic */ MxMediaManager this$0;
        String url;

        DataBean(MxMediaManager r3, String r4, Map<String, String> r5, boolean r6) {
            this.this$0 = r3;
            this.url = r4;
            this.mapHeadData = r5;
            this.looping = r6;
        }
    }

    private class MediaHandler extends Handler {
        final /* synthetic */ MxMediaManager this$0;

        public MediaHandler(MxMediaManager r3, Looper r4) {
            this.this$0 = r3;
            super(r4);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r12) {
            super.handleMessage(r12);
            int r3 = r12.what;
            if (r3 == 0) goto L22;
            if (r3 == 1) goto L9;
            if (r3 != 2) goto L25;
            MxMediaManager.access$000(this.this$0).reset();
            MxMediaManager.access$000(this.this$0).release();
            return;
        L25:
            return;
        L9:
            Object r13 = r12.obj;
            if (r13 != null) goto L13;
            MxMediaManager.access$000(MxMediaManager.getInstance()).setSurface(null);
            return;
        L13:
            Surface r14 = (Surface) r13;
            if (r14.isValid() == false) goto L24;
            MxMediaManager.access$000(this.this$0).setSurface(r14);
            MxMediaManager.access$200(this.this$0).post(new AnonymousClass1(this));
            return;
        L24:
            return;
        L22:
            MxMediaManager r4 = this.this$0;     // Catch: Exception -> L19
            r4.mCurVideoWidth = 0;     // Catch: Exception -> L19
            r4.mCurVideoHeight = 0;     // Catch: Exception -> L19
            MxMediaManager.access$000(r4).release();     // Catch: Exception -> L19
            MxMediaManager.access$002(this.this$0, new IjkMediaPlayer());     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setAudioStreamType(3);     // Catch: Exception -> L19
            DataBean r15 = (DataBean) r12.obj;     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setDataSource(r15.url, r15.mapHeadData);     // Catch: Exception -> L19
            Log.d("MXPLAYER", "MXPLAYER " + r15.url);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setLooping(r15.looping);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnPreparedListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnCompletionListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnBufferingUpdateListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setScreenOnWhilePlaying(true);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnSeekCompleteListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnErrorListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnInfoListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOnVideoSizeChangedListener(this.this$0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).prepareAsync();     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "opensles", 1);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "mediacodec", 0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "mediacodec-auto-rotate", 1);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "overlay-format", 842225234);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(1, "timeout", 10000000);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "framedrop", 1);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "start-on-prepared", 0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(1, "http-detect-range-support", 0);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(2, "skip_loop_filter", 48);     // Catch: Exception -> L19
            MxMediaManager.access$000(this.this$0).setOption(4, "vf0", "yadif");     // Catch: Exception -> L19
            return;
        L19:
            e = move-exception;
            Log.d("MXPLAYER", "MXPLAYER ERROR" + e.toString());
            e.printStackTrace();
            Log.e(MxMediaManager.access$100(), "handleMessage: prepare video error: " + e.getMessage());
            MyLogsKt.a(new Throwable("IJK Player Initilize issue ", e));
        }
    }

    static {
    }

    private MxMediaManager() {
        this.mIsShowBottomProgressBar = true;
        this.mCurVideoWidth = 0;
        this.mCurVideoHeight = 0;
        this.bufferPercent = 0;
        this.mBackUpBufferState = -1;
        this.mDisplayVideoWidth = 0;
        this.mDisplayVideoHeight = 0;
        this.SCALE_FULL = true;
        this.mMediaPlayer = new IjkMediaPlayer();     // Catch: Exception -> L5
        HandlerThread r3 = new HandlerThread(TAG);     // Catch: Exception -> L5
        r3.start();     // Catch: Exception -> L5
        this.mMediaHandler = new MediaHandler(this, r3.getLooper());     // Catch: Exception -> L5
        this.mainThreadHandler = new Handler();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        MyLogsKt.a(new Throwable("Excpetion in MxMediaManager ", e));
    }

    static /* synthetic */ IjkMediaPlayer access$000(MxMediaManager r3) {
        return r3.mMediaPlayer;
    }

    static /* synthetic */ IjkMediaPlayer access$002(MxMediaManager r3, IjkMediaPlayer r4) {
        r3.mMediaPlayer = r4;
        return r4;
    }

    static /* synthetic */ String access$100() {
        return TAG;
    }

    static /* synthetic */ Handler access$200(MxMediaManager r3) {
        return r3.mainThreadHandler;
    }

    private void enableHardwareDecoding() {
        if (this.mMediaPlayer == null) goto L6;
        IjkMediaPlayer r3 = this.mMediaPlayer;
        r3.setOption(4, "mediacodec", 1);
        r3.setOption(4, "mediacodec-auto-rotate", 1);
        r3.setOption(4, "overlay-format", 842225234);
        r3.setOption(4, "framedrop", 60);
        r3.setOption(4, "max-fps", 0);
        r3.setOption(2, "skip_loop_filter", 48);
        return;
    }

    public static MxMediaManager getInstance() {
        if (mxMediaManager != null) goto L16;
        monitor-enter(MxMediaManager.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (mxMediaManager != null) goto L11;
        mxMediaManager = new MxMediaManager();     // Catch: Throwable -> L9
    L11:
        monitor-exit(MxMediaManager.class);     // Catch: Throwable -> L9
    L16:
        return mxMediaManager;
    }

    public IjkMediaPlayer getPlayer() {
        return this.mMediaPlayer;
    }

    public Point getVideoSize() {
        this.SCALE_FULL = true;
        if (this.mDisplayVideoWidth == 0) goto L9;
        if (this.mDisplayVideoHeight == 0) goto L9;
        int r3 = this.mDisplayVideoHeight;
        return new Point(r3, r3);
    L9:
        if (this.mCurVideoWidth != 0) goto L11;
        return null;
    L11:
        if (this.mCurVideoHeight != 0) goto L13;
        return null;
    L13:
        return new Point(this.mCurVideoWidth, this.mCurVideoHeight);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer r3, final int r4) {
        this.mainThreadHandler.post(new AnonymousClass2(this, r4));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer r3) {
        this.mainThreadHandler.post(new AnonymousClass3(this));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer r3, final int r4, final int r5) {
        this.mainThreadHandler.post(new AnonymousClass4(this, r4, r5));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer r3, final int r4, final int r5) {
        this.mainThreadHandler.post(new AnonymousClass5(this, r4, r5));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer r3) {
        this.mainThreadHandler.post(new AnonymousClass1(this));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer r3) {
        this.mainThreadHandler.post(new AnonymousClass6(this));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer r3, int r4, int r5, int r6, int r7) {
        this.mCurVideoWidth = r3.getVideoWidth();
        this.mCurVideoHeight = r3.getVideoHeight();
        this.mainThreadHandler.post(new AnonymousClass7(this));
    }

    public void prepare(String r3, Map<String, String> r4, boolean r5) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        Message r6 = Message.obtain();
        r6.obj = new DataBean(this, r3, r4, r5);
        r6.what = 0;
        this.mMediaHandler.sendMessage(r6);
        return;
    }

    public void releaseMediaPlayer() {
        Message r3 = Message.obtain();
        r3.what = 2;
        this.mMediaHandler.sendMessage(r3);
    }

    public void setDecodeMode(int r10) {
        IjkMediaPlayer r3 = this.mMediaPlayer;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r10 != 1) goto L7;
        r3.setOption(4, "framedrop", 60);
        this.mMediaPlayer.setOption(4, "mediacodec", 1);
    L8:
        this.mMediaPlayer.setOnMediaCodecSelectListener(new AnonymousClass8(this));
        return;
    L7:
        r3.setOption(4, "framedrop", 1);
        this.mMediaPlayer.setOption(4, "mediacodec", 0);
        goto L8
    }

    public void setDisplay(Surface r3) {
        Message r4 = Message.obtain();
        r4.what = 1;
        r4.obj = r3;
        this.mMediaHandler.sendMessage(r4);
    }

    public void setDisplayWIdthHeight(DisplayMetrics r3) {
        this.mDisplayVideoHeight = r3.heightPixels;
        this.mDisplayVideoWidth = r3.widthPixels;
    }

    public void setSpeed(float r3, boolean r4) {
        if (this.mMediaPlayer == null) goto L14;
        IjkMediaPlayer r5 = this.mMediaPlayer;
        if (r3 <= 0.0f) goto L15;
        if (r5 == null) goto L16;
        r5.setSpeed(r3);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        return;
    L16:
        return;
    L15:
        return;
    }
}
