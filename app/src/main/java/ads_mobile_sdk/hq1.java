package ads_mobile_sdk;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6429a;

    public hq1(n03 r3) {
        this.f6429a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        dd r3 = (dd) this.f6429a.get();
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return (el1) ou2.c(r3);
    }
}
