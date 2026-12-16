package com.rocks.music.ytube;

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
    private Path path;
    private float radius;
    private RectF rect;

    public RoundCornerImageView(Context r3) {
        super(r3);
        this.radius = 0.0f;
        init();
    }

    private void init() {
        this.path = new Path();
    }

    private void setRadius(Context r3, AttributeSet r4) {
        this.radius = r3.obtainStyledAttributes(r4, R.styleable.RoundCornerImageView).getDimension(R.styleable.RoundCornerImageView_corner_radius, 0.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r3 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.rect = r3;
        Path r4 = this.path;
        float r6 = this.radius;
        r4.addRoundRect(r3, r6, r6, Path.Direction.CW);
        r5.clipPath(this.path);
        super.onDraw(r5);
    }

    public RoundCornerImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.radius = 0.0f;
        setRadius(r3, r4);
        init();
    }

    public RoundCornerImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.radius = 0.0f;
        setRadius(r3, r4);
        init();
    }
}
