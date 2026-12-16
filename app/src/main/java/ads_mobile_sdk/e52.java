package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: classes.dex */
public final class e52 implements hc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f3448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f3449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f3450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3452e;

    public e52(NativeAd.Image r3) {
        this.f3448a = r3.getDrawable();
        this.f3449b = r3.getUri();
        this.f3450c = r3.getScale();
        this.f3451d = r3.getWidth();
        this.f3452e = r3.getHeight();
    }

    @Override // ads_mobile_sdk.hc1
    public final double a() {
        return this.f3450c;
    }

    @Override // ads_mobile_sdk.hc1
    public final int b() {
        return this.f3451d;
    }

    @Override // ads_mobile_sdk.hc1
    public final int c() {
        return this.f3452e;
    }

    @Override // ads_mobile_sdk.hc1
    public final Uri d() {
        return this.f3449b;
    }

    @Override // ads_mobile_sdk.hc1
    public final Drawable e() {
        return this.f3448a;
    }
}
