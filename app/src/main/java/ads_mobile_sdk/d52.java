package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: classes.dex */
public final class d52 implements hc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f2533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f2534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2537e;

    public d52(NativeAd.Image r3) {
        this.f2533a = r3.getDrawable();
        this.f2534b = r3.getUri();
        this.f2535c = r3.getScale();
        this.f2536d = r3.getWidth();
        this.f2537e = r3.getHeight();
    }

    @Override // ads_mobile_sdk.hc1
    public final double a() {
        return this.f2535c;
    }

    @Override // ads_mobile_sdk.hc1
    public final int b() {
        return this.f2536d;
    }

    @Override // ads_mobile_sdk.hc1
    public final int c() {
        return this.f2537e;
    }

    @Override // ads_mobile_sdk.hc1
    public final Uri d() {
        return this.f2534b;
    }

    @Override // ads_mobile_sdk.hc1
    public final Drawable e() {
        return this.f2533a;
    }
}
