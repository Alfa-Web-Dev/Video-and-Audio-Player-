package com.google.android.gms.cast.framework.media.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.common.internal.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CastSeekBar extends View {

    @VisibleForTesting
    public zze zza;

    @Nullable
    public zzc zzb;

    @Nullable
    @VisibleForTesting
    public List zzc;

    @VisibleForTesting
    public zzd zzd;
    private boolean zze;

    @Nullable
    private Integer zzf;
    private final float zzg;
    private final float zzh;
    private final float zzi;
    private final float zzj;
    private final float zzk;
    private final Paint zzl;

    @ColorInt
    private final int zzm;

    @ColorInt
    private final int zzn;

    @ColorInt
    private final int zzo;

    @ColorInt
    private final int zzp;
    private int[] zzq;
    private Point zzr;
    private Runnable zzs;

    public CastSeekBar(@NonNull Context r3) {
        this(r3, null);
    }

    static /* bridge */ /* synthetic */ void zza(CastSeekBar r3, int r4) {
        r3.zzh(r4);
    }

    static /* bridge */ /* synthetic */ void zzb(CastSeekBar r3) {
        r3.zzi();
    }

    static /* bridge */ /* synthetic */ void zzc(CastSeekBar r3) {
        r3.zzj();
    }

    private final int zzf(int r8) {
        int r3 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        double r4 = ((double) r8) / ((double) r3);
        return (int) (r4 * ((double) this.zza.zzb));
    }

    private final void zzg(@NonNull Canvas r3, int r4, int r5, int r6, int r7, int r8) {
        this.zzl.setColor(r8);
        float r9 = this.zzi;
        float r10 = r6;
        float r11 = r5 / r10;
        float r12 = r4 / r10;
        float r13 = r7;
        float r14 = r12 * r13;
        r3.drawRect(r14, -r9, r11 * r13, r9, this.zzl);
    }

    private final void zzh(int r3) {
        zze r4 = this.zza;
        if (r4.zzf == true) goto L5;
        return;
    L5:
        int r5 = r4.zzd;
        int r6 = r4.zze;
        this.zzf = Integer.valueOf(Math.min(Math.max(r3, r5), r6));
        zzd r7 = this.zzd;
        if (r7 == null) goto L8;
        r7.zza(this, getProgress(), true);
    L8:
        Runnable r8 = this.zzs;
        if (r8 != null) goto L11;
        this.zzs = new zza(this);
    L12:
        postDelayed(this.zzs, 200);
        postInvalidate();
        return;
    L11:
        removeCallbacks(r8);
        goto L12
    }

    private final void zzi() {
        this.zze = true;
        zzd r3 = this.zzd;
        if (r3 == null) goto L6;
        r3.zzb(this);
        return;
    }

    private final void zzj() {
        this.zze = false;
        zzd r3 = this.zzd;
        if (r3 == null) goto L6;
        r3.zzc(this);
        return;
    }

    public int getMaxProgress() {
        return this.zza.zzb;
    }

    public int getProgress() {
        Integer r3 = this.zzf;
        if (r3 == null) goto L7;
        return r3.intValue();
    L7:
        return this.zza.zza;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        Runnable r3 = this.zzs;
        if (r3 == null) goto L5;
        removeCallbacks(r3);
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas r13) {
        int r7 = r13.save();
        r13.translate(getPaddingLeft(), getPaddingTop());
        zzc r8 = this.zzb;
        if (r8 != null) goto L60;
        int r5 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r3 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r9 = getProgress();
        int r10 = r13.save();
        r13.translate(0.0f, r3 / 2);
        zze r4 = this.zza;
        if (r4.zzf == false) goto L19;
        int r6 = r4.zzd;
        if (r6 <= 0) goto L9;
        zzg(r13, 0, r6, r4.zzb, r5, this.zzo);
    L9:
        zze r11 = this.zza;
        int r12 = r11.zzd;
        if (r9 <= r12) goto L12;
        zzg(r13, r12, r9, r11.zzb, r5, this.zzm);
        int r14 = r9;
    L13:
        zze r15 = this.zza;
        int r16 = r15.zze;
        if (r16 <= r14) goto L16;
        zzg(r13, r14, r16, r15.zzb, r5, this.zzn);
    L16:
        zze r17 = this.zza;
        int r18 = r17.zzb;
        int r19 = r17.zze;
        if (r18 <= r19) goto L29;
        zzg(r13, r19, r18, r18, r5, this.zzo);
    L29:
        r13.restoreToCount(r10);
        List r20 = this.zzc;
        if (r20 == null) goto L56;
        if (r20.isEmpty() == true) goto L56;
        this.zzl.setColor(this.zzp);
        int r21 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r22 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r110 = r13.save();
        r13.translate(0.0f, r22 / 2);
        Iterator r23 = r20.iterator();
    L36:
        if (r23.hasNext() == false) goto L54;
        zzb r24 = (zzb) r23.next();
        if (r24 == null) goto L36;
        int r25 = Math.min(r24.zza, this.zza.zzb);
        if (r24.zzc == false) goto L42;
        int r26 = r24.zzb;
    L43:
        float r27 = r21;
        float r28 = this.zza.zzb;
        float r29 = this.zzk;
        float r30 = ((r26 + r25) * r27) / r28;
        float r31 = (r25 * r27) / r28;
        if ((r30 - r31) >= r29) goto L47;
        r30 = r31 + r29;
    L47:
        if (r30 > r27) goto L51;
        r27 = r30;
    L51:
        if ((r27 - r31) >= r29) goto L53;
        r31 = r27 - r29;
    L53:
        float r32 = this.zzi;
        r13.drawRect(r31, -r32, r27, r32, this.zzl);
        goto L36
    L42:
        r26 = 1;
        goto L43
    L54:
        r13.restoreToCount(r110);
    L56:
        if (isEnabled() == true) goto L58;
    L61:
        r13.restoreToCount(r7);
        return;
    L58:
        if (this.zza.zzf == false) goto L61;
        this.zzl.setColor(this.zzm);
        int r33 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r34 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        double r35 = getProgress();
        double r36 = this.zza.zzb;
        int r37 = r13.save();
        r13.drawCircle((int) ((r35 / r36) * ((double) r33)), r34 / 2.0f, this.zzj, this.zzl);
        r13.restoreToCount(r37);
        goto L61
    L12:
        r14 = r9;
        goto L13
    L19:
        int r38 = Math.max(r4.zzc, 0);
        if (r38 <= 0) goto L22;
        int r39 = r38;
        zzg(r13, 0, r39, this.zza.zzb, r5, this.zzo);
    L23:
        if (r9 <= r39) goto L25;
        zzg(r13, r39, r9, this.zza.zzb, r5, this.zzm);
        int r40 = r9;
    L26:
        int r41 = this.zza.zzb;
        if (r41 <= r40) goto L29;
        zzg(r13, r40, r41, r41, r5, this.zzo);
        goto L29
    L25:
        r40 = r9;
        goto L26
    L22:
        r39 = r38;
        goto L23
    L60:
        int r42 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r43 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r111 = r13.save();
        r13.translate(0.0f, r43 / 2);
        zzg(r13, 0, r8.zza, r8.zzb, r42, this.zzp);
        int r44 = r8.zza;
        int r45 = r8.zzb;
        zzg(r13, r44, r45, r45, r42, this.zzo);
        r13.restoreToCount(r111);
        goto L61
    }

    @Override // android.view.View
    protected synchronized void onMeasure(int r5, int r6) {
        monitor-enter(this);
        setMeasuredDimension(View.resolveSizeAndState((int) ((this.zzg + getPaddingLeft()) + getPaddingRight()), r5, 0), View.resolveSizeAndState((int) ((this.zzh + getPaddingTop()) + getPaddingBottom()), r6, 0));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent r8) {
        if (isEnabled() == true) goto L5;
    L31:
        return false;
    L5:
        if (this.zza.zzf == false) goto L31;
        if (this.zzr != null) goto L11;
        this.zzr = new Point();
    L11:
        if (this.zzq != null) goto L13;
        this.zzq = new int[2];
    L13:
        getLocationOnScreen(this.zzq);
        this.zzr.set((((int) r8.getRawX()) - this.zzq[0]) - getPaddingLeft(), ((int) r8.getRawY()) - this.zzq[1]);
        int r9 = r8.getAction();
        if (r9 == 0) goto L29;
        if (r9 == 1) goto L27;
        if (r9 != 2) goto L18;
        zzh(zzf(this.zzr.x));
        return true;
    L18:
        if (r9 == 3) goto L20;
        return false;
    L20:
        this.zze = false;
        this.zzf = null;
        zzd r10 = this.zzd;
        if (r10 == null) goto L23;
        r10.zza(this, getProgress(), true);
        this.zzd.zzc(this);
    L23:
        postInvalidate();
        return true;
    L27:
        zzh(zzf(this.zzr.x));
        zzj();
        return true;
    L29:
        zzi();
        zzh(zzf(this.zzr.x));
        return true;
    }

    public final void zzd(@Nullable List r3) {
        if (Objects.equal(this.zzc, r3) == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L7;
        ArrayList r4 = null;
    L8:
        this.zzc = r4;
        postInvalidate();
        return;
    L7:
        r4 = new ArrayList(r3);
        goto L8
    }

    public final void zze(@NonNull zze r3) {
        if (this.zze == true) goto L9;
        zze r4 = new zze();
        r4.zza = r3.zza;
        r4.zzb = r3.zzb;
        r4.zzc = r3.zzc;
        r4.zzd = r3.zzd;
        r4.zze = r3.zze;
        r4.zzf = r3.zzf;
        this.zza = r4;
        this.zzf = null;
        zzd r5 = this.zzd;
        if (r5 == null) goto L7;
        r5.zza(this, getProgress(), false);
    L7:
        postInvalidate();
        return;
    }

    public CastSeekBar(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    public CastSeekBar(@NonNull Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.zzc = new ArrayList();
        setAccessibilityDelegate(new zzg(this, null));
        Paint r8 = new Paint(1);
        this.zzl = r8;
        r8.setStyle(Paint.Style.FILL);
        this.zzg = r5.getResources().getDimension(R.dimen.cast_seek_bar_minimum_width);
        this.zzh = r5.getResources().getDimension(R.dimen.cast_seek_bar_minimum_height);
        this.zzi = r5.getResources().getDimension(R.dimen.cast_seek_bar_progress_height) / 2.0f;
        this.zzj = r5.getResources().getDimension(R.dimen.cast_seek_bar_thumb_size) / 2.0f;
        this.zzk = r5.getResources().getDimension(R.dimen.cast_seek_bar_ad_break_minimum_width);
        zze r9 = new zze();
        this.zza = r9;
        r9.zzb = 1;
        TypedArray r10 = r5.obtainStyledAttributes(null, R.styleable.CastExpandedController, R.attr.castExpandedControllerStyle, R.style.CastExpandedController);
        int r11 = r10.getResourceId(R.styleable.CastExpandedController_castSeekBarProgressAndThumbColor, 0);
        int r3 = r10.getResourceId(R.styleable.CastExpandedController_castSeekBarSecondaryProgressColor, 0);
        int r4 = r10.getResourceId(R.styleable.CastExpandedController_castSeekBarUnseekableProgressColor, 0);
        int r12 = r10.getResourceId(R.styleable.CastExpandedController_castAdBreakMarkerColor, 0);
        this.zzm = r5.getResources().getColor(r11);
        this.zzn = r5.getResources().getColor(r3);
        this.zzo = r5.getResources().getColor(r4);
        this.zzp = r5.getResources().getColor(r12);
        r10.recycle();
    }
}
