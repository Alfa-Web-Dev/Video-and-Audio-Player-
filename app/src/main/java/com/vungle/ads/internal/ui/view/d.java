package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import com.vungle.ads.nativead.NativeVideoListener;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends FrameLayout implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f81368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewTreeObserver.OnScrollChangedListener f81369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f81370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f81371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextureView f81372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Surface f81373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaPlayer f81374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f81375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AtomicBoolean f81376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AtomicBoolean f81377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f81378k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f81379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f81380m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f81381n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f81382o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f81383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f81384q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f81385r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f81386s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.vungle.ads.nativead.b f81387t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f81388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f81389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Handler f81390w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f81391x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Function0 f81392y;

    public /* synthetic */ d(Context r3) {
        this(r3, null);
    }

    public static final void a(d r3) {
        Intrinsics.h(r3, "this$0");
        r3.c();
    }

    public static final void b(d r3) {
        Intrinsics.h(r3, "this$0");
        r3.c();
    }

    @VisibleForTesting
    public static /* synthetic */ void getMediaPlayerFactory$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSurface$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getTexture$vungle_ads_release$annotations() {
    }

    public final void c() {
        if (this.f81368a == true) goto L6;
        return;
    L6:
        if (e() == false) goto L36;
        if (this.f81378k == false) goto L36;
        if (this.f81379l == true) goto L36;
        if (this.f81376i.get() == false) goto L33;
        Surface r3 = this.f81373f;
        if (r3 == null) goto L33;
        if (r3.isValid() != true) goto L33;
        MediaPlayer r4 = this.f81374g;
        if (r4 == null) goto L23;
        if (r4.isPlaying() != true) goto L23;
        return;
    L23:
        if (this.f81384q == true) goto L43;
        boolean r5 = v.f81488a;
        StringBuilder r6 = com.iab.omid.library.vungle.internal.l.a("auto-resume: visibility OK, start() at pos=");
        MediaPlayer r7 = this.f81374g;
        if (r7 == null) goto L27;
        Integer r8 = Integer.valueOf(r7.getCurrentPosition());
    L28:
        r6.append(r8);
        r6.append(" ms");
        u.a("NativeAd-Video", r6.toString());
        MediaPlayer r9 = this.f81374g;
        if (r9 == null) goto L31;
        r9.start();
    L31:
        f();
        return;
    L27:
        r8 = null;
        goto L28
    L43:
        return;
    L33:
        k();
        return;
    L36:
        if (this.f81376i.get() == false) goto L44;
        MediaPlayer r10 = this.f81374g;
        if (r10 != null) goto L40;
        return;
    L40:
        if (r10.isPlaying() != true) goto L46;
        boolean r11 = v.f81488a;
        u.a("NativeAd-Video", "auto-pause: visibility NOT enough");
        g();
        return;
    L46:
        return;
    }

    public final void d() {
        if (this.f81374g == null) goto L5;
        return;
    L5:
        MediaPlayer r3 = (MediaPlayer) this.f81392y.invoke();
        r3.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        r3.setOnPreparedListener(new p2.a(this));
        r3.setOnVideoSizeChangedListener(new p2.b(this));
        r3.setOnCompletionListener(new p2.c(this));
        r3.setOnErrorListener(new p2.d(this));
        this.f81374g = r3;
    }

    public final boolean e() {
        if (isShown() == true) goto L5;
        return false;
    L5:
        Rect r3 = new Rect();
        if (getGlobalVisibleRect(r3) == true) goto L8;
        return false;
    L8:
        long r4 = ((long) r3.height()) * ((long) r3.width());
        long r5 = ((long) getHeight()) * ((long) getWidth());
        if (r5 > 0) goto L12;
        return false;
    L12:
        if ((r4 / r5) < this.f81371d) goto L15;
        return true;
    L15:
        return false;
    }

    public final void f() {
        this.f81390w.removeCallbacks(this.f81391x);
        this.f81390w.post(this.f81391x);
        com.vungle.ads.nativead.b r3 = this.f81387t;
        if (r3 == null) goto L8;
        NativeVideoListener r4 = ((m) r3).getNativeVideoListener();
        if (r4 == null) goto L9;
        r4.onVideoPlay();
        return;
    L9:
        return;
    }

    public final void g() {
        MediaPlayer r3 = this.f81374g;
        if (r3 != null) goto L5;
    L13:
        boolean r4 = v.f81488a;
        u.a("NativeAd-Video", "pauseInternal(): no-op (not playing or no player)");
    L28:
        Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L17
        if (r3 == null) goto L19;
        int r6 = r3.getCurrentPosition();     // Catch: Throwable -> L17
    L20:
        Object r7 = Result.b(Integer.valueOf(r6));     // Catch: Throwable -> L17
    L23:
        Integer r8 = Integer.valueOf(this.f81380m);
        if (Result.h(r7) == false) goto L26;
        r7 = r8;
    L26:
        this.f81380m = ((Number) r7).intValue();
        return;
    L19:
        r6 = this.f81380m;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        Result.Companion r9 = Result.f86128b;
        r7 = Result.b(ResultKt.a(th));
        goto L23
    L5:
        if (this.f81376i.get() == false) goto L13;
        if (r3.isPlaying() == false) goto L13;
        boolean r10 = v.f81488a;
        StringBuilder r11 = com.iab.omid.library.vungle.internal.l.a("pauseInternal(): pos=");
        r11.append(r3.getCurrentPosition());
        r11.append(" ms");
        u.a("NativeAd-Video", r11.toString());
        r3.pause();
        this.f81390w.removeCallbacks(this.f81391x);
        b();
        com.vungle.ads.nativead.b r12 = this.f81387t;
        if (r12 == null) goto L28;
        NativeVideoListener r13 = ((m) r12).getNativeVideoListener();
        if (r13 == null) goto L28;
        r13.onVideoPause();
        goto L28
    }

    public final int getCurrentPositionMs() {
        if (this.f81376i.get() == false) goto L19;
        Result.Companion r3 = Result.f86128b;     // Catch: Throwable -> L7
        MediaPlayer r4 = this.f81374g;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        int r5 = r4.getCurrentPosition();     // Catch: Throwable -> L7
    L10:
        Object r6 = Result.b(Integer.valueOf(r5));     // Catch: Throwable -> L7
    L13:
        Integer r7 = Integer.valueOf(this.f81380m);
        if (Result.h(r6) == false) goto L17;
        r6 = r7;
    L17:
        return RangesKt.e(((Number) r6).intValue(), 0);
    L9:
        r5 = this.f81380m;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Result.Companion r8 = Result.f86128b;
        r6 = Result.b(ResultKt.a(th));
        goto L13
    L19:
        return RangesKt.e(this.f81380m, 0);
    }

    public final int getDurationMs() {
        return this.f81381n;
    }

    @NotNull
    public final Function0<MediaPlayer> getMediaPlayerFactory$vungle_ads_release() {
        return this.f81392y;
    }

    @Nullable
    public final Surface getSurface$vungle_ads_release() {
        return this.f81373f;
    }

    @NotNull
    public final TextureView getTexture$vungle_ads_release() {
        return this.f81372e;
    }

    public final void h() {
        this.f81379l = true;
        g();
    }

    public final void i() {
        this.f81378k = true;
        this.f81379l = false;
        this.f81384q = false;
        boolean r3 = v.f81488a;
        StringBuilder r4 = com.iab.omid.library.vungle.internal.l.a("play(): prepared=");
        r4.append(this.f81376i);
        r4.append(", surfaceValid=");
        Surface r5 = this.f81373f;
        Integer r6 = null;
        if (r5 == null) goto L5;
        Boolean r7 = Boolean.valueOf(r5.isValid());
    L6:
        r4.append(r7);
        r4.append(", visible=");
        r4.append(e());
        u.a("NativeAd-Video", r4.toString());
        if (this.f81376i.get() == false) goto L27;
        Surface r8 = this.f81373f;
        if (r8 == null) goto L27;
        if (r8.isValid() != true) goto L27;
        if (e() == false) goto L27;
        MediaPlayer r9 = this.f81374g;
        if (r9 != null) goto L17;
    L19:
        StringBuilder r10 = com.iab.omid.library.vungle.internal.l.a("play(): pos=");
        MediaPlayer r11 = this.f81374g;
        if (r11 == null) goto L22;
        r6 = Integer.valueOf(r11.getCurrentPosition());
    L22:
        r10.append(r6);
        r10.append(" ms");
        u.a("NativeAd-Video", r10.toString());
        MediaPlayer r12 = this.f81374g;
        if (r12 == null) goto L25;
        r12.start();
    L25:
        f();
        return;
    L17:
        if (r9.isPlaying() != true) goto L19;
        return;
    L27:
        k();
        return;
    L5:
        r7 = null;
        goto L6
    }

    public final void j() {
        if (this.f81378k == true) goto L5;
        return;
    L5:
        if (this.f81379l == true) goto L7;
        return;
    L7:
        if (this.f81384q == true) goto L12;
        i();
        return;
    }

    public final void k() {
        Result.Companion r3 = Result.f86128b;     // Catch: Throwable -> L13
        Uri r4 = this.f81375h;     // Catch: Throwable -> L13
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.f81376i.get() == false) goto L8;
        return;
    L8:
        if (this.f81377j.get() == true) goto L45;
        d();     // Catch: Throwable -> L13
        this.f81377j.set(true);     // Catch: Throwable -> L13
        this.f81376i.set(false);     // Catch: Throwable -> L13
        MediaPlayer r5 = this.f81374g;     // Catch: Throwable -> L13
        if (r5 == null) goto L15;
        r5.reset();     // Catch: Throwable -> L13
    L15:
        MediaPlayer r6 = this.f81374g;     // Catch: Throwable -> L13
        if (r6 == null) goto L19;
        r6.setLooping(this.f81383p);     // Catch: Throwable -> L13
    L19:
        MediaPlayer r7 = this.f81374g;     // Catch: Throwable -> L13
        if (r7 == null) goto L22;
        r7.setSurface(this.f81373f);     // Catch: Throwable -> L13
    L22:
        MediaPlayer r8 = this.f81374g;     // Catch: Throwable -> L13
        if (r8 == null) goto L25;
        r8.setDataSource(getContext(), r4);     // Catch: Throwable -> L13
    L25:
        boolean r9 = v.f81488a;     // Catch: Throwable -> L13
        StringBuilder r10 = new StringBuilder();     // Catch: Throwable -> L13
        r10.append("prepareAsync(): uri=");     // Catch: Throwable -> L13
        r10.append(r4);     // Catch: Throwable -> L13
        r10.append(", surfaceValid=");     // Catch: Throwable -> L13
        Surface r11 = this.f81373f;     // Catch: Throwable -> L13
        Unit r12 = null;
        if (r11 == null) goto L28;
        Boolean r13 = Boolean.valueOf(r11.isValid());     // Catch: Throwable -> L13
    L29:
        r10.append(r13);     // Catch: Throwable -> L13
        u.a("NativeAd-Video", r10.toString());     // Catch: Throwable -> L13
        MediaPlayer r14 = this.f81374g;     // Catch: Throwable -> L13
        if (r14 == null) goto L32;
        r14.prepareAsync();     // Catch: Throwable -> L13
        r12 = Unit.f86163a;     // Catch: Throwable -> L13
    L32:
        Object r15 = Result.b(r12);     // Catch: Throwable -> L13
    L35:
        Throwable r16 = Result.f(r15);
        if (r16 == null) goto L46;
        String r17 = String.valueOf(r16.getLocalizedMessage());
        com.vungle.ads.nativead.b r18 = this.f81387t;
        if (r18 == null) goto L47;
        ((m) r18).a(r17, -1);
        return;
    L47:
        return;
    L46:
        return;
    L28:
        r13 = null;
        goto L29
    L45:
        return;
    L13:
        th = move-exception;
        Result.Companion r19 = Result.f86128b;
        r15 = Result.b(ResultKt.a(th));
        goto L35
    }

    public final void l() {
        boolean r3 = v.f81488a;
        u.a("NativeAd-Video", "release()");
        StringBuilder r4 = new StringBuilder();
        r4.append("pause() at pos=");
        MediaPlayer r5 = this.f81374g;
        if (r5 == null) goto L5;
        Integer r6 = Integer.valueOf(r5.getCurrentPosition());
    L6:
        r4.append(r6);
        r4.append(" ms");
        u.a("NativeAd-Video", r4.toString());
        this.f81379l = true;
        this.f81378k = false;
        g();
        this.f81390w.removeCallbacks(this.f81391x);
        Result.Companion r7 = Result.f86128b;     // Catch: Throwable -> L10
        MediaPlayer r8 = this.f81374g;     // Catch: Throwable -> L10
        if (r8 == null) goto L12;
        r8.setSurface(null);     // Catch: Throwable -> L10
        Unit r9 = Unit.f86163a;     // Catch: Throwable -> L10
    L13:
        Object r10 = Result.b(r9);     // Catch: Throwable -> L10
    L16:
        Throwable r11 = Result.f(r10);
        if (r11 == null) goto L48;
        boolean r12 = v.f81488a;
        u.a("NativeAd-Video", "Failed to clear Surface", r11);
    L48:
        MediaPlayer r13 = this.f81374g;     // Catch: Throwable -> L22
        if (r13 == null) goto L24;
        r13.stop();     // Catch: Throwable -> L22
        Unit r14 = Unit.f86163a;     // Catch: Throwable -> L22
    L25:
        Object r15 = Result.b(r14);     // Catch: Throwable -> L22
    L28:
        Throwable r16 = Result.f(r15);
        if (r16 == null) goto L52;
        boolean r17 = v.f81488a;
        u.a("NativeAd-Video", "Failed to stop MediaPlayer", r16);
    L52:
        MediaPlayer r18 = this.f81374g;     // Catch: Throwable -> L34
        if (r18 == null) goto L36;
        r18.release();     // Catch: Throwable -> L34
        Unit r19 = Unit.f86163a;     // Catch: Throwable -> L34
    L37:
        Object r20 = Result.b(r19);     // Catch: Throwable -> L34
    L40:
        Throwable r21 = Result.f(r20);
        if (r21 == null) goto L43;
        boolean r22 = v.f81488a;
        u.a("NativeAd-Video", "Failed to release MediaPlayer", r21);
    L43:
        this.f81374g = null;
        Surface r23 = this.f81373f;
        if (r23 == null) goto L46;
        r23.release();
    L46:
        this.f81373f = null;
        this.f81376i.set(false);
        this.f81377j.set(false);
        return;
    L36:
        r19 = null;
    L34:
        th = move-exception;
        Result.Companion r24 = Result.f86128b;
        r20 = Result.b(ResultKt.a(th));
        goto L40
    L24:
        r14 = null;
    L22:
        th = move-exception;
        Result.Companion r25 = Result.f86128b;
        r15 = Result.b(ResultKt.a(th));
        goto L28
    L12:
        r9 = null;
    L10:
        th = move-exception;
        Result.Companion r26 = Result.f86128b;
        r10 = Result.b(ResultKt.a(th));
        goto L16
    L5:
        r6 = null;
        goto L6
    }

    public final void m() {
        boolean r3 = v.f81488a;
        u.a("NativeAd-Video", "setAutoVisibility enabled=true threshold=0.01");
        this.f81368a = true;
        this.f81371d = RangesKt.k(0.01f, 0.0f, 1.0f);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean r3 = v.f81488a;
        u.a("NativeAd-Video", "onAttachedToWindow()");
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.f81369b);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f81370c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean r3 = v.f81488a;
        u.a("NativeAd-Video", "onDetachedFromWindow()");
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.f81369b);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f81370c);
        g();
        Surface r4 = this.f81373f;
        if (r4 == null) goto L5;
        r4.release();
    L5:
        this.f81373f = null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r4, int r5, int r6) {
        Intrinsics.h(r4, "st");
        Surface r3 = this.f81373f;
        if (r3 == null) goto L5;
        r3.release();
    L5:
        Surface r7 = new Surface(r4);
        this.f81373f = r7;
        Result.Companion r8 = Result.f86128b;     // Catch: Throwable -> L9
        MediaPlayer r9 = this.f81374g;     // Catch: Throwable -> L9
        if (r9 == null) goto L11;
        r9.setSurface(r7);     // Catch: Throwable -> L9
        Unit r10 = Unit.f86163a;     // Catch: Throwable -> L9
    L12:
        Object r11 = Result.b(r10);     // Catch: Throwable -> L9
    L15:
        Throwable r12 = Result.f(r11);
        if (r12 == null) goto L18;
        boolean r13 = v.f81488a;
        u.a("NativeAd-Video", "Failed to set surface", r12);
    L18:
        boolean r14 = Result.i(r11);
        boolean r15 = v.f81488a;
        u.a("NativeAd-Video", "onSurfaceTextureAvailable(): " + r5 + " x " + r6 + ", prepared=" + this.f81376i + ", wantPlay=" + this.f81378k + ", surfaceRet=" + r14);
        if (r14 == true) goto L21;
    L42:
        k();
    L43:
        a();
        return;
    L21:
        if (this.f81376i.get() == false) goto L42;
        if (this.f81378k == false) goto L42;
        StringBuilder r16 = com.iab.omid.library.vungle.internal.l.a("onSurfaceTextureAvailable and videoCompleted=");
        r16.append(this.f81384q);
        u.a("NativeAd-Video", r16.toString());
        if (this.f81384q == true) goto L30;
        MediaPlayer r17 = this.f81374g;
        if (r17 == null) goto L29;
        r17.start();
    L29:
        f();
        goto L43
    L30:
        this.f81380m = RangesKt.e(this.f81381n, 0);
        StringBuilder r18 = com.iab.omid.library.vungle.internal.l.a("seekTo ");
        r18.append(this.f81380m);
        u.a("NativeAd-Video", r18.toString());
        if (this.f81376i.get() == false) goto L36;
        MediaPlayer r19 = this.f81374g;
        if (r19 == null) goto L35;
        r19.seekTo(this.f81380m);
    L35:
        b();
    L36:
        MediaPlayer r20 = this.f81374g;
        if (r20 == null) goto L39;
        r20.start();
    L39:
        MediaPlayer r21 = this.f81374g;
        if (r21 == null) goto L43;
        r21.pause();
        goto L43
    L11:
        r10 = null;
    L9:
        th = move-exception;
        Result.Companion r22 = Result.f86128b;
        r11 = Result.b(ResultKt.a(th));
        goto L15
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r4) {
        Intrinsics.h(r4, "st");
        boolean r5 = v.f81488a;
        u.a("NativeAd-Video", "onSurfaceTextureDestroyed()");
        g();
        Result.Companion r3 = Result.f86128b;     // Catch: Throwable -> L6
        MediaPlayer r6 = this.f81374g;     // Catch: Throwable -> L6
        if (r6 == null) goto L8;
        r6.setSurface(null);     // Catch: Throwable -> L6
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L6
    L9:
        Object r8 = Result.b(r7);     // Catch: Throwable -> L6
    L12:
        Throwable r9 = Result.f(r8);
        if (r9 == null) goto L15;
        boolean r10 = v.f81488a;
        u.a("NativeAd-Video", "Failed to clear surface", r9);
    L15:
        Surface r11 = this.f81373f;
        if (r11 == null) goto L18;
        r11.release();
    L18:
        this.f81373f = null;
        this.f81390w.removeCallbacks(this.f81391x);
        b();
        return true;
    L8:
        r7 = null;
    L6:
        th = move-exception;
        Result.Companion r12 = Result.f86128b;
        r8 = Result.b(ResultKt.a(th));
        goto L12
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
        Intrinsics.h(r3, "st");
        boolean r6 = v.f81488a;
        u.a("NativeAd-Video", "onSurfaceTextureSizeChanged() width=" + r4 + " height=" + r5);
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r3) {
        Intrinsics.h(r3, "st");
    }

    public final void setLooping(boolean r3) {
        boolean r4 = v.f81488a;
        StringBuilder r5 = com.iab.omid.library.vungle.internal.l.a("setLooping to ");
        r5.append(this.f81383p);
        u.a("NativeAd-Video", r5.toString());
        this.f81383p = r3;
        MediaPlayer r6 = this.f81374g;
        if (r6 != null) goto L5;
        return;
    L5:
        r6.setLooping(r3);
    }

    public final void setMediaPlayerFactory$vungle_ads_release(@NotNull Function0<? extends MediaPlayer> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f81392y = r3;
    }

    public final void setMuted(boolean r4) {
        boolean r3 = v.f81488a;
        u.a("NativeAd-Video", "setMuted to " + r4);
        this.f81382o = r4;
        if (r4 == false) goto L5;
        float r5 = 0.0f;
    L6:
        MediaPlayer r6 = this.f81374g;
        if (r6 == null) goto L9;
        r6.setVolume(r5, r5);
    L9:
        com.vungle.ads.nativead.b r7 = this.f81387t;
        if (r7 == null) goto L21;
        m r8 = (m) r7;
        if (r4 == false) goto L17;
        o1.a(r8.getInternal(), "video.mute");
        r8.getInternal().a(9, null);
        NativeVideoListener r9 = r8.getNativeVideoListener();
        if (r9 == null) goto L22;
        r9.onVideoMute();
        return;
    L22:
        return;
    L17:
        o1.a(r8.getInternal(), "video.unmute");
        r8.getInternal().a(10, null);
        NativeVideoListener r10 = r8.getNativeVideoListener();
        if (r10 == null) goto L23;
        r10.onVideoUnmute();
        return;
    L23:
        return;
    L21:
        return;
    L5:
        r5 = 1.0f;
        goto L6
    }

    public final void setSource(@NotNull Uri r3) {
        Intrinsics.h(r3, "uri");
        this.f81375h = r3;
        this.f81376i.set(false);
        this.f81377j.set(false);
        this.f81385r = 0;
        this.f81386s = 0;
        k();
    }

    public final void setSurface$vungle_ads_release(@Nullable Surface r3) {
        this.f81373f = r3;
    }

    public final void setTexture$vungle_ads_release(@NotNull TextureView r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f81372e = r3;
    }

    public final void setVideoLifecycleCallback(@NotNull com.vungle.ads.nativead.b r3) {
        Intrinsics.h(r3, "lifecycleCallback");
        this.f81387t = r3;
    }

    public final void setVideoTransformCallback$vungle_ads_release(@Nullable b r3) {
        this.f81388u = r3;
    }

    public d(Context r3, AttributeSet r4) {
        Intrinsics.h(r3, "context");
        super(r3, r4);
        this.f81369b = new p2.e(this);
        this.f81370c = new p2.f(this);
        this.f81371d = 0.01f;
        TextureView r5 = new TextureView(r3);
        r5.setSurfaceTextureListener(this);
        this.f81372e = r5;
        this.f81376i = new AtomicBoolean(false);
        this.f81377j = new AtomicBoolean(false);
        this.f81389v = -1;
        this.f81390w = new Handler(Looper.getMainLooper());
        this.f81391x = new a(this);
        this.f81392y = c.f81367a;
        setClickable(false);
        setFocusable(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.f81372e, new FrameLayout.LayoutParams(-1, -1));
    }

    public static final void a(d r3, MediaPlayer r4) {
        Intrinsics.h(r3, "this$0");
        com.vungle.ads.nativead.b r5 = r3.f81387t;
        if (r5 == null) goto L5;
        ((m) r5).b();
    L5:
        r3.f81381n = r4.getDuration();
        r3.f81377j.set(false);
        r3.f81376i.set(true);
        int r6 = r3.f81380m;
        if (r6 <= 0) goto L9;
        r4.seekTo(r6);
    L9:
        if (r3.f81382o == false) goto L11;
        float r7 = 0.0f;
    L12:
        MediaPlayer r8 = r3.f81374g;
        if (r8 == null) goto L15;
        r8.setVolume(r7, r7);
    L15:
        boolean r9 = v.f81488a;
        StringBuilder r10 = com.iab.omid.library.vungle.internal.l.a("onPrepared(): duration=");
        r10.append(r3.f81381n);
        r10.append(" ms lastPos=");
        r10.append(r3.f81380m);
        r10.append(" wantPlay=");
        r10.append(r3.f81378k);
        u.a("NativeAd-Video", r10.toString());
        if (r3.f81378k == false) goto L23;
        Surface r11 = r3.f81373f;
        if (r11 != null) goto L20;
        return;
    L20:
        if (r11.isValid() != true) goto L25;
        u.a("NativeAd-Video", "start video on prepared.");
        r4.start();
        r3.f();
        return;
    L25:
        return;
    L23:
        return;
    L11:
        r7 = 1.0f;
        goto L12
    }

    public static final void b(d r3, MediaPlayer r4) {
        Intrinsics.h(r3, "this$0");
        boolean r5 = v.f81488a;
        u.a("NativeAd-Video", "onCompletion()");
        r3.f81380m = r3.f81381n;
        r3.f81384q = true;
        r3.f81390w.removeCallbacks(r3.f81391x);
        r3.b();
        r3.f81389v = 100;
        com.vungle.ads.nativead.b r6 = r3.f81387t;
        if (r6 == null) goto L5;
        ((m) r6).a(100);
    L5:
        com.vungle.ads.nativead.b r7 = r3.f81387t;
        if (r7 == null) goto L11;
        m r8 = (m) r7;
        o1.a(r8.getInternal(), "video.close");
        o1.a(r8.getInternal(), 3);
        NativeVideoListener r9 = r8.getNativeVideoListener();
        if (r9 == null) goto L12;
        r9.onVideoEnd();
        return;
    L12:
        return;
    }

    public static final boolean b(d r3, MediaPlayer r4, int r5, int r6) {
        Intrinsics.h(r3, "this$0");
        boolean r7 = v.f81488a;
        u.c("NativeAd-Video", "onError(): what=" + r5 + ", extra=" + r6);
        r3.f81377j.set(false);
        r3.f81376i.set(false);
        String r8 = String.valueOf(r6);
        com.vungle.ads.nativead.b r9 = r3.f81387t;
        if (r9 == null) goto L7;
        ((m) r9).a(r8, r5);
        return true;
    L7:
        return true;
    }

    public static final void a(d r3, MediaPlayer r4, int r5, int r6) {
        Intrinsics.h(r3, "this$0");
        if (r5 <= 0) goto L10;
        if (r6 <= 0) goto L11;
        r3.f81385r = r5;
        r3.f81386s = r6;
        SurfaceTexture r7 = r3.f81372e.getSurfaceTexture();
        if (r7 == null) goto L8;
        r7.setDefaultBufferSize(r5, r6);
    L8:
        r3.a();
        return;
    L11:
        return;
    }

    public final void b() {
        int r3 = this.f81381n;
        if (r3 > 0) goto L5;
        return;
    L5:
        if (this.f81376i.get() == false) goto L13;
        int r4 = RangesKt.l((int) ((((long) getCurrentPositionMs()) * ((long) 100)) / ((long) r3)), 0, 100);
        if (r4 == this.f81389v) goto L14;
        this.f81389v = r4;
        com.vungle.ads.nativead.b r5 = this.f81387t;
        if (r5 == null) goto L15;
        ((m) r5).a(r4);
        return;
    L15:
        return;
    L14:
        return;
    }

    public final void a() {
        if (this.f81385r > 0) goto L5;
        return;
    L5:
        if (this.f81386s <= 0) goto L22;
        int r3 = this.f81372e.getWidth();
        int r4 = this.f81372e.getHeight();
        if (r3 == 0) goto L20;
        if (r4 == 0) goto L23;
        float r5 = r3;
        float r6 = r4;
        float r7 = r5 / r6;
        float r8 = this.f81385r / this.f81386s;
        Matrix r9 = new Matrix();
        if (r7 <= r8) goto L14;
        float r10 = r6 / this.f81386s;
    L15:
        r9.setScale((this.f81385r * r10) / r5, (this.f81386s * r10) / r6, r5 / 2.0f, r6 / 2.0f);
        this.f81372e.setTransform(r9);
        this.f81372e.invalidate();
        float r11 = (r5 - (this.f81385r * r10)) / 2.0f;
        float r12 = (r6 - (this.f81386s * r10)) / 2.0f;
        b r13 = this.f81388u;
        if (r13 == null) goto L21;
        r13.a(this.f81372e.getX() + r11, this.f81372e.getY() + r12);
        return;
    L21:
        return;
    L14:
        r10 = r5 / this.f81385r;
        goto L15
    L23:
        return;
    L20:
        return;
    }
}
