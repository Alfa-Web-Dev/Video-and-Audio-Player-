package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zp0 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20180a;

    public zp0(int r3) {
        this.f20180a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.displayCount = Integer.valueOf(this.f20180a);
    }
}
