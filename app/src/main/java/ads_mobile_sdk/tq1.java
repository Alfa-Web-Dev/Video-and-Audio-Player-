package ads_mobile_sdk;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class tq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15580a;

    public tq1(n03 r3) {
        this.f15580a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        pb4 r3 = (pb4) this.f15580a.get();
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return (zl1) ou2.c(r3);
    }
}
