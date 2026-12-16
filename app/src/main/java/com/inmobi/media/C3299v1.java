package com.inmobi.media;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3299v1 extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f49423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f49424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f49425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Camera f49427e;

    public C3299v1(float r3, float r4) {
        this.f49423a = 90.0f;
        this.f49424b = r3;
        this.f49425c = r4;
        this.f49426d = true;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float r7, Transformation r8) {
        Intrinsics.h(r8, "t");
        float r3 = ((this.f49423a - 0.0f) * r7) + 0.0f;
        float r4 = this.f49424b;
        float r5 = this.f49425c;
        Camera r6 = this.f49427e;
        Matrix r9 = r8.getMatrix();
        if (r6 == null) goto L9;
        r6.save();
        if (this.f49426d == false) goto L7;
        r6.translate(0.0f, 0.0f, r7 * 0.0f);
    L8:
        r6.rotateY(r3);
        r6.getMatrix(r9);
        r6.restore();
        goto L9
    L7:
        r6.translate(0.0f, 0.0f, (1.0f - r7) * 0.0f);
    L9:
        r9.preTranslate(-r4, -r5);
        r9.postTranslate(r4, r5);
    }

    @Override // android.view.animation.Animation
    public final void initialize(int r3, int r4, int r5, int r6) {
        super.initialize(r3, r4, r5, r6);
        this.f49427e = new Camera();
    }
}
