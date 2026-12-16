package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class LottieImageAsset {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f22479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f22480f;

    public LottieImageAsset(int r3, int r4, String r5, String r6, String r7) {
        this.f22475a = r3;
        this.f22476b = r4;
        this.f22477c = r5;
        this.f22478d = r6;
        this.f22479e = r7;
    }

    public LottieImageAsset a(float r7) {
        LottieImageAsset r3 = new LottieImageAsset((int) (this.f22475a * r7), (int) (this.f22476b * r7), this.f22477c, this.f22478d, this.f22479e);
        Bitmap r8 = this.f22480f;
        if (r8 == null) goto L5;
        r3.g(Bitmap.createScaledBitmap(r8, r3.f22475a, r3.f22476b, true));
    L5:
        return r3;
    }

    public Bitmap b() {
        return this.f22480f;
    }

    public String c() {
        return this.f22478d;
    }

    public int d() {
        return this.f22476b;
    }

    public String e() {
        return this.f22477c;
    }

    public int f() {
        return this.f22475a;
    }

    public void g(Bitmap r3) {
        this.f22480f = r3;
    }
}
