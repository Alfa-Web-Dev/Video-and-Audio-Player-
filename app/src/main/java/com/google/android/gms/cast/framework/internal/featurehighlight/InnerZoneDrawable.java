package com.google.android.gms.cast.framework.internal.featurehighlight;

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
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.internal.cast.zzek;

/* JADX INFO: loaded from: classes3.dex */
class InnerZoneDrawable extends Drawable {
    private final Paint zza;
    private final Paint zzb;
    private final Rect zzc;
    private final int zzd;
    private final int zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private float zzj;
    private float zzk;

    public InnerZoneDrawable(Context r5) {
        Paint r3 = new Paint();
        this.zza = r3;
        Paint r4 = new Paint();
        this.zzb = r4;
        this.zzc = new Rect();
        this.zzg = 1.0f;
        Resources r6 = r5.getResources();
        this.zzd = r6.getDimensionPixelSize(R.dimen.cast_libraries_material_featurehighlight_inner_radius);
        this.zze = r6.getInteger(R.integer.cast_libraries_material_featurehighlight_pulse_base_alpha);
        r3.setAntiAlias(true);
        Paint.Style r7 = Paint.Style.FILL;
        r3.setStyle(r7);
        r3.setColor(-1);
        r4.setAntiAlias(true);
        r4.setStyle(r7);
        r4.setColor(-1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r5) {
        float r3 = this.zzk;
        if (r3 <= 0.0f) goto L5;
        float r4 = this.zzf * this.zzj;
        this.zzb.setAlpha((int) (this.zze * r3));
        r5.drawCircle(this.zzh, this.zzi, r4, this.zzb);
    L5:
        r5.drawCircle(this.zzh, this.zzi, this.zzf * this.zzg, this.zza);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
        this.zza.setAlpha(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter r3) {
        this.zza.setColorFilter(r3);
        invalidateSelf();
    }

    @Keep
    public void setPulseAlpha(float r3) {
        this.zzk = r3;
        invalidateSelf();
    }

    @Keep
    public void setPulseScale(float r3) {
        this.zzj = r3;
        invalidateSelf();
    }

    @Keep
    public void setScale(float r3) {
        this.zzg = r3;
        invalidateSelf();
    }

    public final Animator zza() {
        ObjectAnimator r3 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scale", new float[]{0.0f}), PropertyValuesHolder.ofInt("alpha", new int[]{0}), PropertyValuesHolder.ofFloat("pulseScale", new float[]{0.0f}), PropertyValuesHolder.ofFloat("pulseAlpha", new float[]{0.0f})});
        r3.setInterpolator(zzek.zza());
        return r3.setDuration(200);
    }

    public final void zzb(Rect r4) {
        this.zzc.set(r4);
        this.zzh = this.zzc.exactCenterX();
        this.zzi = this.zzc.exactCenterY();
        this.zzf = Math.max(this.zzd, Math.max(this.zzc.width() / 2.0f, this.zzc.height() / 2.0f));
        invalidateSelf();
    }
}
