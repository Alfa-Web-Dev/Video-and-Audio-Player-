package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zah extends Drawable implements Drawable.Callback {
    private int zaa;
    private long zab;
    private int zac;
    private int zad;
    private int zae;
    private int zaf;
    private boolean zag;
    private boolean zah;
    private zag zai;
    private Drawable zaj;
    private Drawable zak;
    private boolean zal;
    private boolean zam;
    private boolean zan;
    private int zao;

    public zah(@Nullable Drawable r3, @Nullable Drawable r4) {
        this(null);
        if (r3 != null) goto L5;
        r3 = zaf.zaa();
    L5:
        this.zaj = r3;
        r3.setCallback(this);
        zag r5 = this.zai;
        int r6 = r5.zab;
        r5.zab = r3.getChangingConfigurations() | r6;
        if (r4 != null) goto L8;
        r4 = zaf.zaa();
    L8:
        this.zak = r4;
        r4.setCallback(this);
        zag r7 = this.zai;
        int r8 = r7.zab;
        r7.zab = r4.getChangingConfigurations() | r8;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r8) {
        int r3 = this.zaa;
        int r4 = 0;
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L7;
    L5:
        boolean r5 = true;
    L16:
        int r6 = this.zaf;
        boolean r7 = this.zag;
        Drawable r9 = this.zaj;
        Drawable r10 = this.zak;
        if (r5 == false) goto L27;
        if (r7 == false) goto L21;
        if (r6 == 0) goto L22;
    L23:
        int r11 = this.zad;
        if (r6 != r11) goto L36;
        r10.setAlpha(r11);
        r10.draw(r8);
        return;
    L36:
        return;
    L22:
        r9.draw(r8);
        r6 = r4;
        goto L23
    L21:
        r4 = r6;
        goto L22
    L27:
        if (r7 == false) goto L29;
        r9.setAlpha(this.zad - r6);
        r4 = 1;
    L29:
        r9.draw(r8);
        if (r4 == 0) goto L32;
        r9.setAlpha(this.zad);
    L32:
        if (r6 <= 0) goto L34;
        r10.setAlpha(r6);
        r10.draw(r8);
        r10.setAlpha(this.zad);
    L34:
        invalidateSelf();
        return;
    L7:
        if (this.zab < 0) goto L5;
        float r12 = (SystemClock.uptimeMillis() - this.zab) / this.zae;
        if (r12 < 1.0f) goto L11;
        r5 = true;
    L12:
        if (r5 == false) goto L14;
        this.zaa = 0;
    L14:
        this.zaf = (int) ((this.zac * Math.min(r12, 1.0f)) + 0.0f);
        goto L16
    L11:
        r5 = false;
        goto L12
    L15:
        this.zab = SystemClock.uptimeMillis();
        this.zaa = 2;
        r5 = false;
        goto L16
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int r3 = super.getChangingConfigurations();
        zag r4 = this.zai;
        return (r3 | r4.zaa) | r4.zab;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        if (zaa() == false) goto L6;
        zag r3 = this.zai;
        r3.zaa = getChangingConfigurations();
        return this.zai;
    L6:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.zaj.getIntrinsicHeight(), this.zak.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.zaj.getIntrinsicWidth(), this.zak.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.zan == true) goto L6;
        this.zao = Drawable.resolveOpacity(this.zaj.getOpacity(), this.zak.getOpacity());
        this.zan = true;
    L6:
        return this.zao;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r3) {
        Drawable.Callback r4 = getCallback();
        if (r4 == null) goto L6;
        r4.invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (this.zah == false) goto L5;
    L12:
        return this;
    L5:
        if (super.mutate() != this) goto L12;
        if (zaa() == false) goto L11;
        this.zaj.mutate();
        this.zak.mutate();
        this.zah = true;
        return this;
    L11:
        throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect r3) {
        this.zaj.setBounds(r3);
        this.zak.setBounds(r3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable r3, Runnable r4, long r5) {
        Drawable.Callback r6 = getCallback();
        if (r6 == null) goto L6;
        r6.scheduleDrawable(this, r4, r5);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
        if (this.zaf != this.zad) goto L5;
        this.zaf = r3;
    L5:
        this.zad = r3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter r3) {
        this.zaj.setColorFilter(r3);
        this.zak.setColorFilter(r3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable r3, Runnable r4) {
        Drawable.Callback r5 = getCallback();
        if (r5 == null) goto L6;
        r5.unscheduleDrawable(this, r4);
        return;
    }

    public final boolean zaa() {
        if (this.zal == true) goto L11;
        boolean r3 = false;
        if (this.zaj.getConstantState() != null) goto L7;
    L9:
        this.zam = r3;
        this.zal = true;
        goto L11
    L7:
        if (this.zak.getConstantState() == null) goto L9;
        r3 = true;
    L11:
        return this.zam;
    }

    public final Drawable zab() {
        return this.zak;
    }

    public final void zac(int r3) {
        this.zac = this.zad;
        this.zaf = 0;
        this.zae = 250;
        this.zaa = 1;
        invalidateSelf();
    }

    zah(@Nullable zag r3) {
        this.zaa = 0;
        this.zad = 255;
        this.zaf = 0;
        this.zag = true;
        this.zai = new zag(r3);
    }
}
