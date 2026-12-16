package com.rareprob.core_pulgin.plugins.referral.widget;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001>J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0014\u0010(\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0014\u0010)\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010*\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010,\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u0014\u0010-\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0018\u00100\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00102R\u0014\u00105\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/widget/CustomShimmerView;", "Landroid/view/View;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "", "w", "f", "", "d", "(FF)V", "", CmcdData.STREAMING_FORMAT_HLS, "c", "(II)V", "Landroid/graphics/Bitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroid/graphics/Bitmap;", "lines", "a", "(I)I", "Landroid/animation/ValueAnimator;", "valueAnimator", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "oldw", "oldh", "onSizeChanged", "(IIII)V", "onDetachedFromWindow", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "I", "edgeColor", "F", "vSpacing", "hSpacing", "lineHeight", "e", "imageSize", "cornerRadius", "g", "Landroid/graphics/Bitmap;", "listItemPattern", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "shaderPaint", "", "j", "[I", "shaderColors", CampaignEx.JSON_KEY_AD_K, "Landroid/animation/ValueAnimator;", "animator", CmcdData.STREAM_TYPE_LIVE, "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomShimmerView extends View implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Companion f59286l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f59287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f59288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f59289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f59290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f59291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f59292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f59293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f59294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f59295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f59296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ValueAnimator f59297k;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/widget/CustomShimmerView$Companion;", "", "<init>", "()V", "", AbstractID3v1Tag.TAG, "Ljava/lang/String;", "", "V_SPACING_DP", "I", "H_SPACING_DP", "IMAGE_SIZE_DP", "LINE_HEIGHT_SP", "CORNER_RADIUS_DP", "ITEM_PATTERN_BG_COLOR", "CENTER_ALPHA", "EDGE_ALPHA", "SHADER_COLOR_R", "SHADER_COLOR_G", "SHADER_COLOR_B", "ANIMATION_DURATION", "LIST_ITEM_LINES", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f59286l = new Companion(null);
    }

    private final int a(int r3) {
        return (int) ((r3 * this.f59290d) + (this.f59289c * (r3 + 1)));
    }

    private final Bitmap b(int r11) {
        Bitmap r12 = Bitmap.createBitmap(r11, a(3), Bitmap.Config.ALPHA_8);
        Intrinsics.g(r12, "createBitmap(...)");
        Canvas r3 = new Canvas(r12);
        r3.drawColor(Color.argb(255, 0, 0, 0));
        Paint r4 = new Paint();
        r4.setAntiAlias(true);
        r4.setColor(Color.argb(0, 0, 0, 0));
        r4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        float r5 = this.f59288b;
        float r6 = this.f59289c;
        float r7 = this.f59291e;
        RectF r8 = new RectF(r5, r6, r5 + r7, r7 + r6);
        float r9 = this.f59292f;
        r3.drawRoundRect(r8, r9, r9, r4);
        float r10 = r8.right + this.f59289c;
        float r13 = r3.getWidth() - this.f59288b;
        double r14 = r13 - r10;
        float r15 = this.f59289c;
        r8.set(r10, r15, ((float) (0.5d * r14)) + r10, this.f59290d + r15);
        float r16 = this.f59292f;
        r3.drawRoundRect(r8, r16, r16, r4);
        float r17 = this.f59289c;
        r8.set(r13 - ((float) (r14 * 0.2d)), r17, r13, this.f59290d + r17);
        float r18 = this.f59292f;
        r3.drawRoundRect(r8, r18, r18, r4);
        int r19 = 2;
    L3:
        if (r19 <= 0) goto L5;
        float r20 = r8.bottom + this.f59289c;
        r8.set(r10, r20, r13, this.f59290d + r20);
        float r21 = this.f59292f;
        r3.drawRoundRect(r8, r21, r21, r4);
        r19 = r19 - 1;
        goto L3
    L5:
        return r12;
    }

    private final void c(int r6, int r7) {
        Bitmap r8 = Bitmap.createBitmap(r6, r7, Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r8);
        Bitmap r9 = b(r6);
        int r4 = 0;
    L3:
        r3.drawBitmap(r9, 0.0f, r4, this.f59294h);
        r4 = r4 + r9.getHeight();
        if (r4 < r3.getHeight()) goto L3;
        r3.drawColor(-1, PorterDuff.Mode.SRC_IN);
        this.f59293g = r8;
    }

    private final void d(float r9, float r10) {
        float r3 = r9 * r10;
        LinearGradient r4 = new LinearGradient(r3, 0.0f, r3 + r9, 0.0f, this.f59296j, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.f59295i.setShader(r4);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator r3) {
        Intrinsics.h(r3, "valueAnimator");
        if (isAttachedToWindow() == false) goto L6;
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Float");
        d(getWidth(), ((Float) r4).floatValue());
        invalidate();
        return;
    L6:
        this.f59297k.cancel();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap r3 = this.f59293g;
        if (r3 == null) goto L5;
        r3.recycle();
    L5:
        this.f59297k.cancel();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r5) {
        Intrinsics.h(r5, "canvas");
        r5.drawColor(this.f59287a);
        r5.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), 16.0f, 16.0f, this.f59295i);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        d(r3, -1.0f);
        if (r4 <= 0) goto L7;
        if (r3 <= 0) goto L8;
        c(r3, r4);
        return;
    L8:
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r3, int r4) {
        Intrinsics.h(r3, "changedView");
        super.onVisibilityChanged(r3, r4);
        if (r4 != 0) goto L5;
        this.f59297k.start();
        return;
    L5:
        if (r4 != 4) goto L7;
    L9:
        this.f59297k.cancel();
        return;
    L7:
        if (r4 == 8) goto L9;
    }
}
