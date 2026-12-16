package com.rocks.themelibrary.crosspromotion.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class RoundRectCornerImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f75445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f75446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f75447c;

    public RoundRectCornerImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f75445a = 8.0f;
        a();
    }

    private void a() {
        this.f75446b = new Path();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r3 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f75447c = r3;
        Path r4 = this.f75446b;
        float r6 = this.f75445a;
        r4.addRoundRect(r3, r6, r6, Path.Direction.CW);
        r5.clipPath(this.f75446b);
        super.onDraw(r5);
    }
}
