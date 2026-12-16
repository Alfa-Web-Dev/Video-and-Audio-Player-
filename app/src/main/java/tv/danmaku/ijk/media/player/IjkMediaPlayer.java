package tv.danmaku.ijk.media.player;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.media3.common.C;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.player.annotations.AccessedByNative;
import tv.danmaku.ijk.media.player.annotations.CalledByNative;
import tv.danmaku.ijk.media.player.misc.IIjkIOHttp;
import tv.danmaku.ijk.media.player.misc.IMediaDataSource;
import tv.danmaku.ijk.media.player.misc.ITrackInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;
import tv.danmaku.ijk.media.player.pragma.DebugLog;

/* JADX INFO: loaded from: classes8.dex */
public final class IjkMediaPlayer extends AbstractMediaPlayer {
    public static final int FFP_PROPV_DECODER_AVCODEC = 1;
    public static final int FFP_PROPV_DECODER_MEDIACODEC = 2;
    public static final int FFP_PROPV_DECODER_UNKNOWN = 0;
    public static final int FFP_PROPV_DECODER_VIDEOTOOLBOX = 3;
    public static final int FFP_PROP_FLOAT_PLAYBACK_RATE = 10003;
    public static final int FFP_PROP_INT64_ASYNC_STATISTIC_BUF_BACKWARDS = 20201;
    public static final int FFP_PROP_INT64_ASYNC_STATISTIC_BUF_CAPACITY = 20203;
    public static final int FFP_PROP_INT64_ASYNC_STATISTIC_BUF_FORWARDS = 20202;
    public static final int FFP_PROP_INT64_AUDIO_CACHED_BYTES = 20008;
    public static final int FFP_PROP_INT64_AUDIO_CACHED_DURATION = 20006;
    public static final int FFP_PROP_INT64_AUDIO_CACHED_PACKETS = 20010;
    public static final int FFP_PROP_INT64_AUDIO_DECODER = 20004;
    public static final int FFP_PROP_INT64_BIT_RATE = 20100;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_BUF_FORWARDS = 20206;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_COUNT_BYTES = 20208;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_FILE_POS = 20207;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_PHYSICAL_POS = 20205;
    public static final int FFP_PROP_INT64_LATEST_SEEK_LOAD_DURATION = 20300;
    public static final int FFP_PROP_INT64_SELECTED_AUDIO_STREAM = 20002;
    public static final int FFP_PROP_INT64_SELECTED_TIMEDTEXT_STREAM = 20011;
    public static final int FFP_PROP_INT64_SELECTED_VIDEO_STREAM = 20001;
    public static final int FFP_PROP_INT64_TCP_SPEED = 20200;
    public static final int FFP_PROP_INT64_TRAFFIC_STATISTIC_BYTE_COUNT = 20204;
    public static final int FFP_PROP_INT64_VIDEO_CACHED_BYTES = 20007;
    public static final int FFP_PROP_INT64_VIDEO_CACHED_DURATION = 20005;
    public static final int FFP_PROP_INT64_VIDEO_CACHED_PACKETS = 20009;
    public static final int FFP_PROP_INT64_VIDEO_DECODER = 20003;
    public static final int IJK_LOG_DEBUG = 3;
    public static final int IJK_LOG_DEFAULT = 1;
    public static final int IJK_LOG_ERROR = 6;
    public static final int IJK_LOG_FATAL = 7;
    public static final int IJK_LOG_INFO = 4;
    public static final int IJK_LOG_SILENT = 8;
    public static final int IJK_LOG_UNKNOWN = 0;
    public static final int IJK_LOG_VERBOSE = 2;
    public static final int IJK_LOG_WARN = 5;
    private static final int MEDIA_BUFFERING_UPDATE = 3;
    private static final int MEDIA_ERROR = 100;
    private static final int MEDIA_INFO = 200;
    private static final int MEDIA_NOP = 0;
    private static final int MEDIA_PLAYBACK_COMPLETE = 2;
    private static final int MEDIA_PREPARED = 1;
    private static final int MEDIA_SEEK_COMPLETE = 4;
    protected static final int MEDIA_SET_VIDEO_SAR = 10001;
    private static final int MEDIA_SET_VIDEO_SIZE = 5;
    private static final int MEDIA_TIMED_TEXT = 99;
    public static final int OPT_CATEGORY_CODEC = 2;
    public static final int OPT_CATEGORY_FORMAT = 1;
    public static final int OPT_CATEGORY_PLAYER = 4;
    public static final int OPT_CATEGORY_SWS = 3;
    public static final int PROP_FLOAT_VIDEO_DECODE_FRAMES_PER_SECOND = 10001;
    public static final int PROP_FLOAT_VIDEO_OUTPUT_FRAMES_PER_SECOND = 10002;
    public static final int SDL_FCC_RV16 = 909203026;
    public static final int SDL_FCC_RV32 = 842225234;
    public static final int SDL_FCC_YV12 = 842094169;
    private static final String TAG = "tv.danmaku.ijk.media.player.IjkMediaPlayer";
    private static volatile boolean mIsLibLoaded;
    private static volatile boolean mIsNativeInitialized;
    private static final IjkLibLoader sLocalLibLoader = null;
    private String mDataSource;
    private EventHandler mEventHandler;

