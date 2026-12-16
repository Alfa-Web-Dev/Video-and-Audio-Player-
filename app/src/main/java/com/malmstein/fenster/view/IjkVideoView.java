package com.malmstein.fenster.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.OptIn;
import androidx.appcompat.app.AlertDialog;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.malmstein.fenster.IjkPlayerListener;
import com.malmstein.fenster.play.AudioListener;
import com.malmstein.fenster.play.IjkPlayerEventListener;
import com.malmstein.fenster.zoomable.MeasureHelper;
import com.malmstein.fenster.zoomable.ZoomableTextureView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.UtilsKt;
import es.dmoral.toasty.Toasty;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
@OptIn(markerClass = {UnstableApi.class})
public class IjkVideoView extends ZoomableTextureView implements IjkPlayerEventListener, IjkPlayerEventListener.CustomAudioComponent {
    private static final ReplayListener U = null;
    private static final long V = 0;
    private IMediaPlayer.OnPreparedListener A;
    private int B;
    private IMediaPlayer.OnInfoListener C;
    private int D;
    private boolean E;
    private boolean F;
    private boolean G;
    private IjkPlayerListener H;
    private float I;
    private AlertDialog J;
    private IMediaPlayer.OnVideoSizeChangedListener K;
    private IMediaPlayer.OnSeekCompleteListener L;
    private IMediaPlayer.OnPreparedListener M;
    private IMediaPlayer.OnCompletionListener N;
    private IMediaPlayer.OnInfoListener O;
    private IMediaPlayer.OnErrorListener P;
    private IMediaPlayer.OnBufferingUpdateListener Q;
    private TextureView.SurfaceTextureListener R;
    private final IMediaPlayer.OnInfoListener S;
    private Handler T;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CopyOnWriteArraySet f51242n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AudioAttributes f51243o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f51244p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f51245q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AudioTrackUpdateListener f51246r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private VideoSizeCalculator f51247s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f51248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f51249u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Uri f51250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Map f51251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SurfaceTexture f51252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private IjkMediaPlayer f51253y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f51254z;

