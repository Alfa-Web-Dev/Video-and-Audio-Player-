package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class o93 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f11505b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ay3 f11506a;

    static {
        f11505b = new KProperty[]{fl.a(o93.class, "requestConfiguration", "getRequestConfiguration()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", 0)};
    }

    public o93() {
        this.f11506a = new ay3(new RequestConfiguration.Builder().a());
    }

    public final RequestConfiguration a() {
        return (RequestConfiguration) this.f11506a.getValue(this, f11505b[0]);
    }

    public final void a(RequestConfiguration r4) {
        Intrinsics.h(r4, "<set-?>");
        this.f11506a.setValue(this, f11505b[0], r4);
    }
}
