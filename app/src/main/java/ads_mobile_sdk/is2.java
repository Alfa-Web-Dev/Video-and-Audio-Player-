package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class is2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f7356a;

    public is2(BaseRequest r4) {
        Intrinsics.h(r4, "baseRequest");
        this.f7356a = new AtomicLong(r4.A());
    }
}