    @AccessedByNative
    private int mListenerContext;

    @AccessedByNative
    private long mNativeIjkIOHttp;

    @AccessedByNative
    private long mNativeMediaDataSource;

    @AccessedByNative
    private long mNativeMediaPlayer;

    @AccessedByNative
    private int mNativeSurfaceTexture;
    private OnControlMessageListener mOnControlMessageListener;
    private OnMediaCodecSelectListener mOnMediaCodecSelectListener;
    private OnNativeInvokeListener mOnNativeInvokeListener;
    private boolean mScreenOnWhilePlaying;
    private boolean mStayAwake;
    private SurfaceHolder mSurfaceHolder;
    private int mVideoHeight;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private PowerManager.WakeLock mWakeLock;

    public static class DefaultMediaCodecSelector implements OnMediaCodecSelectListener {
        public static final DefaultMediaCodecSelector sInstance = null;

        static {
            sInstance = new DefaultMediaCodecSelector();
        }

        public DefaultMediaCodecSelector() {
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnMediaCodecSelectListener
        @TargetApi(16)
        public String onMediaCodecSelect(IMediaPlayer r12, String r13, int r14, int r15) {
            if (TextUtils.isEmpty(r13) == false) goto L5;
            return null;
        L5:
            Log.i(IjkMediaPlayer.access$100(), String.format(Locale.US, "onSelectCodec: mime=%s, profile=%d, level=%d", new Object[]{r13, Integer.valueOf(r14), Integer.valueOf(r15)}));
            ArrayList r16 = new ArrayList();
            int r17 = MediaCodecList.getCodecCount();
            int r3 = 0;
        L6:
            if (r3 >= r17) goto L28;
            MediaCodecInfo r4 = MediaCodecList.getCodecInfoAt(r3);
            Log.d(IjkMediaPlayer.access$100(), String.format(Locale.US, "  found codec: %s", new Object[]{r4.getName()}));
            if (r4.isEncoder() == true) goto L26;
            String[] r5 = r4.getSupportedTypes();
            if (r5 == null) goto L26;
            int r6 = r5.length;
            int r7 = 0;
        L14:
            if (r7 >= r6) goto L26;
            String r8 = r5[r7];
            if (TextUtils.isEmpty(r8) == true) goto L25;
            String r9 = IjkMediaPlayer.access$100();
            Locale r10 = Locale.US;
            Log.d(r9, String.format(r10, "    mime: %s", new Object[]{r8}));
            if (r8.equalsIgnoreCase(r13) == false) goto L25;
            IjkMediaCodecInfo r11 = IjkMediaCodecInfo.setupCandidate(r4, r13);
            if (r11 == null) goto L25;
            r16.add(r11);
            Log.i(IjkMediaPlayer.access$100(), String.format(r10, "candidate codec: %s rank=%d", new Object[]{r4.getName(), Integer.valueOf(r11.mRank)}));
            r11.dumpProfileLevels(r13);
        L25:
            r7 = r7 + 1;
        L26:
            r3 = r3 + 1;
            goto L6
        L28:
            if (r16.isEmpty() == false) goto L30;
            return null;
        L30:
            IjkMediaCodecInfo r18 = (IjkMediaCodecInfo) r16.get(0);
            Iterator r19 = r16.iterator();
        L32:
            if (r19.hasNext() == false) goto L37;
            IjkMediaCodecInfo r110 = (IjkMediaCodecInfo) r19.next();
            if (r110.mRank <= r18.mRank) goto L32;
            r18 = r110;
            goto L32
        L37:
            if (r18.mRank >= 600) goto L40;
            Log.w(IjkMediaPlayer.access$100(), String.format(Locale.US, "unaccetable codec: %s", new Object[]{r18.mCodecInfo.getName()}));
            return null;
        L40:
            Log.i(IjkMediaPlayer.access$100(), String.format(Locale.US, "selected codec: %s rank=%d", new Object[]{r18.mCodecInfo.getName(), Integer.valueOf(r18.mRank)}));
            return r18.mCodecInfo.getName();
        }
    }

