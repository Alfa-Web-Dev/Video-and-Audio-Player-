package ads_mobile_sdk;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class iq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7241a;

    public iq1(n03 r3) {
        this.f7241a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        xv3 r3 = (xv3) this.f7241a.get();
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return (zl1) ou2.c(r3);
    }
}
