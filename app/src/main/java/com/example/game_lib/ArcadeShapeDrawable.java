package com.example.game_lib;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0002H\u0017¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010?\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;R\u0014\u0010B\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010A¨\u0006E"}, d2 = {"Lcom/example/game_lib/ArcadeShapeDrawable;", "Landroid/graphics/drawable/Drawable;", "", "topColor", "bottomColor", "strokeColor", "", "strokeWidthDp", "skewDp", "radiusDp", "shadowColor", "shadowDyDp", "<init>", "(IILjava/lang/Integer;FFFLjava/lang/Integer;F)V", "Landroid/graphics/Path;", "path", CmcdData.STREAM_TYPE_LIVE, "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "(Landroid/graphics/Path;FFFF)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "I", "c", "Ljava/lang/Integer;", "d", "e", "F", "density", "f", "strokeWidth", "g", "skew", CmcdData.STREAMING_FORMAT_HLS, "shadowDy", "Landroid/graphics/CornerPathEffect;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/CornerPathEffect;", "corners", "Landroid/graphics/Paint;", "j", "Landroid/graphics/Paint;", "fillPaint", CampaignEx.JSON_KEY_AD_K, "shadowPaint", "strokePaint", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Path;", "shape", "n", "shadow", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ArcadeShapeDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f30550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f30551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f30552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f30553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f30554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f30555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CornerPathEffect f30556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f30557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f30558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f30559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Path f30560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Path f30561n;

    public /* synthetic */ ArcadeShapeDrawable(int r4, int r5, Integer r6, float r7, float r8, float r9, Integer r10, float r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 2) == 0) goto L6;
        r5 = r4;
    L6:
        if ((r12 & 4) == 0) goto L9;
        r6 = null;
    L9:
        if ((r12 & 8) == 0) goto L12;
        r7 = 0.0f;
    L12:
        if ((r12 & 16) == 0) goto L15;
        r8 = 10.0f;
    L15:
        if ((r12 & 32) == 0) goto L18;
        r9 = 10.0f;
    L18:
        if ((r12 & 64) == 0) goto L21;
        r10 = null;
    L21:
        if ((r12 & 128) == 0) goto L24;
        float r14 = 0.0f;
    L23:
        Integer r15 = r10;
        float r16 = r9;
        float r17 = r8;
        float r18 = r7;
        this(r4, r5, r6, r18, r17, r16, r15, r14);
        return;
    L24:
        r14 = r11;
        goto L23
    }

    private final void a(Path r3, float r4, float r5, float r6, float r7) {
        r3.reset();
        r3.moveTo(this.f30554g + r4, r5);
        r3.lineTo(r6, r5);
        r3.lineTo(r6 - this.f30554g, r7);
        r3.lineTo(r4, r7);
        r3.close();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        Intrinsics.h(r3, "canvas");
        Integer r4 = this.f30551d;
        if (r4 == null) goto L5;
        int r5 = r4.intValue();
        this.f30558k.setColor(r5);
        r3.drawPath(this.f30561n, this.f30558k);
    L5:
        r3.drawPath(this.f30560m, this.f30557j);
        Integer r6 = this.f30550c;
        if (r6 == null) goto L9;
        int r7 = r6.intValue();
        this.f30559l.setColor(r7);
        r3.drawPath(this.f30560m, this.f30559l);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r15) {
        Intrinsics.h(r15, "bounds");
        super.onBoundsChange(r15);
        float r3 = this.f30553f / 2;
        float r4 = r15.left + r3;
        float r5 = r15.right - r3;
        float r8 = r15.top + r3;
        float r6 = (r15.bottom - this.f30555h) - r3;
        a(this.f30560m, r4, r8, r5, r6);
        Path r7 = this.f30561n;
        float r9 = this.f30555h;
        a(r7, r4, r8 + r9, r5, r9 + r6);
        this.f30557j.setShader(new LinearGradient(0.0f, r8, 0.0f, r6, this.f30548a, this.f30549b, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.f30557j.setAlpha(r3);
        this.f30559l.setAlpha(r3);
        this.f30558k.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.f30557j.setColorFilter(r3);
    }

    public ArcadeShapeDrawable(int r3, int r4, Integer r5, float r6, float r7, float r8, Integer r9, float r10) {
        this.f30548a = r3;
        this.f30549b = r4;
        this.f30550c = r5;
        this.f30551d = r9;
        float r11 = Resources.getSystem().getDisplayMetrics().density;
        this.f30552e = r11;
        float r12 = r6 * r11;
        this.f30553f = r12;
        this.f30554g = r7 * r11;
        this.f30555h = r10 * r11;
        CornerPathEffect r13 = new CornerPathEffect(r8 * r11);
        this.f30556i = r13;
        Paint r14 = new Paint(1);
        r14.setPathEffect(r13);
        this.f30557j = r14;
        Paint r15 = new Paint(1);
        r15.setPathEffect(r13);
        this.f30558k = r15;
        Paint r16 = new Paint(1);
        r16.setStyle(Paint.Style.STROKE);
        r16.setPathEffect(r13);
        r16.setStrokeWidth(r12);
        this.f30559l = r16;
        this.f30560m = new Path();
        this.f30561n = new Path();
    }
}
