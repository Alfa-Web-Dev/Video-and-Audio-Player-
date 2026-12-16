package com.rocks.themelibrary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class CircleImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f74295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f74296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f74297c;

    public CircleImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f74295a = 30.0f;
        a();
    }

    private void a() {
        this.f74296b = new Path();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        this.f74297c = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float r3 = getWidth() / 2;
        this.f74295a = r3;
        this.f74296b.addRoundRect(this.f74297c, r3, r3, Path.Direction.CW);
        r5.clipPath(this.f74296b);
        super.onDraw(r5);
    }
}
