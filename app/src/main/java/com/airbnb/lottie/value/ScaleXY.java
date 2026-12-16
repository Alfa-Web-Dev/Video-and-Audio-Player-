package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleXY {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f23339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f23340b;

    public ScaleXY(float r3, float r4) {
        this.f23339a = r3;
        this.f23340b = r4;
    }

    public boolean a(float r3, float r4) {
        if (this.f23339a == r3) goto L5;
        return false;
    L5:
        if (this.f23340b != r4) goto L10;
        return true;
    L10:
        return false;
    }

    public float b() {
        return this.f23339a;
    }

    public float c() {
        return this.f23340b;
    }

    public void d(float r3, float r4) {
        this.f23339a = r3;
        this.f23340b = r4;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }
}
