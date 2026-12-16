package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: loaded from: classes.dex */
public final class b64 implements hc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f958e;

    public b64(NativeAd.Image r3) {
        this.f954a = r3.getDrawable();
        this.f955b = r3.getUri();
        this.f956c = r3.getScale();
        this.f957d = r3.getWidth();
        this.f958e = r3.getHeight();
    }

    @Override // ads_mobile_sdk.hc1
    public final double a() {
        return this.f956c;
    }

    @Override // ads_mobile_sdk.hc1
    public final int b() {
        return this.f957d;
    }

    @Override // ads_mobile_sdk.hc1
    public final int c() {
        return this.f958e;
    }

    @Override // ads_mobile_sdk.hc1
    public final Uri d() {
        return this.f955b;
    }

    @Override // ads_mobile_sdk.hc1
    public final Drawable e() {
        return this.f954a;
    }
}
