package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.cast.zzek;
import com.google.android.gms.internal.cast.zzel;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
class OuterHighlightDrawable extends Drawable {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final Rect zzd;
    private final Rect zze;
    private final Paint zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    public OuterHighlightDrawable(Context r7) {
        this.zzd = new Rect();
        this.zze = new Rect();
        Paint r3 = new Paint();
        this.zzf = r3;
        this.zzh = 1.0f;
        this.zzk = 0.0f;
        this.zzl = 0.0f;
        this.zzm = IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE;
        if (PlatformVersion.isAtLeastLollipop() == false) goto L5;
        TypedValue r4 = new TypedValue();
        r7.getTheme().resolveAttribute(R.attr.colorPrimary, r4, true);
        int r5 = ColorUtils.setAlphaComponent(r4.data, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE);
    L6:
        r3.setColor(r5);
        this.zzm = r3.getAlpha();
        r3.setAntiAlias(true);
        r3.setStyle(Paint.Style.FILL);
        Resources r8 = r7.getResources();
        this.zza = r8.getDimensionPixelSize(com.google.android.gms.cast.framework.R.dimen.cast_libraries_material_featurehighlight_center_threshold);
        this.zzb = r8.getDimensionPixelSize(com.google.android.gms.cast.framework.R.dimen.cast_libraries_material_featurehighlight_center_horizontal_offset);
        this.zzc = r8.getDimensionPixelSize(com.google.android.gms.cast.framework.R.dimen.cast_libraries_material_featurehighlight_outer_padding);
        return;
    L5:
        r5 = r7.getResources().getColor(com.google.android.gms.cast.framework.R.color.cast_libraries_material_featurehighlight_outer_highlight_default_color);
        goto L6
    }

    private static final float zzh(float r5, float r6, Rect r7) {
        float r3 = r7.left;
        float r4 = r7.top;
        float r8 = r7.right;
        float r9 = r7.bottom;
        float r10 = zzel.zza(r5, r6, r3, r4);
        float r11 = zzel.zza(r5, r6, r8, r4);
        float r12 = zzel.zza(r5, r6, r8, r9);
        float r13 = zzel.zza(r5, r6, r3, r9);
        if (r10 <= r11) goto L10;
        if (r10 <= r12) goto L10;
        if (r10 <= r13) goto L10;
    L19:
        return (float) Math.ceil(r10);
    L10:
        if (r11 <= r12) goto L15;
        if (r11 <= r13) goto L15;
        r10 = r11;
    L15:
        if (r12 > r13) goto L17;
        r10 = r13;
        goto L19
    L17:
        r10 = r12;
        goto L19
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r5) {
        r5.drawCircle(this.zzi + this.zzk, this.zzj + this.zzl, this.zzg * this.zzh, this.zzf);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.zzf.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
        this.zzf.setAlpha(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter r3) {
        this.zzf.setColorFilter(r3);
        invalidateSelf();
    }

    @Keep
    public void setScale(float r3) {
        this.zzh = r3;
        invalidateSelf();
    }

    @Keep
    public void setTranslationX(float r3) {
        this.zzk = r3;
        invalidateSelf();
    }

    @Keep
    public void setTranslationY(float r3) {
        this.zzl = r3;
        invalidateSelf();
    }

    public final float zza() {
        return this.zzi;
    }

    public final float zzb() {
        return this.zzj;
    }

    @ColorInt
    public final int zzc() {
        return this.zzf.getColor();
    }

    public final Animator zzd(float r7, float r8) {
        ObjectAnimator r9 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scale", new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat("translationX", new float[]{r7, 0.0f}), PropertyValuesHolder.ofFloat("translationY", new float[]{r8, 0.0f}), PropertyValuesHolder.ofInt("alpha", new int[]{0, this.zzm})});
        r9.setInterpolator(zzek.zzc());
        return r9.setDuration(350);
    }

    public final void zze(@ColorInt int r3) {
        this.zzf.setColor(r3);
        this.zzm = this.zzf.getAlpha();
        invalidateSelf();
    }

    public final void zzf(Rect r6, Rect r7) {
        this.zzd.set(r6);
        this.zze.set(r7);
        float r3 = r6.exactCenterX();
        float r4 = r6.exactCenterY();
        Rect r5 = getBounds();
        if (Math.min(r4 - r5.top, r5.bottom - r4) >= this.zza) goto L6;
        this.zzi = r3;
        this.zzj = r4;
    L10:
        this.zzg = this.zzc + Math.max(zzh(this.zzi, r4, r6), zzh(this.zzi, this.zzj, r7));
        invalidateSelf();
        return;
    L6:
        if (r3 > r5.exactCenterX()) goto L8;
        float r8 = r7.exactCenterX() + this.zzb;
    L9:
        this.zzi = r8;
        r4 = r7.exactCenterY();
        this.zzj = r4;
        goto L10
    L8:
        r8 = r7.exactCenterX() - this.zzb;
        goto L9
    }

    public final boolean zzg(float r3, float r4) {
        if (zzel.zza(r3, r4, this.zzi, this.zzj) >= this.zzg) goto L6;
        return true;
    L6:
        return false;
    }
}
