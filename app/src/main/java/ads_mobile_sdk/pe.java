package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdapterVersionData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdapterStatus f12293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdapterVersionData f12294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12295c;

    public pe(ff r3, AdapterVersionData r4, long r5) {
        Intrinsics.h(r3, "adapterStatus");
        this.f12293a = r3;
        this.f12294b = r4;
        this.f12295c = r5;
    }
}
