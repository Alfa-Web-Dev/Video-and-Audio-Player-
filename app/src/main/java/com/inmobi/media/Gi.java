package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f46656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f46657b;

    public Gi(double r3) {
        this.f46656a = r3;
        this.f46657b = Math.random();
    }

    public final boolean a() {
        if (this.f46657b >= this.f46656a) goto L6;
        return true;
    L6:
        return false;
    }
}