    /* JADX INFO: renamed from: com.malmstein.fenster.view.IjkVideoView$12, reason: invalid class name */
    class AnonymousClass12 implements IMediaPlayer.OnSeekCompleteListener {
        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer r3) {
        }
    }

    /* JADX INFO: renamed from: com.malmstein.fenster.view.IjkVideoView$14, reason: invalid class name */
    static /* synthetic */ class AnonymousClass14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f51258a = null;

        static {
            int[] r3 = new int[ScaleType.values().length];
            f51258a = r3;
            r3[ScaleType.f51269a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f51258a[ScaleType.f51270b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public interface AudioTrackUpdateListener {
        void p0();
    }

    private class MediaHandler extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IjkVideoView f51267a;

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            super.handleMessage(r3);
            if (r3.what != 1) goto L10;
            Surface r4 = (Surface) r3.obj;
            if (r4.isValid() == false) goto L9;
            IjkVideoView.u(this.f51267a).setSurface(r4);
            IjkVideoView.u(this.f51267a).setScreenOnWhilePlaying(true);
            IjkVideoView.z(this.f51267a).post(new AnonymousClass1(this));
            return;
        L9:
            return;
        }
    }

    public interface ReplayListener {
    }

    public static final enum ScaleType extends Enum<ScaleType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ScaleType f51269a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ScaleType f51270b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ ScaleType[] f51271c = null;

        static {
            f51269a = new ScaleType("SCALE_TO_FIT", 0);
            f51270b = new ScaleType("CROP", 1);
            f51271c = d();
        }

        private ScaleType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ScaleType[] d() {
            return new ScaleType[]{f51269a, f51270b};
        }

        public static ScaleType valueOf(String r3) {
            return (ScaleType) Enum.valueOf(ScaleType.class, r3);
        }

        public static ScaleType[] values() {
            return (ScaleType[]) f51271c.clone();
        }
    }

    static {
        U = new AnonymousClass1();
        V = TimeUnit.MINUTES.toMillis(10);
    }

    public IjkVideoView(Context r3) {
        super(r3);
        this.f51242n = null;
        this.f51244p = "";
        this.f51245q = 0;
        this.f51248t = 0;
        this.f51249u = 0;
        this.f51253y = null;
        this.K = new AnonymousClass4(this);
        this.L = new AnonymousClass5(this);
        this.M = new AnonymousClass6(this);
        this.N = new AnonymousClass7(this);
        this.O = new AnonymousClass8(this);
        this.P = new AnonymousClass9(this);
        this.Q = new AnonymousClass10(this);
        this.R = new AnonymousClass11(this);
        this.S = new AnonymousClass13(this);
        this.f51247s = new VideoSizeCalculator();
        M();
        this.f51242n = new CopyOnWriteArraySet();
        this.I = 1.0f;
        this.f51243o = AudioAttributes.DEFAULT;
    }

    static /* bridge */ /* synthetic */ VideoSizeCalculator A(IjkVideoView r3) {
        return r3.f51247s;
    }

    static /* bridge */ /* synthetic */ void B(IjkVideoView r3, boolean r4) {
        r3.E = r4;
    }

    static /* bridge */ /* synthetic */ void C(IjkVideoView r3, boolean r4) {
        r3.F = r4;
    }

    static /* bridge */ /* synthetic */ void D(IjkVideoView r3, boolean r4) {
        r3.G = r4;
    }

    static /* bridge */ /* synthetic */ void E(IjkVideoView r3, int r4) {
        r3.B = r4;
    }

    static /* bridge */ /* synthetic */ void F(IjkVideoView r3, int r4) {
        r3.f51248t = r4;
    }

    static /* bridge */ /* synthetic */ void G(IjkVideoView r3, int r4) {
        r3.f51249u = r4;
    }

    static /* bridge */ /* synthetic */ void H(IjkVideoView r3, int r4) {
        r3.L(r4);
    }

    static /* bridge */ /* synthetic */ void I(IjkVideoView r3) {
        r3.Q();
    }

    static /* bridge */ /* synthetic */ void J(IjkVideoView r3, boolean r4) {
        r3.S(r4);
    }

    private void K() {
        IjkMediaPlayer r3 = this.f51253y;
        r3.setOption(4, "mediacodec", 1);
        r3.setOption(4, "mediacodec-auto-rotate", 1);
        r3.setOption(4, "overlay-format", 842225234);
        r3.setOption(4, "framedrop", 60);
        r3.setOption(4, "max-fps", 0);
        r3.setOption(2, "skip_loop_filter", 48);
    }

    private void L(int r3) {
        if (getWindowToken() == null) goto L11;
        AlertDialog r4 = this.J;
        if (r4 != null) goto L7;
    L9:
        Log.d("Error ", "" + r3);
        U(r3);
        return;
    L7:
        if (r4.isShowing() == false) goto L9;
        Log.d("TextureVideoView", "Dismissing last error dialog for a new one");
        this.J.dismiss();
        goto L9
    }

    private void M() {
        this.f51247s.c(0, 0);
        this.T = new Handler();
        setSurfaceTextureListener(this.R);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f51248t = 0;
        this.f51249u = 0;
        setOnInfoListener(this.S);
    }

    private boolean N() {
        if (this.f51253y == null) goto L10;
        int r3 = this.f51248t;
        if (r3 == (-1)) goto L12;
        if (r3 != 0) goto L8;
        return false;
    L8:
        if (r3 == 1) goto L14;
        return true;
    L14:
        return false;
    L12:
        return false;
    L10:
        return false;
    }

    private boolean P() {
        if (this.f51250v != null) goto L5;
        return true;
    L5:
        if (this.f51252x == null) goto L11;
        return false;
    L11:
        return true;
    }

    private void Q() {
        if (this.f51253y != null) goto L6;
        this.f51253y = new IjkMediaPlayer();     // Catch: Throwable -> L30
    L6:
        if (P() == false) goto L9;
        setSurfaceTextureListener(this.R);
        return;
    L9:
        c0();
        IjkMediaPlayer r3 = this.f51253y;
        if (r3 == null) goto L12;
        r3.release();
    L12:
        this.f51253y = null;
        IjkMediaPlayer r4 = new IjkMediaPlayer();     // Catch: Throwable -> L15
        this.f51253y = r4;     // Catch: Throwable -> L15
        r4.setAudioStreamType(3);     // Catch: Throwable -> L15
        this.f51253y.setDataSource(getContext(), this.f51250v);     // Catch: Throwable -> L15
    L17:
        IjkMediaPlayer r5 = this.f51253y;
        if (r5 == null) goto L39;
        r5.setScreenOnWhilePlaying(true);
        this.f51253y.setSurface(new Surface(this.f51252x));
        this.T.post(new AnonymousClass3(this));
        this.f51253y.setOnPreparedListener(this.M);
        this.f51253y.setOnCompletionListener(this.N);
        this.f51253y.setOnBufferingUpdateListener(this.Q);
        this.f51253y.setOnSeekCompleteListener(this.L);
        this.f51253y.setOnErrorListener(this.P);
        this.f51253y.setOnInfoListener(this.O);
        VideoSizeCalculator r6 = this.f51247s;
        if (r6 == null) goto L22;
        r6.f51306c = 0;
        r6.f51305b = 0;
    L22:
        this.f51253y.setOnVideoSizeChangedListener(this.K);
        this.f51253y.prepareAsync();     // Catch: IllegalStateException -> L31
    L24:
        this.f51253y.setOption(4, "enable-accurate-seek", 1);
        this.f51253y.setOption(4, "opensles", 0);
        this.f51253y.setOption(4, "mediacodec-auto-rotate", 0);
        this.f51253y.setOption(4, "overlay-format", 842225234);
        setDecodeMode(this.f51245q);
        this.f51253y.setOption(4, "framedrop", 1);
        this.f51253y.setOption(4, "start-on-prepared", 0);
        this.f51253y.setOption(1, "http-detect-range-support", 0);
        this.f51253y.setOption(2, "skip_loop_filter", 48);
        this.f51248t = 1;
    L26:
        AudioTrackUpdateListener r7 = this.f51246r;
        if (r7 == null) goto L41;
        r7.p0();
        return;
    L41:
        return;
    L39:
        Toasty.error(getContext(), getContext().getString(R.string.error_in_playing_video)).show();     // Catch: Exception -> L32
    L15:
        th = move-exception;
        MyLogsKt.a(new Throwable("Lib IJK player issue ", th));
        goto L17
    }

    private void S(boolean r3) {
        IjkMediaPlayer r4 = this.f51253y;     // Catch: Exception -> L8
        if (r4 == null) goto L12;
        r4.release();     // Catch: Exception -> L8
        this.f51253y = null;     // Catch: Exception -> L8
        this.f51248t = 0;     // Catch: Exception -> L8
        if (r3 == false) goto L13;
        this.f51249u = 0;     // Catch: Exception -> L8
        return;
    L13:
        return;
    L12:
        return;
    L8:
        Log.d("Issue in release player", "player release issue for Fenster video view");
    }

    private void U(int r3) {
        IjkPlayerListener r4 = this.H;
        if (r4 == null) goto L6;
        r4.onPlayerError(r3, this.f51250v.getPath());
        return;
    }

    private void V() {
    }

    private void Z(Uri r3, Map r4, int r5) {
        Log.e("TextureVideoView", "start playing: " + r3);
        this.f51250v = r3;
        this.f51251w = r4;
        this.D = r5 * 1000;
        Q();
        requestLayout();
        invalidate();
    }

    private void c0() {
        Intent r3 = new Intent("com.android.music.musicservicecommand");     // Catch: Throwable -> L4
        r3.putExtra("command", CampaignEx.JSON_NATIVE_VIDEO_PAUSE);     // Catch: Throwable -> L4
        getContext().sendBroadcast(r3);     // Catch: Throwable -> L4
        return;
    }

    public static /* synthetic */ Unit r(IjkMediaPlayer r3) {
        r3.stop();     // Catch: IllegalStateException -> L6
    L10:
        r3.release();     // Catch: Exception -> L7
        return null;
    L12:
        return null;
    }

    static /* bridge */ /* synthetic */ int s(IjkVideoView r3) {
        return r3.f51248t;
    }

    private void setOnInfoListener(IMediaPlayer.OnInfoListener r3) {
        this.C = r3;
    }

    static /* bridge */ /* synthetic */ IjkPlayerListener t(IjkVideoView r3) {
        return r3.H;
    }

    static /* bridge */ /* synthetic */ IjkMediaPlayer u(IjkVideoView r3) {
        return r3.f51253y;
    }

    static /* bridge */ /* synthetic */ IMediaPlayer.OnInfoListener v(IjkVideoView r3) {
        return r3.C;
    }

    static /* bridge */ /* synthetic */ IMediaPlayer.OnPreparedListener w(IjkVideoView r3) {
        return r3.A;
    }

    static /* bridge */ /* synthetic */ int x(IjkVideoView r3) {
        return r3.D;
    }

    static /* bridge */ /* synthetic */ int y(IjkVideoView r3) {
        return r3.f51249u;
    }

    static /* bridge */ /* synthetic */ Handler z(IjkVideoView r3) {
        return r3.T;
    }

    public boolean O() {
        IjkMediaPlayer r3 = this.f51253y;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.isPlaying();
    }

    public void R() {
        if (N() == true) goto L5;
    L7:
        this.f51249u = 4;
        return;
    L5:
        if (this.f51253y.isPlaying() == false) goto L7;
        this.f51253y.pause();
        this.f51248t = 4;
        setKeepScreenOn(false);
        goto L7
    }

    public void T(int r4) {
        if (N() == false) goto L6;
        this.f51253y.seekTo(r4);
        this.D = 0;
        return;
    L6:
        this.D = r4;
    }

    public void W(AudioAttributes r3, boolean r4) {
    }

    public void X(Uri r3, int r4, int r5) {
        this.f51245q = r5;
        Z(r3, null, r4);
    }

    public void Y(Uri r3, int r4, int r5, AudioTrackUpdateListener r6) {
        this.f51245q = r5;
        this.f51246r = r6;
        Z(r3, null, r4);
    }

    public void a0() {
        if (N() == false) goto L5;
        this.f51253y.start();
        setKeepScreenOn(true);
        this.f51248t = 3;
    L5:
        this.f51249u = 3;
    }

    public void b0() {
        final IjkMediaPlayer r3 = this.f51253y;
        if (r3 == null) goto L6;
        this.f51253y = null;
        this.f51248t = 0;
        this.f51249u = 0;
        setKeepScreenOn(false);
        UtilsKt.w(new a(r3));
        return;
    }

    public AudioAttributes getAudioAttributes() {
        return this.f51243o;
    }

    public int getAudioSessionId() {
        if (this.f51254z != 0) goto L6;
        MediaPlayer r3 = new MediaPlayer();
        this.f51254z = r3.getAudioSessionId();
        r3.release();
    L6:
        return this.f51254z;
    }

    public int getBufferPercentage() {
        if (this.f51253y != null) goto L5;
        return 0;
    L5:
        return this.B;
    }

    public int getCurrentPosition() {
        if (N() == true) goto L5;
        return 0;
    L5:
        return (int) this.f51253y.getCurrentPosition();
    }

    public int getCurrentPositionInSeconds() {
        return getCurrentPosition() / 1000;
    }

    public String getCurrentStream() {
        return this.f51250v.toString();
    }

    public int getDuration() {
        if (N() == true) goto L5;
        return -1;
    L5:
        return (int) this.f51253y.getDuration();
    }

    public IjkMediaPlayer getIjkMediaPlayer() {
        return this.f51253y;
    }

    public float getVolume() {
        return this.I;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent r3) {
        super.onInitializeAccessibilityEvent(r3);
        r3.setClassName(IjkVideoView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r3) {
        super.onInitializeAccessibilityNodeInfo(r3);
        r3.setClassName(IjkVideoView.class.getName());
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r4, KeyEvent r5) {
        if (r4 != 4) goto L5;
    L17:
        boolean r3 = false;
    L19:
        if (N() == false) goto L46;
        if (r3 == false) goto L46;
        if (r4 == 79) goto L41;
        if (r4 == 85) goto L41;
        if (r4 != 126) goto L33;
        if (this.f51253y.isPlaying() == true) goto L31;
        a0();
    L31:
        return true;
    L33:
        if (r4 == 86) goto L37;
        if (r4 != 127) goto L46;
    L37:
        if (this.f51253y.isPlaying() == false) goto L39;
        R();
    L39:
        return true;
    L41:
        if (this.f51253y.isPlaying() == false) goto L43;
        R();
    L44:
        return true;
    L43:
        a0();
    L46:
        return super.onKeyDown(r4, r5);
    L5:
        if (r4 == 24) goto L17;
        if (r4 == 25) goto L17;
        if (r4 == 164) goto L17;
        if (r4 == 82) goto L17;
        if (r4 == 5) goto L17;
        if (r4 == 6) goto L17;
        r3 = true;
        goto L19
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        MeasureHelper r3 = this.f51346e;
        VideoSizeCalculator r6 = this.f51247s;
        r3.e(r6.f51305b, r6.f51306c);
        this.f51346e.a(r4, r5);
        setMeasuredDimension(this.f51346e.c(), this.f51346e.b());
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent r3) {
        return false;
    }

    @Override // com.malmstein.fenster.zoomable.ZoomableTextureView
    public void setAspectRatio(int r3) {
        MeasureHelper r4 = this.f51346e;
        if (r4 == null) goto L5;
        r4.d(r3);
    L5:
        requestLayout();
    }

    public void setAudioAttributes(AudioAttributes r3) {
        W(r3, false);
    }

    @OptIn(markerClass = {UnstableApi.class})
    public void setAuxEffectInfo(AuxEffectInfo r3) {
    }

    public void setDecodeMode(int r5) {
        IjkMediaPlayer r3 = this.f51253y;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r5 != 1) goto L7;
        K();
    L8:
        this.f51253y.setOnMediaCodecSelectListener(new AnonymousClass2(this));
        return;
    L7:
        r3.setOption(4, "framedrop", 1);
        this.f51253y.setOption(4, "mediacodec", 0);
        goto L8
    }

    public void setOnCompletionListener(IMediaPlayer.OnCompletionListener r3) {
    }

    public void setOnErrorListener(IMediaPlayer.OnErrorListener r3) {
    }

    public void setOnPreparedListener(IMediaPlayer.OnPreparedListener r3) {
        this.A = r3;
    }

    public void setPlayerListener(IjkPlayerListener r3) {
        this.H = r3;
    }

    public void setScaleType(ScaleType r3) {
        int r4 = AnonymousClass14.f51258a[r3.ordinal()];
    }

    public void setVolume(float r3) {
        float r4 = Util.constrainValue(r3, 0.0f, 1.0f);
        if (this.I == r4) goto L11;
        this.I = r4;
        V();
        Iterator r5 = this.f51242n.iterator();
    L7:
        if (r5.hasNext() == false) goto L17;
        AudioListener r6 = (AudioListener) r5.next();
        if (r6 == null) goto L7;
        r6.onVolumeChanged(r4);
        goto L7
    L17:
        return;
    }
}
