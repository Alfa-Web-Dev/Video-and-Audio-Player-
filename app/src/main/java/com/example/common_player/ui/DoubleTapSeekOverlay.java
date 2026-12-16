package com.example.common_player.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q.a;
import q.b;
import q.c;
import q.d;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 [2\u00020\u0001:\u0001\\B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010)\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010$R\u0014\u00101\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u00104\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00107\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00103R\u0014\u00108\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00103R\u0014\u0010:\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103R\u0014\u0010<\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010@R\u0016\u0010B\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00103R\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0016\u0010E\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010>R\u0016\u0010F\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00103R\u0016\u0010H\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00103R\u001c\u0010L\u001a\n J*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010KR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0011\u0010Z\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b=\u0010Y¨\u0006]"}, d2 = {"Lcom/example/common_player/ui/DoubleTapSeekOverlay;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "p", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", TypedValues.AttributesType.S_TARGET, "j", "(F)V", "order", "r", "(I)F", "t", "o", "(F)F", "", ToolBar.FORWARD, "seconds", "n", "(ZI)V", "onDetachedFromWindow", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "arcPaint", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "trianglePaint", "c", "textPaint", "Landroid/graphics/Path;", "d", "Landroid/graphics/Path;", "trianglePath", "e", "ripplePaint", "f", "arcClip", "g", "F", "density", CmcdData.STREAMING_FORMAT_HLS, "arcWidthFraction", "triangleWidth", "triangleHeight", CampaignEx.JSON_KEY_AD_K, "triangleGap", CmcdData.STREAM_TYPE_LIVE, "textTopGap", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "", "Ljava/lang/String;", "label", "overlayAlpha", "cyclePhase", CampaignEx.JSON_KEY_AD_Q, "hidePending", "rippleProgress", CmcdData.STREAMING_FORMAT_SS, "arcScale", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "Landroid/animation/ValueAnimator;", "cycleAnimator", "u", "fadeAnimator", "v", "rippleAnimator", "Ljava/lang/Runnable;", "w", "Ljava/lang/Runnable;", "hideRunnable", "Landroid/view/animation/DecelerateInterpolator;", "x", "Landroid/view/animation/DecelerateInterpolator;", "easeOut", "()Z", "isShowing", "y", "Companion", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class DoubleTapSeekOverlay extends View {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Companion f30224y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f30225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f30226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f30227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f30228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f30229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f30230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f30231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f30232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f30233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f30234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f30235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f30236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f30238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f30239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f30240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f30242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f30243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ValueAnimator f30244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ValueAnimator f30245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f30246v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f30247w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecelerateInterpolator f30248x;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/example/common_player/ui/DoubleTapSeekOverlay$Companion;", "", "<init>", "()V", "CYCLE_DURATION_MS", "", "FADE_IN_DURATION_MS", "FADE_OUT_DURATION_MS", "RIPPLE_DURATION_MS", "HOLD_DURATION_MS", "ARC_ALPHA", "", "RIPPLE_ALPHA", "DIM_ALPHA", "", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f30224y = new Companion(null);
    }

    @JvmOverloads
    public DoubleTapSeekOverlay(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.h(r8, "context");
        int r4 = 0;
        this(r8, r9, r4, 4, null);
    }

    public static /* synthetic */ void a(DoubleTapSeekOverlay r3, ValueAnimator r4) {
        q(r3, r4);
    }

    public static /* synthetic */ void b(DoubleTapSeekOverlay r3) {
        l(r3);
    }

    public static /* synthetic */ void c(DoubleTapSeekOverlay r3, float r4, float r5, float r6, ValueAnimator r7) {
        k(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ void d(DoubleTapSeekOverlay r3, ValueAnimator r4) {
        h(r3, r4);
    }

    public static final /* synthetic */ ValueAnimator e(DoubleTapSeekOverlay r3) {
        return r3.f30244t;
    }

    public static final /* synthetic */ boolean f(DoubleTapSeekOverlay r3) {
        return r3.f30241q;
    }

    public static final /* synthetic */ void g(DoubleTapSeekOverlay r3, boolean r4) {
        r3.f30241q = r4;
    }

    private static final void h(DoubleTapSeekOverlay r3, ValueAnimator r4) {
        Intrinsics.h(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        r3.f30240p = ((Float) r5).floatValue();
        r3.invalidate();
    }

    private final void i() {
        if (getVisibility() == 0) goto L5;
        return;
    L5:
        this.f30241q = true;
        j(0.0f);
    }

    private final void j(final float r6) {
        ValueAnimator r3 = this.f30245u;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        final float r4 = this.f30239o;
        final float r5 = this.f30243s;
        ValueAnimator r7 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        if (r6 <= r4) goto L8;
        long r8 = 180;
    L9:
        r7.setDuration(r8);
        r7.setInterpolator(this.f30248x);
        r7.addUpdateListener(new d(this, r4, r6, r5));
        r7.addListener(new DoubleTapSeekOverlay$fadeTo$1$2(r6, this));
        r7.start();
        this.f30245u = r7;
        return;
    L8:
        r8 = 260;
        goto L9
    }

    private static final void k(DoubleTapSeekOverlay r3, float r4, float r5, float r6, ValueAnimator r7) {
        Intrinsics.h(r7, "it");
        Object r8 = r7.getAnimatedValue();
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Float");
        float r9 = ((Float) r8).floatValue();
        r3.f30239o = ((r5 - r4) * r9) + r4;
        if (r5 <= r4) goto L5;
        r3.f30243s = r6 + ((1.0f - r6) * r9);
    L5:
        r3.invalidate();
    }

    private static final void l(DoubleTapSeekOverlay r3) {
        r3.i();
    }

    private final float o(float r3) {
        return (r3 * r3) * (3.0f - (r3 * 2.0f));
    }

    private final void p() {
        ValueAnimator r3 = this.f30246v;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        ValueAnimator r4 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r4.setDuration(420);
        r4.setInterpolator(this.f30248x);
        r4.addUpdateListener(new c(this));
        r4.start();
        this.f30246v = r4;
    }

    private static final void q(DoubleTapSeekOverlay r3, ValueAnimator r4) {
        Intrinsics.h(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        r3.f30242r = ((Float) r5).floatValue();
        r3.invalidate();
    }

    private final float r(int r7) {
        float r3 = this.f30240p;
        if (r3 < 0.78f) goto L7;
        return ((1.0f - o((r3 - 0.78f) / 0.22000003f)) * 0.7f) + 0.3f;
    L7:
        return (o(RangesKt.k((r3 - ((r7 * 0.26f) * 0.85f)) / 0.26f, 0.0f, 1.0f)) * 0.7f) + 0.3f;
    }

    public final boolean m() {
        if (getVisibility() == 0) goto L5;
        return false;
    L5:
        if (this.f30241q == true) goto L10;
        return true;
    L10:
        return false;
    }

    public final void n(boolean r4, int r5) {
        if (this.f30237m == r4) goto L5;
        boolean r3 = true;
    L6:
        this.f30237m = r4;
        if (r4 == false) goto L9;
        String r6 = "+";
    L10:
        this.f30238n = r6 + r5 + CmcdData.STREAMING_FORMAT_SS;
        removeCallbacks(this.f30247w);
        this.f30241q = false;
        if (getVisibility() != 0) goto L17;
        if (r3 == true) goto L17;
        if (this.f30239o >= 1.0f) goto L22;
        j(1.0f);
    L22:
        p();
        postDelayed(this.f30247w, 650);
        invalidate();
        return;
    L17:
        setVisibility(0);
        this.f30243s = 0.92f;
        j(1.0f);
        if (this.f30244t.isStarted() == true) goto L20;
        this.f30244t.start();
        goto L22
    L20:
        if (r3 == false) goto L22;
        this.f30244t.setCurrentPlayTime(0);
        goto L22
    L9:
        r6 = "-";
        goto L10
    L5:
        r3 = false;
        goto L6
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f30247w);
        this.f30244t.cancel();
        ValueAnimator r3 = this.f30245u;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        ValueAnimator r4 = this.f30246v;
        if (r4 == null) goto L9;
        r4.cancel();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r11) {
        Intrinsics.h(r11, "canvas");
        super.onDraw(r11);
        if (this.f30239o <= 0.0f) goto L43;
        float r3 = getWidth();
        float r4 = getHeight();
        if (r3 > 0.0f) goto L8;
        return;
    L8:
        if (r4 <= 0.0f) goto L44;
        float r5 = (this.f30232h * r3) * this.f30243s;
        float r6 = Math.max(1.1f * r4, r5);
        if (this.f30237m == false) goto L13;
        float r7 = (r3 - r5) + r6;
    L14:
        this.f30225a.setAlpha((int) (51 * this.f30239o));
        float r8 = r4 / 2.0f;
        r11.drawCircle(r7, r8, r6, this.f30225a);
        if (this.f30242r >= 1.0f) goto L22;
        this.f30230f.reset();
        this.f30230f.addCircle(r7, r8, r6, Path.Direction.CW);
        if (this.f30237m == false) goto L19;
        float r9 = r3 - (r5 / 2.0f);
    L20:
        float r10 = this.f30242r;
        this.f30229e.setAlpha((int) ((64 * (1.0f - r10)) * this.f30239o));
        int r12 = r11.save();
        r11.clipPath(this.f30230f);
        r11.drawCircle(r9, r8, (0.35f * r5) + ((1.4f * r5) * r10), this.f30229e);
        r11.restoreToCount(r12);
        goto L22
    L19:
        r9 = r5 / 2.0f;
    L22:
        if (this.f30237m == false) goto L24;
        float r13 = r3 - (r5 / 2.0f);
    L25:
        float r14 = r8 - (this.f30236l / 2.0f);
        float r15 = r13 - (((3 * this.f30233i) + (2 * this.f30235k)) / 2.0f);
        int r16 = 0;
    L27:
        if (r16 >= 3) goto L37;
        if (this.f30237m == false) goto L31;
        int r17 = r16;
    L32:
        this.f30226b.setAlpha((int) ((255 * r(r17)) * this.f30239o));
        this.f30228d.reset();
        if (this.f30237m == false) goto L35;
        this.f30228d.moveTo(r15, r14 - (this.f30234j / 2.0f));
        this.f30228d.lineTo(this.f30233i + r15, r14);
        this.f30228d.lineTo(r15, (this.f30234j / 2.0f) + r14);
    L36:
        this.f30228d.close();
        r11.drawPath(this.f30228d, this.f30226b);
        r15 = r15 + (this.f30233i + this.f30235k);
        r16 = r16 + 1;
        goto L27
    L35:
        this.f30228d.moveTo(this.f30233i + r15, r14 - (this.f30234j / 2.0f));
        this.f30228d.lineTo(r15, r14);
        this.f30228d.lineTo(this.f30233i + r15, (this.f30234j / 2.0f) + r14);
        goto L36
    L31:
        r17 = 2 - r16;
        goto L32
    L37:
        this.f30227c.setAlpha((int) (255 * this.f30239o));
        r11.drawText(this.f30238n, r13, ((r14 + (this.f30234j / 2.0f)) + this.f30236l) + (this.f30227c.getTextSize() * 0.8f), this.f30227c);
        return;
    L24:
        r13 = r5 / 2.0f;
        goto L25
    L13:
        r7 = r5 - r6;
        goto L14
    L44:
        return;
    }

    public /* synthetic */ DoubleTapSeekOverlay(Context r3, AttributeSet r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r4, r5);
    }

    public DoubleTapSeekOverlay(Context r4, AttributeSet r5, int r6) {
        Intrinsics.h(r4, "context");
        super(r4, r5, r6);
        Paint r7 = new Paint(1);
        r7.setColor(-1);
        Paint.Style r3 = Paint.Style.FILL;
        r7.setStyle(r3);
        this.f30225a = r7;
        Paint r8 = new Paint(1);
        r8.setColor(-1);
        r8.setStyle(r3);
        this.f30226b = r8;
        Paint r9 = new Paint(1);
        r9.setColor(-1);
        r9.setTextAlign(Paint.Align.CENTER);
        r9.setTextSize(getResources().getDisplayMetrics().scaledDensity * 13.0f);
        this.f30227c = r9;
        this.f30228d = new Path();
        Paint r10 = new Paint(1);
        r10.setColor(-1);
        r10.setStyle(r3);
        this.f30229e = r10;
        this.f30230f = new Path();
        float r11 = getResources().getDisplayMetrics().density;
        this.f30231g = r11;
        this.f30232h = 0.34f;
        this.f30233i = 8.0f * r11;
        this.f30234j = 14.0f * r11;
        this.f30235k = 2.0f * r11;
        this.f30236l = r11 * 10.0f;
        this.f30237m = true;
        this.f30238n = "";
        this.f30242r = 1.0f;
        this.f30243s = 1.0f;
        ValueAnimator r12 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r12.setDuration(750);
        r12.setRepeatCount(-1);
        r12.setInterpolator(new LinearInterpolator());
        r12.addUpdateListener(new a(this));
        this.f30244t = r12;
        this.f30247w = new b(this);
        this.f30248x = new DecelerateInterpolator(1.6f);
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        setLayerType(2, null);
    }
}
