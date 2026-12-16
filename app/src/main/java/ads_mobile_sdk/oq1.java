package ads_mobile_sdk;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class oq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f11822a;

    public oq1(n03 r3) {
        this.f11822a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        mc2 r3 = (mc2) this.f11822a.get();
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return (zl1) ou2.c(r3);
    }
}
