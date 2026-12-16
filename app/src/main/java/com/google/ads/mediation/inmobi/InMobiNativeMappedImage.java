package com.google.ads.mediation.inmobi;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: loaded from: classes3.dex */
class InMobiNativeMappedImage extends NativeAd.Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f32557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f32558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f32559c;

    public InMobiNativeMappedImage(Drawable r3, Uri r4, double r5) {
        this.f32557a = r3;
        this.f32558b = r4;
        this.f32559c = r5;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Drawable getDrawable() {
        return this.f32557a;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public double getScale() {
        return this.f32559c;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Uri getUri() {
        return this.f32558b;
    }
}
