package com.rocks.themelibrary.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class TopRoundCornerImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f76666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f76667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f76668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f76669d;

    public TopRoundCornerImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f76666a = 0.0f;
        this.f76667b = new Path();
        this.f76668c = new RectF();
        this.f76669d = new float[8];
        a(r3, r4);
    }

    private void a(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, R.styleable.RoundCornerImageView);
        this.f76666a = r5.getDimension(R.styleable.RoundCornerImageView_corner_radius, 0.0f);
        Log.d("image_radi", "readRadius: " + this.f76666a);
        r5.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        if (this.f76666a <= 0.0f) goto L5;
        this.f76668c.set(0.0f, 0.0f, getWidth(), getHeight());
        float[] r3 = this.f76669d;
        float r4 = this.f76666a;
        r3[0] = r4;
        r3[1] = r4;
        r3[2] = r4;
        r3[3] = r4;
        r3[4] = 0.0f;
        r3[5] = 0.0f;
        r3[6] = 0.0f;
        r3[7] = 0.0f;
        this.f76667b.reset();
        this.f76667b.addRoundRect(this.f76668c, this.f76669d, Path.Direction.CW);
        r5.clipPath(this.f76667b);
    L5:
        super.onDraw(r5);
    }

    public void setCornerRadius(float r3) {
        this.f76666a = r3;
        invalidate();
    }
}
