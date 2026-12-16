package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class CusPlayerView extends ComponentLinearLayout {
    public static final String TAG = "PlayerView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.video.b f52553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f52555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f52558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SurfaceHolder f52559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected float f52560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f52561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f52562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f52563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MediaEvents f52564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f52565m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AudioManager f52566n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AudioManager.OnAudioFocusChangeListener f52567o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f52568p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f52569q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f52570r;

    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CusPlayerView f52571a;

        a(CusPlayerView r3) {
            this.f52571a = r3;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int r3) {
            CusPlayerView.a(this.f52571a, r3);
        }
    }

    private class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CusPlayerView f52572a;

        private b(CusPlayerView r3) {
            this.f52572a = r3;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
            q0.c("PlayerView", "surfaceChanged");     // Catch: Exception -> L9
            if (CusPlayerView.a(this.f52572a) == null) goto L11;
            if (r3 == null) goto L11;
            if (CusPlayerView.b(this.f52572a) == r3) goto L11;
            CusPlayerView.a(this.f52572a, r3);     // Catch: Exception -> L9
            CusPlayerView.a(this.f52572a).a(r3);     // Catch: Exception -> L9
        L11:
            CusPlayerView.a(this.f52572a, false);     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            q0.b("PlayerView", e.getMessage());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder r3) {
            q0.c("PlayerView", "surfaceCreated");     // Catch: Exception -> L8
            if (CusPlayerView.a(this.f52572a) == null) goto L10;
            if (r3 == null) goto L15;
            CusPlayerView.a(this.f52572a, r3);     // Catch: Exception -> L8
            CusPlayerView.a(this.f52572a).a(r3);     // Catch: Exception -> L8
            return;
        L15:
            return;
        L10:
            return;
        L8:
            e = move-exception;
            q0.b("PlayerView", e.getMessage());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder r3) {
            q0.c("PlayerView", "surfaceDestroyed ");     // Catch: Exception -> L5
            CusPlayerView.a(this.f52572a, true);     // Catch: Exception -> L5
            CusPlayerView.b(this.f52572a, true);     // Catch: Exception -> L5
            CusPlayerView.a(this.f52572a).m();     // Catch: Exception -> L5
            this.f52572a.pauseOmsdk();     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            q0.b("PlayerView", e.getMessage());
        }

        /* synthetic */ b(CusPlayerView r3, a r4) {
            this(r3);
        }
    }

    public CusPlayerView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f52555c = false;
        this.f52556d = false;
        this.f52557e = false;
        this.f52558f = false;
        this.f52562j = 1;
        this.f52563k = false;
        this.f52565m = "";
        this.f52568p = false;
        this.f52569q = false;
        this.f52570r = true;
        b();
    }

    static /* synthetic */ void a(CusPlayerView r3, int r4) {
        r3.a(r4);
    }

    static /* synthetic */ SurfaceHolder b(CusPlayerView r3) {
        return r3.f52559g;
    }

    private void c() {
        this.f52566n = (AudioManager) getContext().getSystemService("audio");     // Catch: Exception -> L5
        this.f52567o = new a(this);     // Catch: Exception -> L5
        q0.c("PlayerView", "AudioManager initialized");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("PlayerView", "Failed to initialize AudioManager: " + e.getMessage());
    }

    private void d() {
        SurfaceView r3 = new SurfaceView(getContext().getApplicationContext());
        SurfaceHolder r4 = r3.getHolder();
        this.f52559g = r4;
        r4.setKeepScreenOn(true);
        this.f52559g.addCallback(new b(this, null));
        com.mbridge.msdk.config.dynamic.baseview.video.b r5 = new com.mbridge.msdk.config.dynamic.baseview.video.b();
        this.f52553a = r5;
        r5.a(getContext(), this.f52559g);
        addView(r3, -1, -1);
    }

    private boolean e() {
    L7:
        e = move-exception;
        q0.b("PlayerView", "Error requesting audio focus: " + e.getMessage());
        return false;
    L4:
        if (this.f52566n != null) goto L9;
        q0.b("PlayerView", "AudioManager is null, cannot request audio focus");     // Catch: Exception -> L7
        return false;
    L9:
        boolean r4 = true;
        if (this.f52569q == false) goto L12;
        q0.c("PlayerView", "Requesting audio focus with mix mode (AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)");     // Catch: Exception -> L7
        int r3 = 3;
    L14:
        if (this.f52566n.requestAudioFocus(this.f52567o, 3, r3) == 1) goto L17;
        r4 = false;
    L17:
        this.f52568p = r4;     // Catch: Exception -> L7
        return r4;
    L12:
        q0.c("PlayerView", "Requesting audio focus without mix mode (AUDIOFOCUS_GAIN)");     // Catch: Exception -> L7
        r3 = 1;
        goto L14
    }

    public void closeSound() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;
        if (r3 == null) goto L6;
        r3.j();
        return;
    }

    public void coverUnlockResume() {
    L12:
        th = move-exception;
        q0.b("PlayerView", th.getMessage());
        return;
    L4:
        if (this.f52553a == null) goto L19;
        q0.c("PlayerView", "coverUnlockResume========");     // Catch: Throwable -> L12
        if (this.f52553a.f() == true) goto L8;
    L14:
        playVideo(0);     // Catch: Throwable -> L12
        return;
    L8:
        if (this.f52558f == true) goto L14;
        start(true);     // Catch: Throwable -> L12
        return;
    }

    public int getCurPosition() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        long r4 = r3.c();     // Catch: Exception -> L6
    L10:
        return Math.toIntExact(r4);
    L8:
        r4 = 0;
    L6:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
        goto L8
    }

    public int getDuration() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.d();
    }

    public String getSelfTag() {
        return this.f52565m;
    }

    public MediaEvents getVideoEvents() {
        return this.f52564l;
    }

    public float getVolume() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        return r3.e();
    }

    public void initBufferIngParam(int r3) {
        com.mbridge.msdk.config.dynamic.baseview.video.b r4 = this.f52553a;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    public boolean initVFPData(String r3, String r4, com.mbridge.msdk.config.dynamic.baseview.video.a r5) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        q0.c("PlayerView", "playUrl==null");
        return false;
    L6:
        this.f52554b = r3;
        this.f52553a.a(r5);
        this.f52553a.c(this.f52554b);
        this.f52555c = true;
        return true;
    }

    public boolean isComplete() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        if (r3.g() == false) goto L11;
        return true;
    L11:
        return false;
    L9:
        th = move-exception;
        q0.b("PlayerView", th.getMessage(), th);
        return false;
    }

    public boolean isMixWithOtherAudio() {
        return this.f52569q;
    }

    public boolean isPlayIng() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Throwable -> L6
        if (r3 == null) goto L12;
        return r3.h();
    L12:
        return false;
    L6:
        th = move-exception;
        q0.b("PlayerView", th.getMessage());
        return false;
    }

    public boolean isPlayWithoutAudioFocus() {
        return this.f52570r;
    }

    public boolean isSilent() {
        return this.f52553a.i();
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        this.f52560h = r3.getRawX();
        this.f52561i = r3.getRawY();
        return super.onInterceptTouchEvent(r3);
    }

    public void onPause() {
        pause();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    public void onResume() {
    L15:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
        return;
    L4:
        if (this.f52553a != null) goto L6;
        return;
    L6:
        if (this.f52556d == false) goto L8;
        return;
    L8:
        if (isComplete() == false) goto L10;
        return;
    L10:
        if (this.f52557e == true) goto L25;
        q0.c("PlayerView", "onresume========");     // Catch: Exception -> L15
        if (this.f52553a.f() == false) goto L17;
        resumeStart();     // Catch: Exception -> L15
        return;
    L17:
        playVideo(0);     // Catch: Exception -> L15
        return;
    }

    public void openSound() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;
        if (r3 == null) goto L6;
        r3.t();
        return;
    }

    public void pause() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Exception -> L5
        if (r3 == null) goto L7;
        r3.m();     // Catch: Exception -> L5
    L7:
        pauseOmsdk();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    public void pauseOmsdk() {
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    L3:
        if (this.f52564l != null) goto L5;
        return;
    L5:
        if (this.f52563k == true) goto L15;
        q0.a("omsdk", "play view:  pause");     // Catch: Exception -> L8
        this.f52563k = true;     // Catch: Exception -> L8
        this.f52564l.pause();     // Catch: Exception -> L8
        return;
    }

    public boolean playVideo(int r6) {
    L7:
        th = move-exception;
        q0.b("PlayerView", th.getMessage(), th);
        return false;
    L4:
        if (this.f52553a != null) goto L10;
        q0.c("PlayerView", "player init error 播放失败");     // Catch: Throwable -> L7
        return false;
    L10:
        if (this.f52555c == true) goto L14;
        q0.c("PlayerView", "vfp init failed 播放失败");     // Catch: Throwable -> L7
        return false;
    L14:
        if (e() == true) goto L18;
        q0.d("PlayerView", "Audio focus request denied");     // Catch: Throwable -> L7
        if (this.f52570r == false) goto L19;
        q0.c("PlayerView", "Continuing playback without audio");     // Catch: Throwable -> L7
        this.f52553a.j();     // Catch: Throwable -> L7
    L19:
        this.f52553a.a(r6);     // Catch: Throwable -> L7
        this.f52558f = false;     // Catch: Throwable -> L7
        return true;
    L18:
        this.f52553a.t();     // Catch: Throwable -> L7
        goto L19
    }

    public void prepare() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.o();     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    public void release() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Throwable -> L6
        if (r3 == null) goto L9;
        r3.p();     // Catch: Throwable -> L6
    L9:
        if (this.f52564l == null) goto L11;
        this.f52564l = null;     // Catch: Throwable -> L6
    L11:
        a();     // Catch: Throwable -> L6
        if (this.f52559g == null) goto L19;
        q0.b("PlayerView", "mSurfaceHolder release");     // Catch: Throwable -> L6
        this.f52559g.getSurface().release();     // Catch: Throwable -> L6
        return;
    L19:
        return;
    L6:
        th = move-exception;
        q0.b("PlayerView", th.getMessage());
    }

    public void resumeOMSDK() {
        MediaEvents r3 = this.f52564l;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        this.f52563k = false;     // Catch: Exception -> L6
        r3.resume();     // Catch: Exception -> L6
        q0.a("omsdk", "play view:  resume");     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public void resumeStart() {
    L7:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
        return;
    L3:
        if (e() == true) goto L9;
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Exception -> L7
        if (r3 == null) goto L12;
        r3.j();     // Catch: Exception -> L7
    L12:
        start(true);     // Catch: Exception -> L7
        resumeOMSDK();     // Catch: Exception -> L7
        return;
    L9:
        com.mbridge.msdk.config.dynamic.baseview.video.b r4 = this.f52553a;     // Catch: Exception -> L7
        if (r4 == null) goto L12;
        r4.t();     // Catch: Exception -> L7
        goto L12
    }

    public void seekTo(int r3) {
        com.mbridge.msdk.config.dynamic.baseview.video.b r4 = this.f52553a;     // Catch: Exception -> L6
        if (r4 == null) goto L8;
        r4.a(r3);     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    public void seekToEndFrame() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;
        if (r3 == null) goto L6;
        r3.q();
        return;
    }

    public void setIsCovered(boolean r4) {
        this.f52557e = r4;     // Catch: Exception -> L5
        q0.b("PlayerView", "mIsCovered:" + r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    public void setMixWithOtherAudio(int r3) {
        boolean r4 = true;
        if (r3 == 1) goto L6;
        r4 = false;
    L6:
        this.f52569q = r4;
    }

    public void setPlayWithoutAudioFocus(boolean r3) {
        this.f52570r = r3;
        q0.c("PlayerView", "setPlayWithoutAudioFocus: " + r3);
    }

    public void setPlaybackParams(float r3) {
        com.mbridge.msdk.config.dynamic.baseview.video.b r4 = this.f52553a;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public void setRenderMap(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        this.f52565m = SameMD5.getMD5(r3);
    }

    public void setVideoEvents(MediaEvents r3) {
        this.f52564l = r3;
    }

    public void setVolume(float r3, float r4) {
        com.mbridge.msdk.config.dynamic.baseview.video.b r5 = this.f52553a;
        if (r5 == null) goto L6;
        r5.a(r3, r4);
        return;
    }

    public void start(boolean r3) {
    L8:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
        return;
    L3:
        if (this.f52553a == null) goto L21;
        if (r3 == true) goto L6;
    L11:
        com.mbridge.msdk.config.dynamic.baseview.video.b r4 = this.f52553a;     // Catch: Exception -> L8
        if (r4 != null) goto L14;
        return;
    L14:
        if (this.f52557e == true) goto L23;
        r4.n();     // Catch: Exception -> L8
        return;
    L23:
        return;
    L6:
        if (e() == true) goto L10;
        this.f52553a.j();     // Catch: Exception -> L8
        goto L11
    L10:
        this.f52553a.t();     // Catch: Exception -> L8
        goto L11
    }

    public void stop() {
        com.mbridge.msdk.config.dynamic.baseview.video.b r3 = this.f52553a;     // Catch: Exception -> L5
        if (r3 == null) goto L8;
        r3.s();     // Catch: Exception -> L5
    L8:
        if (this.f52564l == null) goto L15;
        this.f52564l = null;     // Catch: Exception -> L5
        return;
    L15:
        return;
    L5:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    static /* synthetic */ com.mbridge.msdk.config.dynamic.baseview.video.b a(CusPlayerView r3) {
        return r3.f52553a;
    }

    static /* synthetic */ boolean b(CusPlayerView r3, boolean r4) {
        r3.f52558f = r4;
        return r4;
    }

    static /* synthetic */ SurfaceHolder a(CusPlayerView r3, SurfaceHolder r4) {
        r3.f52559g = r4;
        return r4;
    }

    private void b() {
        d();     // Catch: Exception -> L4
        c();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("PlayerView", e.getMessage());
    }

    static /* synthetic */ boolean a(CusPlayerView r3, boolean r4) {
        r3.f52556d = r4;
        return r4;
    }

    private void a(int r4) {
        if (r4 != (-3)) goto L5;
        q0.c("PlayerView", "Audio focus lost transient can duck");     // Catch: Exception -> L17
        com.mbridge.msdk.config.dynamic.baseview.video.b r5 = this.f52553a;     // Catch: Exception -> L17
        if (r5 == null) goto L44;
        r5.a(0.3f, 0.3f);     // Catch: Exception -> L17
        return;
    L44:
        return;
    L5:
        if (r4 != (-2)) goto L7;
        q0.c("PlayerView", "Audio focus lost transient");     // Catch: Exception -> L17
        this.f52568p = false;     // Catch: Exception -> L17
        com.mbridge.msdk.config.dynamic.baseview.video.b r6 = this.f52553a;     // Catch: Exception -> L17
        if (r6 != null) goto L28;
        return;
    L28:
        if (r6.h() == false) goto L43;
        this.f52553a.m();     // Catch: Exception -> L17
        return;
    L43:
        return;
    L7:
        if (r4 != (-1)) goto L9;
        q0.c("PlayerView", "Audio focus lost");     // Catch: Exception -> L17
        this.f52568p = false;     // Catch: Exception -> L17
        com.mbridge.msdk.config.dynamic.baseview.video.b r7 = this.f52553a;     // Catch: Exception -> L17
        if (r7 != null) goto L22;
        return;
    L22:
        if (r7.h() == false) goto L41;
        this.f52553a.m();     // Catch: Exception -> L17
        return;
    L41:
        return;
    L9:
        if (r4 != 1) goto L45;
        q0.c("PlayerView", "Audio focus gained");     // Catch: Exception -> L17
        this.f52568p = true;     // Catch: Exception -> L17
        com.mbridge.msdk.config.dynamic.baseview.video.b r8 = this.f52553a;     // Catch: Exception -> L17
        if (r8 == null) goto L38;
        r8.a(1.0f, 1.0f);     // Catch: Exception -> L17
        if (this.f52553a.h() == true) goto L39;
        this.f52553a.n();     // Catch: Exception -> L17
        return;
    L39:
        return;
    L38:
        return;
    L45:
        return;
    L17:
        e = move-exception;
        q0.b("PlayerView", "Error handling audio focus change: " + e.getMessage());
    }

    public boolean playVideo() {
        return playVideo(0);
    }

    private void a() {
        AudioManager r3 = this.f52566n;     // Catch: Exception -> L9
        if (r3 != null) goto L6;
        return;
    L6:
        if (this.f52568p == false) goto L16;
        int r4 = r3.abandonAudioFocus(this.f52567o);     // Catch: Exception -> L9
        this.f52568p = false;     // Catch: Exception -> L9
        q0.c("PlayerView", "Audio focus abandoned, result: " + r4);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L9:
        e = move-exception;
        q0.b("PlayerView", "Error abandoning audio focus: " + e.getMessage());
    }
}
