package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: loaded from: classes.dex */
public final class c64 implements hc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f1781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f1782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f1783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1785e;

    public c64(NativeAd.Image r3) {
        this.f1781a = r3.getDrawable();
        this.f1782b = r3.getUri();
        this.f1783c = r3.getScale();
        this.f1784d = r3.getWidth();
        this.f1785e = r3.getHeight();
    }

    @Override // ads_mobile_sdk.hc1
    public final double a() {
        return this.f1783c;
    }

    @Override // ads_mobile_sdk.hc1
    public final int b() {
        return this.f1784d;
    }

    @Override // ads_mobile_sdk.hc1
    public final int c() {
        return this.f1785e;
    }

    @Override // ads_mobile_sdk.hc1
    public final Uri d() {
        return this.f1782b;
    }

    @Override // ads_mobile_sdk.hc1
    public final Drawable e() {
        return this.f1781a;
    }
}
