package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PhotoViewAttacher f32109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView.ScaleType f32110b;

    public PhotoView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    private void a() {
        this.f32109a = new PhotoViewAttacher(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType r3 = this.f32110b;
        if (r3 == null) goto L6;
        setScaleType(r3);
        this.f32110b = null;
        return;
    }

    public PhotoViewAttacher getAttacher() {
        return this.f32109a;
    }

    public RectF getDisplayRect() {
        return this.f32109a.D();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f32109a.G();
    }

    public float getMaximumScale() {
        return this.f32109a.J();
    }

    public float getMediumScale() {
        return this.f32109a.K();
    }

    public float getMinimumScale() {
        return this.f32109a.L();
    }

    public float getScale() {
        return this.f32109a.M();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f32109a.N();
    }

    public void setAllowParentInterceptOnEdge(boolean r3) {
        this.f32109a.Q(r3);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int r3, int r4, int r5, int r6) {
        boolean r7 = super.setFrame(r3, r4, r5, r6);
        if (r7 == false) goto L5;
        this.f32109a.n0();
    L5:
        return r7;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r3) {
        super.setImageDrawable(r3);
        PhotoViewAttacher r4 = this.f32109a;
        if (r4 == null) goto L6;
        r4.n0();
        return;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r3) {
        super.setImageResource(r3);
        PhotoViewAttacher r4 = this.f32109a;
        if (r4 == null) goto L6;
        r4.n0();
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r3) {
        super.setImageURI(r3);
        PhotoViewAttacher r4 = this.f32109a;
        if (r4 == null) goto L6;
        r4.n0();
        return;
    }

    public void setMaximumScale(float r3) {
        this.f32109a.S(r3);
    }

    public void setMediumScale(float r3) {
        this.f32109a.T(r3);
    }

    public void setMinimumScale(float r3) {
        this.f32109a.U(r3);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener r3) {
        this.f32109a.V(r3);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener r3) {
        this.f32109a.W(r3);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener r3) {
        this.f32109a.X(r3);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener r3) {
        this.f32109a.Y(r3);
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener r3) {
        this.f32109a.Z(r3);
    }

    public void setOnPhotoTapListener(OnPhotoTapListener r3) {
        this.f32109a.a0(r3);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener r3) {
        this.f32109a.b0(r3);
    }

    public void setOnSingleFlingListener(OnSingleFlingListener r3) {
        this.f32109a.c0(r3);
    }

    public void setOnViewDragListener(OnViewDragListener r3) {
        this.f32109a.d0(r3);
    }

    public void setOnViewTapListener(OnViewTapListener r3) {
        this.f32109a.e0(r3);
    }

    public void setRotationBy(float r3) {
        this.f32109a.f0(r3);
    }

    public void setRotationTo(float r3) {
        this.f32109a.g0(r3);
    }

    public void setScale(float r3) {
        this.f32109a.h0(r3);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        PhotoViewAttacher r4 = this.f32109a;
        if (r4 != null) goto L6;
        this.f32110b = r3;
        return;
    L6:
        r4.k0(r3);
    }

    public void setZoomTransitionDuration(int r3) {
        this.f32109a.l0(r3);
    }

    public void setZoomable(boolean r3) {
        this.f32109a.m0(r3);
    }

    public PhotoView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        a();
    }
}
