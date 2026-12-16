package com.rareprob.core_pulgin;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class RoundCornerImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f58896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f58897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f58898c;

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r3 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f58898c = r3;
        Path r4 = this.f58897b;
        float r6 = this.f58896a;
        r4.addRoundRect(r3, r6, r6, Path.Direction.CW);
        r5.clipPath(this.f58897b);
        super.onDraw(r5);
    }
}
