package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a23 implements c23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LoadAdError f96a;

    public a23(LoadAdError r3) {
        Intrinsics.h(r3, "error");
        this.f96a = r3;
    }

    public final LoadAdError a() {
        return this.f96a;
    }
}
