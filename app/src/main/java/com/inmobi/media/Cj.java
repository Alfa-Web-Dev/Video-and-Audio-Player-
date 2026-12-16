package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Cj extends ImageView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f46384b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f46385a;

    public Cj(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
        this.f46385a = 1.0d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r5, int r6) {
        int r3 = View.MeasureSpec.getSize(r5);
        int r4 = View.MeasureSpec.getSize(r6);
        if (r3 != 0) goto L7;
        if (r4 != 0) goto L7;
        super.onMeasure(r5, r6);
        return;
    L7:
        if (r3 != 0) goto L10;
        setMeasuredDimension((int) (((double) r4) * this.f46385a), r4);
        return;
    L10:
        if (r4 != 0) goto L13;
        setMeasuredDimension(r3, (int) (((double) r3) / this.f46385a));
        return;
    L13:
        double r7 = this.f46385a;
        int r8 = (int) (((double) r3) / r7);
        if (r8 > r4) goto L17;
        setMeasuredDimension(r3, r8);
        return;
    L17:
        setMeasuredDimension((int) (((double) r4) * r7), r4);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap r5) {
        super.setImageBitmap(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.getHeight() <= 0) goto L9;
        this.f46385a = ((double) r5.getWidth()) / ((double) r5.getHeight());
        requestLayout();
        return;
    }
}