    private static class EventHandler extends Handler {
        private final WeakReference<IjkMediaPlayer> mWeakPlayer;

        public EventHandler(IjkMediaPlayer r3, Looper r4) {
            super(r4);
            this.mWeakPlayer = new WeakReference(r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r10) {
            IjkMediaPlayer r3 = this.mWeakPlayer.get();
            if (r3 == null) goto L68;
            long r4 = 0;
            if (IjkMediaPlayer.access$000(r3) == 0) goto L68;
            int r5 = r10.what;
            if (r5 != 0) goto L10;
            return;
        L10:
            if (r5 != 1) goto L12;
            r3.notifyOnPrepared();
            return;
        L12:
            if (r5 != 2) goto L14;
            IjkMediaPlayer.access$200(r3, false);
            r3.notifyOnCompletion();
            return;
        L14:
            if (r5 != 3) goto L16;
            long r6 = r10.arg1;
            if (r6 >= 0) goto L55;
            r6 = 0;
        L55:
            long r7 = r3.getDuration();
            long r8 = 100;
            if (r7 <= 0) goto L59;
            r4 = (r6 * 100) / r7;
        L59:
            if (r4 >= 100) goto L62;
            r8 = r4;
        L62:
            r3.notifyOnBufferingUpdate((int) r8);
            return;
        L16:
            if (r5 != 4) goto L18;
            r3.notifyOnSeekComplete();
            return;
        L18:
            if (r5 != 5) goto L20;
            IjkMediaPlayer.access$302(r3, r10.arg1);
            IjkMediaPlayer.access$402(r3, r10.arg2);
            r3.notifyOnVideoSizeChanged(IjkMediaPlayer.access$300(r3), IjkMediaPlayer.access$400(r3), IjkMediaPlayer.access$500(r3), IjkMediaPlayer.access$600(r3));
            return;
        L20:
            if (r5 == 99) goto L43;
            if (r5 != 100) goto L24;
            DebugLog.e(IjkMediaPlayer.access$100(), "Error (" + r10.arg1 + "," + r10.arg2 + ")");
            if (r3.notifyOnError(r10.arg1, r10.arg2) == true) goto L40;
            r3.notifyOnCompletion();
        L40:
            IjkMediaPlayer.access$200(r3, false);
            return;
        L24:
            if (r5 == 200) goto L32;
            if (r5 == 10001) goto L29;
            DebugLog.e(IjkMediaPlayer.access$100(), "Unknown message type " + r10.what);
            return;
        L29:
            IjkMediaPlayer.access$502(r3, r10.arg1);
            IjkMediaPlayer.access$602(r3, r10.arg2);
            r3.notifyOnVideoSizeChanged(IjkMediaPlayer.access$300(r3), IjkMediaPlayer.access$400(r3), IjkMediaPlayer.access$500(r3), IjkMediaPlayer.access$600(r3));
            return;
        L32:
            if (r10.arg1 != 3) goto L35;
            DebugLog.i(IjkMediaPlayer.access$100(), "Info: MEDIA_INFO_VIDEO_RENDERING_START\n");
        L35:
            r3.notifyOnInfo(r10.arg1, r10.arg2);
            return;
        L43:
            if (r10.obj != null) goto L46;
            r3.notifyOnTimedText(null);
            return;
        L46:
            r3.notifyOnTimedText(new IjkTimedText(new Rect(0, 0, 1, 1), (String) r10.obj));
            return;
        L68:
            DebugLog.w(IjkMediaPlayer.access$100(), "IjkMediaPlayer went away with unhandled events");
        }
    }

    public interface OnControlMessageListener {
        String onControlResolveSegmentUrl(int r3);
    }

    public interface OnMediaCodecSelectListener {
        String onMediaCodecSelect(IMediaPlayer r3, String r4, int r5, int r6);
    }

    public interface OnNativeInvokeListener {
        public static final String ARG_ERROR = "error";
        public static final String ARG_FAMILIY = "family";
        public static final String ARG_FD = "fd";
        public static final String ARG_HTTP_CODE = "http_code";
        public static final String ARG_IP = "ip";
        public static final String ARG_OFFSET = "offset";
        public static final String ARG_PORT = "port";
        public static final String ARG_RETRY_COUNTER = "retry_counter";
        public static final String ARG_SEGMENT_INDEX = "segment_index";
        public static final String ARG_URL = "url";
        public static final int CTRL_DID_TCP_OPEN = 131074;
        public static final int CTRL_WILL_CONCAT_RESOLVE_SEGMENT = 131079;
        public static final int CTRL_WILL_HTTP_OPEN = 131075;
        public static final int CTRL_WILL_LIVE_OPEN = 131077;
        public static final int CTRL_WILL_TCP_OPEN = 131073;
        public static final int EVENT_DID_HTTP_OPEN = 2;
        public static final int EVENT_DID_HTTP_SEEK = 4;
        public static final int EVENT_WILL_HTTP_OPEN = 1;
        public static final int EVENT_WILL_HTTP_SEEK = 3;

