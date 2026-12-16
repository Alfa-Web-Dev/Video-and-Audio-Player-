package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: loaded from: classes.dex */
public final class d64 implements hc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f2580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f2581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2584e;

    public d64(NativeAd.Image r3) {
        this.f2580a = r3.getDrawable();
        this.f2581b = r3.getUri();
        this.f2582c = r3.getScale();
        this.f2583d = r3.getWidth();
        this.f2584e = r3.getHeight();
    }

    @Override // ads_mobile_sdk.hc1
    public final double a() {
        return this.f2582c;
    }

    @Override // ads_mobile_sdk.hc1
    public final int b() {
        return this.f2583d;
    }

    @Override // ads_mobile_sdk.hc1
    public final int c() {
        return this.f2584e;
    }

    @Override // ads_mobile_sdk.hc1
    public final Uri d() {
        return this.f2581b;
    }

    @Override // ads_mobile_sdk.hc1
    public final Drawable e() {
        return this.f2580a;
    }
}
