package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: classes.dex */
public final class f52 implements hc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f4347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f4348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f4349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4351e;

    public f52(NativeAd.Image r3) {
        this.f4347a = r3.getDrawable();
        this.f4348b = r3.getUri();
        this.f4349c = r3.getScale();
        this.f4350d = r3.getWidth();
        this.f4351e = r3.getHeight();
    }

    @Override // ads_mobile_sdk.hc1
    public final double a() {
        return this.f4349c;
    }

    @Override // ads_mobile_sdk.hc1
    public final int b() {
        return this.f4350d;
    }

    @Override // ads_mobile_sdk.hc1
    public final int c() {
        return this.f4351e;
    }

    @Override // ads_mobile_sdk.hc1
    public final Uri d() {
        return this.f4348b;
    }

    @Override // ads_mobile_sdk.hc1
    public final Drawable e() {
        return this.f4347a;
    }
}
