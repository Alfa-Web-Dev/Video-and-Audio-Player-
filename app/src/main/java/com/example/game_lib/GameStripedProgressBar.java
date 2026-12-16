package com.example.game_lib;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 N2\u00020\u0001:\u0001OB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00103R*\u0010<\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010?\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00103R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010M\u001a\n K*\u0004\u0018\u00010G0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010I¨\u0006P"}, d2 = {"Lcom/example/game_lib/GameStripedProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "", "animated", "", "c", "(IZ)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "trackPaint", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fillPaint", "stripePaint", "Landroid/graphics/RectF;", "d", "Landroid/graphics/RectF;", "rect", "Landroid/graphics/Path;", "e", "Landroid/graphics/Path;", "clip", "f", "stripe", "", "g", "F", "stripeWidth", "stripeGap", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "getProgress", "()I", "setProgress", "(I)V", "progress", "j", "Z", "isIndeterminate", "()Z", "setIndeterminate", "(Z)V", CampaignEx.JSON_KEY_AD_K, "shownProgress", CmcdData.STREAM_TYPE_LIVE, "stripeOffset", "Landroid/animation/ValueAnimator;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/animation/ValueAnimator;", "progressAnimator", "kotlin.jvm.PlatformType", "n", "stripeAnimator", "o", "Companion", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class GameStripedProgressBar extends View {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Companion f31075o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f31076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f31077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f31078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f31079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f31080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f31081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f31082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f31083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f31084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f31085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f31086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f31087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f31088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ValueAnimator f31089n;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/example/game_lib/GameStripedProgressBar$Companion;", "", "<init>", "()V", "MAX", "", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f31075o = new Companion(null);
    }

    @JvmOverloads
    public GameStripedProgressBar(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.h(r3, "context");
        super(r3, r4);
        Paint r5 = new Paint(1);
        r5.setColor(Color.parseColor("#E9E1FF"));
        this.f31076a = r5;
        this.f31077b = new Paint(1);
        Paint r6 = new Paint(1);
        r6.setColor(Color.parseColor("#26FFFFFF"));
        this.f31078c = r6;
        this.f31079d = new RectF();
        this.f31080e = new Path();
        this.f31081f = new Path();
        float r7 = getResources().getDisplayMetrics().density * 12.0f;
        this.f31082g = r7;
        this.f31083h = 2 * r7;
        ValueAnimator r8 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r8.setDuration(900);
        r8.setRepeatCount(-1);
        r8.setInterpolator(new LinearInterpolator());
        r8.addUpdateListener(new t2(this));
        this.f31089n = r8;
    }

    public static /* synthetic */ void a(GameStripedProgressBar r3, ValueAnimator r4) {
        e(r3, r4);
    }

    public static /* synthetic */ void b(GameStripedProgressBar r3, ValueAnimator r4) {
        d(r3, r4);
    }

    private static final void d(GameStripedProgressBar r3, ValueAnimator r4) {
        Intrinsics.h(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        r3.f31086k = ((Float) r5).floatValue();
        r3.invalidate();
    }

    private static final void e(GameStripedProgressBar r3, ValueAnimator r4) {
        Intrinsics.h(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        r3.f31087l = ((Float) r5).floatValue() * r3.f31083h;
        r3.invalidate();
    }

    public final void c(int r3, boolean r4) {
        int r5 = RangesKt.l(r3, 0, 100);
        ValueAnimator r6 = this.f31088m;
        if (r6 == null) goto L5;
        r6.cancel();
    L5:
        if (r4 == true) goto L8;
        setProgress(r5);
        return;
    L8:
        ValueAnimator r7 = ValueAnimator.ofFloat(new float[]{this.f31086k, r5});
        r7.setDuration(300);
        r7.setInterpolator(new DecelerateInterpolator());
        r7.addUpdateListener(new u2(this));
        r7.start();
        this.f31088m = r7;
    }

    public final int getProgress() {
        return this.f31084i;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f31089n.start();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.f31089n.cancel();
        ValueAnimator r3 = this.f31088m;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        Intrinsics.h(r7, "canvas");
        super.onDraw(r7);
        float r3 = getWidth();
        float r4 = getHeight();
        float r5 = r4 / 2;
        this.f31079d.set(0.0f, 0.0f, r3, r4);
        r7.drawRoundRect(this.f31079d, r5, r5, this.f31076a);
        if (this.f31085j == false) goto L5;
        float r6 = 1.0f;
    L6:
        float r8 = r3 * r6;
        if (r8 > 0.0f) goto L9;
        return;
    L9:
        this.f31079d.set(0.0f, 0.0f, RangesKt.d(r8, r4), r4);
        r7.drawRoundRect(this.f31079d, r5, r5, this.f31077b);
        this.f31080e.reset();
        this.f31080e.addRoundRect(this.f31079d, r5, r5, Path.Direction.CW);
        r7.save();
        r7.clipPath(this.f31080e);
        float r9 = (-r4) - this.f31083h;
        float r10 = this.f31087l;
    L10:
        r9 = r9 + r10;
        if (r9 >= this.f31079d.right) goto L13;
        this.f31081f.reset();
        this.f31081f.moveTo(r9, r4);
        float r11 = r9 + r4;
        this.f31081f.lineTo(r11, 0.0f);
        this.f31081f.lineTo(r11 + this.f31082g, 0.0f);
        this.f31081f.lineTo(this.f31082g + r9, r4);
        this.f31081f.close();
        r7.drawPath(this.f31081f, this.f31078c);
        r10 = this.f31083h;
        goto L10
    L13:
        r7.restore();
        return;
    L5:
        r6 = this.f31086k / 100;
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r9, int r10, int r11, int r12) {
        super.onSizeChanged(r9, r10, r11, r12);
        this.f31077b.setShader(new LinearGradient(0.0f, 0.0f, r9, 0.0f, Color.parseColor("#7C4DFF"), Color.parseColor("#B998FF"), Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r3, int r4) {
        Intrinsics.h(r3, "changedView");
        super.onVisibilityChanged(r3, r4);
        if (isShown() == true) goto L5;
        this.f31089n.cancel();
        return;
    L5:
        if (isAttachedToWindow() == true) goto L7;
        return;
    L7:
        if (this.f31089n.isStarted() == true) goto L13;
        this.f31089n.start();
        return;
    }

    public final void setIndeterminate(boolean r3) {
        this.f31085j = r3;
        invalidate();
    }

    public final void setProgress(int r3) {
        int r4 = RangesKt.l(r3, 0, 100);
        this.f31084i = r4;
        this.f31086k = r4;
        invalidate();
    }
}
