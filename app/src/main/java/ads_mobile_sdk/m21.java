package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;

/* JADX INFO: loaded from: classes.dex */
public abstract class m21 implements z21 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jn1 f9932b;

    public m21(jn1 r3) {
        this.f9932b = r3;
    }

    public jn1 a() {
        return this.f9932b;
    }

    public Throwable b() {
        return null;
    }

    public MediationAdError c() {
        int r3 = a().d().d();
        ft0 r4 = ft0.f5014b;
        return new MediationAdError(r3, "Internal error.", AdError.GOOGLE_MOBILE_ADS_DOMAIN);
    }

    public /* synthetic */ m21(jn1 r3, int r4) {
        this(r3);
    }
}