        boolean onNativeInvoke(int r3, Bundle r4);
    }

    static {
        sLocalLibLoader = new AnonymousClass1();
        mIsLibLoaded = false;
        mIsNativeInitialized = false;
    }

    public IjkMediaPlayer() {
        this(sLocalLibLoader);
    }

    private native String _getAudioCodecInfo();

    private static native String _getColorFormatName(int r3);

    private native int _getLoopCount();

    private native Bundle _getMediaMeta();

    private native float _getPropertyFloat(int r3, float r4);

    private native long _getPropertyLong(int r3, long r4);

    private native String _getVideoCodecInfo();

    private native void _pause() throws IllegalStateException;

    private native void _release();

    private native void _reset();

    private native void _setDataSource(String r3, String[] r4, String[] r5) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSource(IMediaDataSource r3) throws IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSourceFd(int r3) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSourceIjkIOHttp(IIjkIOHttp r3) throws IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setLoopCount(int r3);

    private native void _setOption(int r3, String r4, long r5);

    private native void _setOption(int r3, String r4, String r5);

    private native void _setPropertyFloat(int r3, float r4);

    private native void _setPropertyLong(int r3, long r4);

    private native void _setStreamSelected(int r3, boolean r4);

    private native void _setVideoSurface(Surface r3);

    private native void _start() throws IllegalStateException;

    private native void _stop() throws IllegalStateException;

    static /* synthetic */ long access$000(IjkMediaPlayer r3) {
        return r3.mNativeMediaPlayer;
    }

    static /* synthetic */ String access$100() {
        return TAG;
    }

    static /* synthetic */ void access$200(IjkMediaPlayer r3, boolean r4) {
        r3.stayAwake(r4);
    }

    static /* synthetic */ int access$300(IjkMediaPlayer r3) {
        return r3.mVideoWidth;
    }

    static /* synthetic */ int access$302(IjkMediaPlayer r3, int r4) {
        r3.mVideoWidth = r4;
        return r4;
    }

    static /* synthetic */ int access$400(IjkMediaPlayer r3) {
        return r3.mVideoHeight;
    }

    static /* synthetic */ int access$402(IjkMediaPlayer r3, int r4) {
        r3.mVideoHeight = r4;
        return r4;
    }

    static /* synthetic */ int access$500(IjkMediaPlayer r3) {
        return r3.mVideoSarNum;
    }

    static /* synthetic */ int access$502(IjkMediaPlayer r3, int r4) {
        r3.mVideoSarNum = r4;
        return r4;
    }

    static /* synthetic */ int access$600(IjkMediaPlayer r3) {
        return r3.mVideoSarDen;
    }

    static /* synthetic */ int access$602(IjkMediaPlayer r3, int r4) {
        r3.mVideoSarDen = r4;
        return r4;
    }

    public static String getColorFormatName(int r3) {
        return _getColorFormatName(r3);
    }

