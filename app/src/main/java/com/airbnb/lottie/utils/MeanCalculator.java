package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes2.dex */
public class MeanCalculator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f23262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23263b;

    public MeanCalculator() {
    }

    public void a(float r3) {
        float r4 = this.f23262a + r3;
        this.f23262a = r4;
        int r5 = this.f23263b + 1;
        this.f23263b = r5;
        if (r5 != Integer.MAX_VALUE) goto L6;
        this.f23262a = r4 / 2.0f;
        this.f23263b = r5 / 2;
        return;
    }
}
