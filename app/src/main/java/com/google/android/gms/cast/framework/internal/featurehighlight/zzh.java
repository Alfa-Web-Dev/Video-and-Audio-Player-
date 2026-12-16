package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.GestureDetectorCompat;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.internal.cast.zzeb;
import com.google.android.gms.internal.cast.zzek;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh extends ViewGroup {

    @Nullable
    @VisibleForTesting
    Animator zza;
    private final int[] zzb;
    private final Rect zzc;
    private final Rect zzd;
    private final OuterHighlightDrawable zze;
    private final InnerZoneDrawable zzf;
    private View zzg;
    private final zzi zzh;
    private final GestureDetectorCompat zzi;

    @Nullable
    private GestureDetectorCompat zzj;
    private zzg zzk;
    private boolean zzl;
    private HelpTextView zzm;

    public zzh(Context r4) {
        super(r4);
        this.zzb = new int[2];
        this.zzc = new Rect();
        this.zzd = new Rect();
        setId(R.id.cast_featurehighlight_view);
        setWillNotDraw(false);
        InnerZoneDrawable r3 = new InnerZoneDrawable(r4);
        this.zzf = r3;
        r3.setCallback(this);
        OuterHighlightDrawable r5 = new OuterHighlightDrawable(r4);
        this.zze = r5;
        r5.setCallback(this);
        this.zzh = new zzi(this);
        GestureDetectorCompat r6 = new GestureDetectorCompat(r4, new zza(this));
        this.zzi = r6;
        r6.setIsLongpressEnabled(false);
        setVisibility(8);
    }

    static /* synthetic */ Animator zza(zzh r8) {
        InnerZoneDrawable r9 = r8.zzf;
        AnimatorSet r3 = new AnimatorSet();
        ObjectAnimator r4 = ObjectAnimator.ofFloat(r9, "scale", new float[]{1.0f, 1.1f}).setDuration(500);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(r9, "scale", new float[]{1.1f, 1.0f}).setDuration(500);
        ObjectAnimator r10 = ObjectAnimator.ofPropertyValuesHolder(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("pulseScale", new float[]{1.1f, 2.0f}), PropertyValuesHolder.ofFloat("pulseAlpha", new float[]{1.0f, 0.0f})}).setDuration(500);
        r3.play(r4);
        r3.play(r5).with(r10).after(r4);
        r3.setInterpolator(zzek.zzb());
        r3.setStartDelay(500);
        zzeb.zzd(r3, -1, null);
        return r3;
    }

    static /* bridge */ /* synthetic */ zzg zzc(zzh r3) {
        return r3.zzk;
    }

    static /* bridge */ /* synthetic */ OuterHighlightDrawable zze(zzh r3) {
        return r3.zze;
    }

    static /* bridge */ /* synthetic */ boolean zzm(zzh r3, float r4, float r5) {
        return r3.zzd.contains(Math.round(r4), Math.round(r5));
    }

    private final void zzo(Animator r3) {
        Animator r4 = this.zza;
        if (r4 == null) goto L5;
        r4.cancel();
    L5:
        this.zza = r3;
        r3.start();
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        return r3 instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.View
    protected final void onDraw(Canvas r10) {
        r10.save();
        this.zze.draw(r10);
        this.zzf.draw(r10);
        View r3 = this.zzg;
        if (r3 == null) goto L21;
        if (r3.getParent() == null) goto L18;
        Bitmap r4 = Bitmap.createBitmap(this.zzg.getWidth(), this.zzg.getHeight(), Bitmap.Config.ARGB_8888);
        this.zzg.draw(new Canvas(r4));
        int r5 = this.zze.zzc();
        int r6 = Color.red(r5);
        int r7 = Color.green(r5);
        int r8 = Color.blue(r5);
        int r9 = 0;
    L8:
        if (r9 >= r4.getHeight()) goto L17;
        int r11 = 0;
    L11:
        if (r11 >= r4.getWidth()) goto L16;
        int r12 = r4.getPixel(r11, r9);
        if (Color.alpha(r12) == 0) goto L15;
        r4.setPixel(r11, r9, Color.argb(Color.alpha(r12), r6, r7, r8));
    L15:
        r11 = r11 + 1;
        goto L11
    L16:
        r9 = r9 + 1;
        goto L8
    L17:
        Rect r13 = this.zzc;
        r10.drawBitmap(r4, r13.left, r13.top, null);
    L18:
        r10.restore();
        return;
    L21:
        throw new IllegalStateException("Neither target view nor drawable was set");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        View r11 = this.zzg;
        if (r11 == null) goto L10;
        if (r11.getParent() == null) goto L7;
        int[] r12 = this.zzb;
        View r3 = this.zzg;
        getLocationInWindow(r12);
        int r4 = r12[0];
        int r5 = r12[1];
        r3.getLocationInWindow(r12);
        r12[0] = r12[0] - r4;
        r12[1] = r12[1] - r5;
    L7:
        Rect r13 = this.zzc;
        int[] r14 = this.zzb;
        int r15 = r14[0];
        r13.set(r15, r14[1], this.zzg.getWidth() + r15, this.zzb[1] + this.zzg.getHeight());
        this.zzd.set(r7, r8, r9, r10);
        this.zze.setBounds(this.zzd);
        this.zzf.setBounds(this.zzd);
        this.zzh.zza(this.zzc, this.zzd);
        return;
    L10:
        throw new IllegalStateException("Target view must be set before layout");
    }

    @Override // android.view.View
    protected final void onMeasure(int r3, int r4) {
        int r5 = View.MeasureSpec.getSize(r3);
        int r6 = View.MeasureSpec.getSize(r4);
        setMeasuredDimension(View.resolveSize(r5, r3), View.resolveSize(r6, r4));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r4) {
        int r3 = r4.getActionMasked();
        if (r3 != 0) goto L6;
        this.zzl = this.zzc.contains((int) r4.getX(), (int) r4.getY());
        r3 = 0;
    L6:
        if (this.zzl == false) goto L15;
        GestureDetectorCompat r5 = this.zzj;
        if (r5 == null) goto L13;
        r5.onTouchEvent(r4);
        if (r3 != 1) goto L13;
        r4 = MotionEvent.obtain(r4);
        r4.setAction(3);
    L13:
        if (this.zzg.getParent() == null) goto L16;
        this.zzg.onTouchEvent(r4);
    L16:
        return true;
    L15:
        this.zzi.onTouchEvent(r4);
        goto L16
    }

    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable r3) {
        if (super.verifyDrawable(r3) == false) goto L5;
        return true;
    L5:
        if (r3 != this.zze) goto L7;
        return true;
    L7:
        if (r3 == this.zzf) goto L15;
        if (r3 == null) goto L16;
        return false;
    L16:
        return true;
    L15:
        return true;
    }

    final View zzb() {
        return this.zzm.asView();
    }

    final InnerZoneDrawable zzd() {
        return this.zzf;
    }

    final OuterHighlightDrawable zzf() {
        return this.zze;
    }

    public final void zzg(@Nullable Runnable r10) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.zzm.asView(), "alpha", new float[]{0.0f}).setDuration(200);
        r3.setInterpolator(zzek.zza());
        ObjectAnimator r4 = ObjectAnimator.ofPropertyValuesHolder(this.zze, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scale", new float[]{1.125f}), PropertyValuesHolder.ofInt("alpha", new int[]{0})});
        r4.setInterpolator(zzek.zza());
        Animator r5 = r4.setDuration(200);
        Animator r6 = this.zzf.zza();
        AnimatorSet r7 = new AnimatorSet();
        r7.playTogether(new Animator[]{r3, r5, r6});
        r7.addListener(new zze(this, r10));
        zzo(r7);
    }

    public final void zzh(@Nullable Runnable r14) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.zzm.asView(), "alpha", new float[]{0.0f}).setDuration(200);
        r3.setInterpolator(zzek.zza());
        float r4 = this.zzc.exactCenterX() - this.zze.zza();
        float r8 = this.zzc.exactCenterY() - this.zze.zzb();
        OuterHighlightDrawable r9 = this.zze;
        PropertyValuesHolder r10 = PropertyValuesHolder.ofFloat("scale", new float[]{0.0f});
        PropertyValuesHolder r5 = PropertyValuesHolder.ofInt("alpha", new int[]{0});
        ObjectAnimator r6 = ObjectAnimator.ofPropertyValuesHolder(r9, new PropertyValuesHolder[]{r10, PropertyValuesHolder.ofFloat("translationX", new float[]{0.0f, r4}), PropertyValuesHolder.ofFloat("translationY", new float[]{0.0f, r8}), r5});
        r6.setInterpolator(zzek.zza());
        Animator r7 = r6.setDuration(200);
        Animator r11 = this.zzf.zza();
        AnimatorSet r12 = new AnimatorSet();
        r12.playTogether(new Animator[]{r3, r7, r11});
        r12.addListener(new zzf(this, r14));
        zzo(r12);
    }

    public final void zzi(View r3, @Nullable View r4, boolean r5, zzg r6) {
        this.zzg = r3;
        this.zzk = r6;
        zzb r7 = new zzb(this, r3, true, r6);
        GestureDetectorCompat r8 = new GestureDetectorCompat(getContext(), r7);
        this.zzj = r8;
        r8.setIsLongpressEnabled(false);
        setVisibility(4);
    }

    public final void zzj(@ColorInt int r3) {
        this.zze.zze(r3);
    }

    public final void zzk() {
        if (this.zzg == null) goto L7;
        setVisibility(0);
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.zzm.asView(), "alpha", new float[]{0.0f, 1.0f}).setDuration(350);
        r3.setInterpolator(zzek.zzc());
        Animator r4 = this.zze.zzd(this.zzc.exactCenterX() - this.zze.zza(), this.zzc.exactCenterY() - this.zze.zzb());
        ObjectAnimator r5 = ObjectAnimator.ofPropertyValuesHolder(this.zzf, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scale", new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofInt("alpha", new int[]{0, 255})});
        r5.setInterpolator(zzek.zzc());
        Animator r6 = r5.setDuration(350);
        AnimatorSet r7 = new AnimatorSet();
        r7.playTogether(new Animator[]{r3, r4, r6});
        r7.addListener(new zzd(this));
        zzo(r7);
        return;
    L7:
        throw new IllegalStateException("Target view must be set before animation");
    }

    public final void zzl(@Nullable Runnable r3) {
        addOnLayoutChangeListener(new zzc(this, null));
    }

    public final void zzn(HelpTextView r3) {
        r3.getClass();
        this.zzm = r3;
        addView(r3.asView(), 0);
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return new ViewGroup.MarginLayoutParams(r3);
    }
}
