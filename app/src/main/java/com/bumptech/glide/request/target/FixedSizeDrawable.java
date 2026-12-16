package com.bumptech.glide.request.target;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class FixedSizeDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f25508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f25509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f25510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f25511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private State f25512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f25513f;

    static final class State extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f25514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f25515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f25516c;

        State(State r3) {
            this(r3.f25514a, r3.f25515b, r3.f25516c);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new FixedSizeDrawable(this, this.f25514a.newDrawable());
        }

        State(Drawable.ConstantState r3, int r4, int r5) {
            this.f25514a = r3;
            this.f25515b = r4;
            this.f25516c = r5;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r3) {
            return new FixedSizeDrawable(this, this.f25514a.newDrawable(r3));
        }
    }

    public FixedSizeDrawable(Drawable r3, int r4, int r5) {
        this(new State(r3.getConstantState(), r4, r5), r3);
    }

    private void a() {
        this.f25508a.setRectToRect(this.f25509b, this.f25510c, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f25511d.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        r3.save();
        r3.concat(this.f25508a);
        this.f25511d.draw(r3);
        r3.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25511d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return this.f25511d.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.f25511d.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f25512e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f25511d.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f25512e.f25516c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f25512e.f25515b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f25511d.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f25511d.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f25511d.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect r3) {
        return this.f25511d.getPadding(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        this.f25511d.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f25513f == false) goto L5;
    L7:
        return this;
    L5:
        if (super.mutate() != this) goto L7;
        this.f25511d = this.f25511d.mutate();
        this.f25512e = new State(this.f25512e);
        this.f25513f = true;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable r3, long r4) {
        super.scheduleSelf(r3, r4);
        this.f25511d.scheduleSelf(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.f25511d.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int r3, int r4, int r5, int r6) {
        super.setBounds(r3, r4, r5, r6);
        this.f25510c.set(r3, r4, r5, r6);
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int r3) {
        this.f25511d.setChangingConfigurations(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int r3, PorterDuff.Mode r4) {
        this.f25511d.setColorFilter(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r3) {
        this.f25511d.setDither(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        this.f25511d.setFilterBitmap(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        return this.f25511d.setVisible(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable r3) {
        super.unscheduleSelf(r3);
        this.f25511d.unscheduleSelf(r3);
    }

    FixedSizeDrawable(State r3, Drawable r4) {
        this.f25512e = (State) Preconditions.d(r3);
        this.f25511d = (Drawable) Preconditions.d(r4);
        r4.setBounds(0, 0, r4.getIntrinsicWidth(), r4.getIntrinsicHeight());
        this.f25508a = new Matrix();
        this.f25509b = new RectF(0.0f, 0.0f, r4.getIntrinsicWidth(), r4.getIntrinsicHeight());
        this.f25510c = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.f25511d.setColorFilter(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect r3) {
        super.setBounds(r3);
        this.f25510c.set(r3);
        a();
    }
}
