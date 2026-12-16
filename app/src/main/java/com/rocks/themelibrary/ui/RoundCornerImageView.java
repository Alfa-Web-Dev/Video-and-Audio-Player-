package com.rocks.themelibrary.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class RoundCornerImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f76663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f76664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f76665c;

    public RoundCornerImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f76663a = 18.0f;
        b(r3, r4);
        a();
    }

    private void a() {
        this.f76664b = new Path();
    }

    private void b(Context r3, AttributeSet r4) {
        this.f76663a = r3.obtainStyledAttributes(r4, R.styleable.RoundCornerImageView).getDimension(R.styleable.RoundCornerImageView_corner_radius, 0.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        if (this.f76664b != null) goto L5;
        this.f76664b = new Path();
    L5:
        this.f76664b.reset();
        RectF r3 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f76665c = r3;
        Path r4 = this.f76664b;
        float r6 = this.f76663a;
        r4.addRoundRect(r3, r6, r6, Path.Direction.CW);
        r5.clipPath(this.f76664b);
        super.onDraw(r5);
    }

    public void setCornerRadius(float r3) {
        this.f76663a = r3;
        invalidate();
    }
}
