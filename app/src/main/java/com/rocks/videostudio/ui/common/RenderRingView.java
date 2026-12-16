package com.rocks.videostudio.ui.common;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/rocks/videostudio/ui/common/RenderRingView;", "Landroid/view/View;", "", "p", "", "setProgress", "(I)V", "onDetachedFromWindow", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "value", "a", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "label", "Landroid/graphics/Paint;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Paint;", "track", "c", "arc", "d", "percent", "e", "small", "Landroid/graphics/RectF;", "f", "Landroid/graphics/RectF;", "oval", "", "g", "F", "shown", "Landroid/animation/ValueAnimator;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/animation/ValueAnimator;", "animator", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenderRingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f77368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f77369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f77370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f77371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f77372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f77373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f77374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ValueAnimator f77375h;

    public static /* synthetic */ void a(RenderRingView r3, ValueAnimator r4) {
        b(r3, r4);
    }

    private static final void b(RenderRingView r3, ValueAnimator r4) {
        Intrinsics.h(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        r3.f77374g = ((Float) r5).floatValue();
        r3.invalidate();
    }

    @NotNull
    public final String getLabel() {
        return this.f77368a;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        ValueAnimator r3 = this.f77375h;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r9) {
        Intrinsics.h(r9, "canvas");
        float r3 = (Math.min(getWidth(), getHeight()) / 2.0f) - this.f77370c.getStrokeWidth();
        float r6 = getWidth() / 2.0f;
        float r7 = getHeight() / 2.0f;
        this.f77373f.set(r6 - r3, r7 - r3, r6 + r3, r3 + r7);
        r9.drawArc(this.f77373f, 0.0f, 360.0f, false, this.f77369b);
        r9.drawArc(this.f77373f, -90.0f, (this.f77374g * 360.0f) / 100.0f, false, this.f77370c);
        r9.drawText(((int) this.f77374g) + "%", r6, (this.f77371d.getTextSize() * 0.2f) + r7, this.f77371d);
        if (this.f77368a.length() <= 0) goto L6;
        r9.drawText(this.f77368a, r6, (r7 + (this.f77371d.getTextSize() * 0.2f)) + (this.f77372e.getTextSize() * 1.6f), this.f77372e);
        return;
    }

    public final void setLabel(@NotNull String r3) {
        Intrinsics.h(r3, "value");
        this.f77368a = r3;
        invalidate();
    }

    public final void setProgress(int r4) {
        float r5 = RangesKt.l(r4, 0, 100);
        if (r5 >= this.f77374g) goto L5;
        this.f77374g = r5;
    L5:
        ValueAnimator r3 = this.f77375h;
        if (r3 == null) goto L8;
        r3.cancel();
    L8:
        ValueAnimator r6 = ValueAnimator.ofFloat(new float[]{this.f77374g, r5});
        r6.setDuration(300);
        r6.setInterpolator(new DecelerateInterpolator());
        r6.addUpdateListener(new c(this));
        r6.start();
        this.f77375h = r6;
    }
}
