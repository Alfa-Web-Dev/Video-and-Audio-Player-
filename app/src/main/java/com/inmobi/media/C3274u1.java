package com.inmobi.media;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3274u1 extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f49327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f49328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f49329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Camera f49331e;

    public C3274u1(float r3, float r4) {
        this.f49327a = 90.0f;
        this.f49328b = r3;
        this.f49329c = r4;
        this.f49330d = true;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float r7, Transformation r8) {
        Intrinsics.h(r8, "t");
        float r3 = ((this.f49327a - 0.0f) * r7) + 0.0f;
        float r4 = this.f49328b;
        float r5 = this.f49329c;
        Camera r6 = this.f49331e;
        Matrix r9 = r8.getMatrix();
        if (r6 == null) goto L9;
        r6.save();
        if (this.f49330d == false) goto L7;
        r6.translate(0.0f, 0.0f, r7 * 0.0f);
    L8:
        r6.rotateX(r3);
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
        this.f49331e = new Camera();
    }
}
