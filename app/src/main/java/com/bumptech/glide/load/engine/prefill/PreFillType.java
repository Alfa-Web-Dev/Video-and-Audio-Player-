package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class PreFillType {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Bitmap.Config f24974e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f24977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24978d;

    public static class Builder {
    }

    static {
        f24974e = Bitmap.Config.RGB_565;
    }

    Bitmap.Config a() {
        return this.f24977c;
    }

    int b() {
        return this.f24976b;
    }

    int c() {
        return this.f24975a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof PreFillType) == false) goto L14;
        PreFillType r5 = (PreFillType) r4;
        if (this.f24976b != r5.f24976b) goto L14;
        if (this.f24975a != r5.f24975a) goto L14;
        if (this.f24978d != r5.f24978d) goto L14;
        if (this.f24977c != r5.f24977c) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return (((((this.f24975a * 31) + this.f24976b) * 31) + this.f24977c.hashCode()) * 31) + this.f24978d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f24975a + ", height=" + this.f24976b + ", config=" + this.f24977c + ", weight=" + this.f24978d + '}';
    }
}