    private static void initNativeOnce() {
        monitor-enter(IjkMediaPlayer.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (mIsNativeInitialized == true) goto L9;
        native_init();     // Catch: Throwable -> L7
        mIsNativeInitialized = true;     // Catch: Throwable -> L7
    L9:
        monitor-exit(IjkMediaPlayer.class);     // Catch: Throwable -> L7
    }

    private void initPlayer(IjkLibLoader r3) {
        loadLibrariesOnce(r3);
        initNativeOnce();
        Looper r4 = Looper.myLooper();
        if (r4 == null) goto L5;
        this.mEventHandler = new EventHandler(this, r4);
    L9:
        native_setup(new WeakReference(this));
        return;
    L5:
        Looper r5 = Looper.getMainLooper();
        if (r5 == null) goto L8;
        this.mEventHandler = new EventHandler(this, r5);
        goto L9
    L8:
        this.mEventHandler = null;
        goto L9
    }

    public static void loadLibrariesOnce(IjkLibLoader r3) {
        monitor-enter(IjkMediaPlayer.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (mIsLibLoaded == true) goto L11;
        if (r3 != null) goto L10;
        r3 = sLocalLibLoader;     // Catch: Throwable -> L8
    L10:
        r3.loadLibrary("ijkffmpeg");     // Catch: Throwable -> L8
        r3.loadLibrary("ijksdl");     // Catch: Throwable -> L8
        r3.loadLibrary("ijkplayer");     // Catch: Throwable -> L8
        mIsLibLoaded = true;     // Catch: Throwable -> L8
    L11:
        monitor-exit(IjkMediaPlayer.class);     // Catch: Throwable -> L8
    }

    private native void native_finalize();

    private static native void native_init();

    private native void native_message_loop(Object r3);

    public static native void native_profileBegin(String r3);

    public static native void native_profileEnd();

    public static native void native_setLogLevel(int r3);

    private native void native_setup(Object r3);

    @CalledByNative
    private static boolean onNativeInvoke(Object r3, int r4, Bundle r5) {
        DebugLog.ifmt(TAG, "onNativeInvoke %d", new Object[]{Integer.valueOf(r4)});
        if (r3 == null) goto L32;
        if ((r3 instanceof WeakReference) == false) goto L32;
        IjkMediaPlayer r6 = (IjkMediaPlayer) ((WeakReference) r3).get();
        if (r6 == null) goto L30;
        OnNativeInvokeListener r7 = r6.mOnNativeInvokeListener;
        if (r7 == null) goto L14;
        if (r7.onNativeInvoke(r4, r5) == false) goto L14;
        return true;
    L14:
        if (r4 == 131079) goto L16;
        return false;
    L16:
        OnControlMessageListener r8 = r6.mOnControlMessageListener;
        if (r8 != null) goto L19;
        return false;
    L19:
        int r9 = r5.getInt(OnNativeInvokeListener.ARG_SEGMENT_INDEX, -1);
        if (r9 < 0) goto L28;
        String r10 = r8.onControlResolveSegmentUrl(r9);
        if (r10 == null) goto L26;
        r5.putString("url", r10);
        return true;
    L26:
        throw new RuntimeException(new IOException("onNativeInvoke() = <NULL newUrl>"));
    L28:
        throw new InvalidParameterException("onNativeInvoke(invalid segment index)");
    L30:
        throw new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
    L32:
        throw new IllegalStateException("<null weakThiz>.onNativeInvoke()");
    }

    @CalledByNative
    private static String onSelectCodec(Object r3, String r4, int r5, int r6) {
        if (r3 != null) goto L5;
    L15:
        return null;
    L5:
        if ((r3 instanceof WeakReference) == false) goto L15;
        IjkMediaPlayer r7 = (IjkMediaPlayer) ((WeakReference) r3).get();
        if (r7 != null) goto L10;
        return null;
    L10:
        OnMediaCodecSelectListener r8 = r7.mOnMediaCodecSelectListener;
        if (r8 != null) goto L14;
        r8 = DefaultMediaCodecSelector.sInstance;
    L14:
        return r8.onMediaCodecSelect(r7, r4, r5, r6);
    }

    @CalledByNative
    private static void postEventFromNative(Object r3, int r4, int r5, int r6, Object r7) {
        if (r3 == null) goto L17;
        IjkMediaPlayer r8 = (IjkMediaPlayer) ((WeakReference) r3).get();
        if (r8 != null) goto L8;
        return;
    L8:
        if (r4 == 200) goto L10;
    L12:
        EventHandler r9 = r8.mEventHandler;
        if (r9 == null) goto L16;
        Message r10 = r9.obtainMessage(r4, r5, r6, r7);
        r8.mEventHandler.sendMessage(r10);
        return;
    L16:
        return;
    L10:
        if (r5 != 2) goto L12;
        r8.start();
        goto L12
    }

    @SuppressLint({"Wakelock"})
    private void stayAwake(boolean r3) {
        PowerManager.WakeLock r4 = this.mWakeLock;
        if (r4 == null) goto L12;
        if (r3 == true) goto L6;
    L8:
        if (r3 == true) goto L12;
        if (this.mWakeLock.isHeld() == false) goto L12;
        this.mWakeLock.release();
        goto L12
    L6:
        if (r4.isHeld() == true) goto L8;
        this.mWakeLock.acquire();
    L12:
        this.mStayAwake = r3;
        updateSurfaceScreenOn();
    }

    private void updateSurfaceScreenOn() {
        SurfaceHolder r3 = this.mSurfaceHolder;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.mScreenOnWhilePlaying == true) goto L7;
    L9:
        boolean r4 = false;
    L10:
        r3.setKeepScreenOn(r4);
        return;
    L7:
        if (this.mStayAwake == false) goto L9;
        r4 = true;
        goto L10
    }

    public native void _prepareAsync() throws IllegalStateException;

    public void deselectTrack(int r3) {
        _setStreamSelected(r3, false);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        native_finalize();
    }

    public long getAsyncStatisticBufBackwards() {
        return _getPropertyLong(FFP_PROP_INT64_ASYNC_STATISTIC_BUF_BACKWARDS, 0);
    }

    public long getAsyncStatisticBufCapacity() {
        return _getPropertyLong(FFP_PROP_INT64_ASYNC_STATISTIC_BUF_CAPACITY, 0);
    }

    public long getAsyncStatisticBufForwards() {
        return _getPropertyLong(FFP_PROP_INT64_ASYNC_STATISTIC_BUF_FORWARDS, 0);
    }

    public long getAudioCachedBytes() {
        return _getPropertyLong(FFP_PROP_INT64_AUDIO_CACHED_BYTES, 0);
    }

    public long getAudioCachedDuration() {
        return _getPropertyLong(FFP_PROP_INT64_AUDIO_CACHED_DURATION, 0);
    }

    public long getAudioCachedPackets() {
        return _getPropertyLong(FFP_PROP_INT64_AUDIO_CACHED_PACKETS, 0);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native int getAudioSessionId();

    public long getBitRate() {
        return _getPropertyLong(FFP_PROP_INT64_BIT_RATE, 0);
    }

    public long getCacheStatisticBufForwards() {
        return _getPropertyLong(FFP_PROP_INT64_CACHE_STATISTIC_BUF_FORWARDS, 0);
    }

    public long getCacheStatisticCountBytes() {
        return _getPropertyLong(FFP_PROP_INT64_CACHE_STATISTIC_COUNT_BYTES, 0);
    }

    public long getCacheStatisticFilePos() {
        return _getPropertyLong(FFP_PROP_INT64_CACHE_STATISTIC_FILE_POS, 0);
    }

    public long getCacheStatisticPhysicalPos() {
        return _getPropertyLong(FFP_PROP_INT64_CACHE_STATISTIC_PHYSICAL_POS, 0);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native long getCurrentPosition();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native long getDuration();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        MediaInfo r3 = new MediaInfo();
        r3.mMediaPlayerName = "ijkplayer";
        String r4 = _getVideoCodecInfo();
        if (TextUtils.isEmpty(r4) == true) goto L10;
        String[] r5 = r4.split(",");
        if (r5.length < 2) goto L8;
        r3.mVideoDecoder = r5[0];
        r3.mVideoDecoderImpl = r5[1];
        goto L10
    L8:
        if (r5.length < 1) goto L10;
        r3.mVideoDecoder = r5[0];
        r3.mVideoDecoderImpl = "";
    L10:
        String r6 = _getAudioCodecInfo();
        if (TextUtils.isEmpty(r6) == true) goto L23;
        String[] r7 = r6.split(",");
        if (r7.length < 2) goto L16;
        r3.mAudioDecoder = r7[0];
        r3.mAudioDecoderImpl = r7[1];
        goto L23
    L16:
        if (r7.length < 1) goto L23;
        r3.mAudioDecoder = r7[0];
        r3.mAudioDecoderImpl = "";
    L23:
        r3.mMeta = IjkMediaMeta.parse(_getMediaMeta());     // Catch: Throwable -> L20
        return r3;
    L20:
        th = move-exception;
        th.printStackTrace();
        return r3;
    }

    public Bundle getMediaMeta() {
        return _getMediaMeta();
    }

    public long getSeekLoadDuration() {
        return _getPropertyLong(FFP_PROP_INT64_LATEST_SEEK_LOAD_DURATION, 0);
    }

    public int getSelectedTrack(int r4) {
        if (r4 != 1) goto L5;
        long r3 = _getPropertyLong(20001, -1);
    L12:
        return (int) r3;
    L5:
        if (r4 != 2) goto L7;
        r3 = _getPropertyLong(FFP_PROP_INT64_SELECTED_AUDIO_STREAM, -1);
        goto L12
    L7:
        if (r4 == 3) goto L10;
        return -1;
    L10:
        r3 = _getPropertyLong(FFP_PROP_INT64_SELECTED_TIMEDTEXT_STREAM, -1);
        goto L12
    }

    public float getSpeed(float r3) {
        return _getPropertyFloat(FFP_PROP_FLOAT_PLAYBACK_RATE, 0.0f);
    }

    public long getTcpSpeed() {
        return _getPropertyLong(FFP_PROP_INT64_TCP_SPEED, 0);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public /* bridge */ /* synthetic */ ITrackInfo[] getTrackInfo() {
        return getTrackInfo();
    }

    public long getTrafficStatisticByteCount() {
        return _getPropertyLong(FFP_PROP_INT64_TRAFFIC_STATISTIC_BYTE_COUNT, 0);
    }

    public long getVideoCachedBytes() {
        return _getPropertyLong(FFP_PROP_INT64_VIDEO_CACHED_BYTES, 0);
    }

    public long getVideoCachedDuration() {
        return _getPropertyLong(FFP_PROP_INT64_VIDEO_CACHED_DURATION, 0);
    }

    public long getVideoCachedPackets() {
        return _getPropertyLong(FFP_PROP_INT64_VIDEO_CACHED_PACKETS, 0);
    }

    public float getVideoDecodeFramesPerSecond() {
        return _getPropertyFloat(10001, 0.0f);
    }

    public int getVideoDecoder() {
        return (int) _getPropertyLong(FFP_PROP_INT64_VIDEO_DECODER, 0);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public float getVideoOutputFramesPerSecond() {
        return _getPropertyFloat(10002, 0.0f);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return this.mVideoSarDen;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return this.mVideoSarNum;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        if (_getLoopCount() == 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native boolean isPlaying();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        stayAwake(false);
        _pause();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        _prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        stayAwake(false);
        updateSurfaceScreenOn();
        resetListeners();
        _release();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        stayAwake(false);
        _reset();
        this.mEventHandler.removeCallbacksAndMessages(null);
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer
    public void resetListeners() {
        super.resetListeners();
        this.mOnMediaCodecSelectListener = null;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native void seekTo(long r3) throws IllegalStateException;

    public void selectTrack(int r3) {
        _setStreamSelected(r3, true);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int r3) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context r3, Uri r4) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        setDataSource(r3, r4, null);
    }

    public void setDataSourceIjkIOHttp(IIjkIOHttp r3) throws IllegalArgumentException, SecurityException, IllegalStateException {
        _setDataSourceIjkIOHttp(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder r3) {
        this.mSurfaceHolder = r3;
        if (r3 == null) goto L5;
        Surface r4 = r3.getSurface();
    L6:
        _setVideoSurface(r4);
        updateSurfaceScreenOn();
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean r3) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean r3) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean r5) {
        int r6 = !r5 ? 1 : 0;
        setOption(4, "loop", r6);
        _setLoopCount(r6);
    }

    public void setOnControlMessageListener(OnControlMessageListener r3) {
        this.mOnControlMessageListener = r3;
    }

    public void setOnMediaCodecSelectListener(OnMediaCodecSelectListener r3) {
        this.mOnMediaCodecSelectListener = r3;
    }

    public void setOnNativeInvokeListener(OnNativeInvokeListener r3) {
        this.mOnNativeInvokeListener = r3;
    }

    public void setOption(int r3, String r4, String r5) {
        _setOption(r3, r4, r5);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean r3) {
        if (this.mScreenOnWhilePlaying == r3) goto L10;
        if (r3 == true) goto L6;
    L8:
        this.mScreenOnWhilePlaying = r3;
        updateSurfaceScreenOn();
        return;
    L6:
        if (this.mSurfaceHolder != null) goto L8;
        DebugLog.w(TAG, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
        goto L8
    }

    public void setSpeed(float r3) {
        _setPropertyFloat(FFP_PROP_FLOAT_PLAYBACK_RATE, r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface r3) {
        if (this.mScreenOnWhilePlaying == false) goto L6;
        if (r3 == null) goto L6;
        DebugLog.w(TAG, "setScreenOnWhilePlaying(true) is ineffective for Surface");
    L6:
        this.mSurfaceHolder = null;
        _setVideoSurface(r3);
        updateSurfaceScreenOn();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native void setVolume(float r3, float r4);

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @SuppressLint({"Wakelock"})
    public void setWakeMode(Context r4, int r5) {
        PowerManager.WakeLock r3 = this.mWakeLock;
        if (r3 != null) goto L5;
        boolean r6 = false;
    L10:
        PowerManager.WakeLock r7 = ((PowerManager) r4.getSystemService("power")).newWakeLock(r5 | C.BUFFER_FLAG_LAST_SAMPLE, IjkMediaPlayer.class.getName());
        this.mWakeLock = r7;
        r7.setReferenceCounted(false);
        if (r6 == false) goto L14;
        this.mWakeLock.acquire();
        return;
    L14:
        return;
    L5:
        if (r3.isHeld() == false) goto L7;
        this.mWakeLock.release();
        r6 = true;
    L8:
        this.mWakeLock = null;
        goto L10
    L7:
        r6 = false;
        goto L8
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        stayAwake(true);
        _start();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        stayAwake(false);
        _stop();
    }

    public IjkMediaPlayer(IjkLibLoader r3) {
        this.mWakeLock = null;
        initPlayer(r3);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public IjkTrackInfo[] getTrackInfo() {
        Bundle r3 = getMediaMeta();
        if (r3 != null) goto L5;
        return null;
    L5:
        IjkMediaMeta r4 = IjkMediaMeta.parse(r3);
        if (r4 != null) goto L8;
    L25:
        return null;
    L8:
        if (r4.mStreams == null) goto L25;
        ArrayList r5 = new ArrayList();
        Iterator<IjkMediaMeta.IjkStreamMeta> r6 = r4.mStreams.iterator();
    L12:
        if (r6.hasNext() == false) goto L24;
        IjkMediaMeta.IjkStreamMeta r7 = r6.next();
        IjkTrackInfo r8 = new IjkTrackInfo(r7);
        if (r7.mType.equalsIgnoreCase("video") == false) goto L17;
        r8.setTrackType(1);
    L22:
        r5.add(r8);
        goto L12
    L17:
        if (r7.mType.equalsIgnoreCase("audio") == false) goto L20;
        r8.setTrackType(2);
        goto L22
    L20:
        if (r7.mType.equalsIgnoreCase("timedtext") == false) goto L22;
        r8.setTrackType(3);
        goto L22
    L24:
        return (IjkTrackInfo[]) r5.toArray(new IjkTrackInfo[r5.size()]);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    public void setDataSource(Context r9, Uri r10, Map<String, String> r11) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        String r3 = r10.getScheme();
        if ("file".equals(r3) == false) goto L7;
        setDataSource(r10.getPath());
        return;
    L7:
        if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equals(r3) == true) goto L9;
    L15:
        AssetFileDescriptor r4 = null;
        r4 = r9.getContentResolver().openAssetFileDescriptor(r10, "r");     // Catch: IOException -> L28 SecurityException -> L29 Throwable -> L37
        if (r4 != null) goto L23;
        if (r4 == null) goto L56;
        r4.close();
        return;
    L56:
        return;
    L23:
        if (r4.getDeclaredLength() < 0) goto L52;
        setDataSource(r4.getFileDescriptor(), r4.getStartOffset(), r4.getDeclaredLength());     // Catch: Throwable -> L35 IOException -> L48 SecurityException -> L49
    L33:
        r4.close();
        return;
    L35:
        th = th;
    L36:
        Throwable r12 = th;
    L39:
        if (r4 == null) goto L57;
        r4.close();
        throw r12;
    L57:
        throw r12;
    L52:
        setDataSource(r4.getFileDescriptor());     // Catch: Throwable -> L26 IOException -> L28 SecurityException -> L29
    L26:
        th = move-exception;
        r12 = th;
    L37:
        th = th;
    L42:
        if (r4 == null) goto L46;
    L43:
        r4.close();
    L46:
        Log.d(TAG, "Couldn't open file on client side, trying server side");
        setDataSource(r10.toString(), r11);
        return;
    L44:
        if (r4 == null) goto L46;
    L9:
        if ("settings".equals(r10.getAuthority()) == false) goto L15;
        r10 = RingtoneManager.getActualDefaultRingtoneUri(r9, RingtoneManager.getDefaultType(r10));
        if (r10 != null) goto L15;
        throw new FileNotFoundException("Failed to resolve default ringtone");
    }

    public void setOption(int r3, String r4, long r5) {
        _setOption(r3, r4, r5);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String r3) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.mDataSource = r3;
        _setDataSource(r3, null, null);
    }

    public void setDataSource(String r5, Map<String, String> r6) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        if (r6 != null) goto L4;
    L12:
        setDataSource(r5);
        return;
    L4:
        if (r6.isEmpty() == true) goto L12;
        StringBuilder r3 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        Map.Entry<String, String> r4 = r7.next();
        r3.append(r4.getKey());
        r3.append(":");
        if (TextUtils.isEmpty(r4.getValue()) == true) goto L11;
        r3.append(r4.getValue());
    L11:
        r3.append("\r\n");
        setOption(1, "headers", r3.toString());
        setOption(1, "protocol_whitelist", "async,cache,crypto,file,http,https,ijkhttphook,ijkinject,ijklivehook,ijklongurl,ijksegment,ijktcphook,pipe,rtp,tcp,tls,udp,ijkurlhook,data");
        goto L7
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(13)
    public void setDataSource(FileDescriptor r3) throws IOException, IllegalArgumentException, IllegalStateException {
        ParcelFileDescriptor r4 = ParcelFileDescriptor.dup(r3);
        _setDataSourceFd(r4.getFd());     // Catch: Throwable -> L6
        r4.close();
        return;
    L6:
        th = move-exception;
        r4.close();
        throw th;
    }

    private void setDataSource(FileDescriptor r3, long r4, long r5) throws IOException, IllegalArgumentException, IllegalStateException {
        setDataSource(r3);
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer, tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(IMediaDataSource r3) throws IllegalArgumentException, SecurityException, IllegalStateException {
        _setDataSource(r3);
    }
}
