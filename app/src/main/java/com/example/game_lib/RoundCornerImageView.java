package com.example.game_lib;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class RoundCornerImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f31221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f31222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f31223c;

    public RoundCornerImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f31221a = 0.0f;
        b(r3, r4);
        a();
    }

    private void a() {
        this.f31222b = new Path();
    }

    private void b(Context r3, AttributeSet r4) {
        this.f31221a = r3.obtainStyledAttributes(r4, R.styleable.RoundCornerImageView).getDimension(R.styleable.RoundCornerImageView_corner_radius, 0.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        this.f31223c = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f31222b.reset();
        Path r3 = this.f31222b;
        RectF r4 = this.f31223c;
        float r6 = this.f31221a;
        r3.addRoundRect(r4, r6, r6, Path.Direction.CW);
        r5.clipPath(this.f31222b);
        super.onDraw(r5);
    }
}
