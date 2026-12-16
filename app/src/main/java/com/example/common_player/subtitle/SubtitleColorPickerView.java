package com.example.common_player.subtitle;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001cR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u00100\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00102\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+R\u0014\u00104\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010+R*\u0010:\u001a\u00020)2\u0006\u00105\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010+\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010<\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010+R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0014\u0010J\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010ER\u0014\u0010L\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010ER\u0016\u0010N\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010+R\u0016\u0010Q\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR$\u0010V\u001a\u00020\b2\u0006\u00105\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lcom/example/common_player/subtitle/SubtitleColorPickerView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lkotlin/Function1;", "a", "Lkotlin/jvm/functions/Function1;", "getOnColorChanged", "()Lkotlin/jvm/functions/Function1;", "setOnColorChanged", "(Lkotlin/jvm/functions/Function1;)V", "onColorChanged", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[F", "hsv", "", "c", "F", "density", "d", "gap", "e", "hueHeight", "f", "corner", "g", "svThumbRadius", "value", "getSquareHeightDp", "()F", "setSquareHeightDp", "(F)V", "squareHeightDp", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "edge", "Landroid/graphics/RectF;", "j", "Landroid/graphics/RectF;", "svRect", CampaignEx.JSON_KEY_AD_K, "hueRect", "Landroid/graphics/Paint;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Paint;", "svPaint", CmcdData.OBJECT_TYPE_MANIFEST, "huePaint", "n", "thumbFill", "o", "thumbStroke", "p", "svShaderHue", CampaignEx.JSON_KEY_AD_Q, "I", "dragging", "getColor", "()I", "setColor", "(I)V", "color", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubtitleColorPickerView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Function1 f29837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f29838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f29839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f29840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f29841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f29842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f29843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f29844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f29845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f29846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f29847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f29848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Paint f29849m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Paint f29850n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f29851o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f29852p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f29853q;

    @JvmOverloads
    public SubtitleColorPickerView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.h(r4, "context");
        super(r4, r5);
        this.f29838b = new float[]{0.0f, 1.0f, 1.0f};
        float r6 = getResources().getDisplayMetrics().density;
        this.f29839c = r6;
        this.f29840d = 14 * r6;
        float r3 = 22 * r6;
        this.f29841e = r3;
        this.f29842f = 12 * r6;
        this.f29843g = 9 * r6;
        this.f29844h = 180.0f;
        this.f29845i = (r3 / 2) + (5 * r6);
        this.f29846j = new RectF();
        this.f29847k = new RectF();
        this.f29848l = new Paint(1);
        this.f29849m = new Paint(1);
        this.f29850n = new Paint(1);
        Paint r7 = new Paint(1);
        r7.setStyle(Paint.Style.STROKE);
        float r8 = 3;
        r7.setStrokeWidth(r8 * r6);
        r7.setColor(-1);
        r7.setShadowLayer(r8 * r6, 0.0f, 0.0f, 1711276032);
        this.f29851o = r7;
        this.f29852p = -1.0f;
        setLayerType(1, null);
    }

    public final int getColor() {
        return Color.HSVToColor(this.f29838b);
    }

    @Nullable
    public final Function1<Integer, Unit> getOnColorChanged() {
        return this.f29837a;
    }

    public final float getSquareHeightDp() {
        return this.f29844h;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r25) {
        Intrinsics.h(r25, "canvas");
        float r3 = this.f29852p;
        float r4 = this.f29838b[0];
        if (r3 == r4) goto L6;
        this.f29852p = r4;
        int r15 = Color.HSVToColor(new float[]{r4, 1.0f, 1.0f});
        RectF r5 = this.f29846j;
        float r10 = r5.left;
        float r12 = r5.right;
        Shader.TileMode r16 = Shader.TileMode.CLAMP;
        LinearGradient r9 = new LinearGradient(r10, 0.0f, r12, 0.0f, -1, r15, r16);
        RectF r6 = this.f29846j;
        this.f29848l.setShader(new ComposeShader(new LinearGradient(0.0f, r6.top, 0.0f, r6.bottom, -1, ViewCompat.MEASURED_STATE_MASK, r16), r9, PorterDuff.Mode.MULTIPLY));
    L6:
        RectF r7 = this.f29846j;
        float r8 = this.f29842f;
        r25.drawRoundRect(r7, r8, r8, this.f29848l);
        RectF r11 = this.f29847k;
        float r13 = this.f29841e;
        float r14 = 2;
        r25.drawRoundRect(r11, r13 / r14, r13 / r14, this.f29849m);
        RectF r17 = this.f29846j;
        float r18 = r17.left + (this.f29838b[1] * r17.width());
        RectF r19 = this.f29846j;
        float r110 = r19.top + ((1.0f - this.f29838b[2]) * r19.height());
        this.f29850n.setColor(getColor());
        r25.drawCircle(r18, r110, this.f29843g, this.f29850n);
        r25.drawCircle(r18, r110, this.f29843g, this.f29851o);
        RectF r20 = this.f29847k;
        float r21 = r20.left + ((this.f29838b[0] / 360.0f) * r20.width());
        this.f29850n.setColor(Color.HSVToColor(new float[]{this.f29838b[0], 1.0f, 1.0f}));
        r25.drawCircle(r21, this.f29847k.centerY(), this.f29841e / r14, this.f29850n);
        r25.drawCircle(r21, this.f29847k.centerY(), this.f29841e / r14, this.f29851o);
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        setMeasuredDimension(View.MeasureSpec.getSize(r4), View.resolveSize((int) ((((this.f29844h * this.f29839c) + this.f29840d) + this.f29841e) + (this.f29845i * 2)), r5));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r12, int r13, int r14, int r15) {
        RectF r16 = this.f29847k;
        float r17 = this.f29845i;
        float r18 = r13;
        float r3 = this.f29841e;
        float r4 = 2;
        float r19 = r12;
        r16.set(r17, (r18 - r17) - (r3 / r4), r19 - r17, (r18 - r17) + (r3 / r4));
        RectF r110 = this.f29846j;
        float r111 = this.f29845i;
        r110.set(r111, r111, r19 - r111, this.f29847k.top - this.f29840d);
        int[] r8 = new int[7];
        int r112 = 0;
    L3:
        if (r112 >= 7) goto L5;
        r8[r112] = Color.HSVToColor(new float[]{r112 * 60.0f, 1.0f, 1.0f});
        r112 = r112 + 1;
        goto L3
    L5:
        Paint r113 = this.f29849m;
        RectF r114 = this.f29847k;
        r113.setShader(new LinearGradient(r114.left, 0.0f, r114.right, 0.0f, r8, null, Shader.TileMode.CLAMP));
        this.f29852p = -1.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r9) {
        Intrinsics.h(r9, NotificationCompat.CATEGORY_EVENT);
        int r3 = r9.getActionMasked();
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L6;
    L8:
        this.f29853q = 0;
        ViewParent r10 = getParent();
        if (r10 == null) goto L11;
        r10.requestDisallowInterceptTouchEvent(false);
    L11:
        return true;
    L6:
        if (r3 == 3) goto L8;
    L19:
        int r4 = this.f29853q;
        if (r4 != 1) goto L22;
        float[] r5 = this.f29838b;
        float r6 = r9.getX();
        RectF r7 = this.f29846j;
        r5[1] = RangesKt.k((r6 - r7.left) / r7.width(), 0.0f, 1.0f);
        float[] r8 = this.f29838b;
        float r11 = r9.getY();
        RectF r12 = this.f29846j;
        r8[2] = 1.0f - RangesKt.k((r11 - r12.top) / r12.height(), 0.0f, 1.0f);
    L24:
        invalidate();
        Function1 r13 = this.f29837a;
        if (r13 == null) goto L27;
        r13.invoke(Integer.valueOf(getColor()));
    L27:
        return true;
    L22:
        if (r4 != 2) goto L24;
        float[] r14 = this.f29838b;
        float r15 = r9.getX();
        RectF r16 = this.f29847k;
        r14[0] = RangesKt.k((r15 - r16.left) / r16.width(), 0.0f, 1.0f) * 359.9f;
        goto L24
    L13:
        if (r9.getY() < (this.f29847k.top - (this.f29840d / 2))) goto L15;
        int r17 = 2;
    L16:
        this.f29853q = r17;
        ViewParent r18 = getParent();
        if (r18 == null) goto L19;
        r18.requestDisallowInterceptTouchEvent(true);
        goto L19
    L15:
        r17 = 1;
        goto L16
    }

    public final void setColor(int r3) {
        Color.colorToHSV(r3, this.f29838b);
        invalidate();
    }

    public final void setOnColorChanged(@Nullable Function1<? super Integer, Unit> r3) {
        this.f29837a = r3;
    }

    public final void setSquareHeightDp(float r3) {
        this.f29844h = r3;
        requestLayout();
    }
}
