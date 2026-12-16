package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pb4 implements zl1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pc4 f12227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final iz0 f12228b;

    public pb4(pc4 r3, iz0 r4) {
        Intrinsics.h(r3, "webViewProfileWrapper");
        Intrinsics.h(r4, "flags");
        this.f12227a = r3;
        this.f12228b = r4;
    }

    @Override // ads_mobile_sdk.zl1
    public final Object c(Continuation r4) {
        iz0 r5 = this.f12228b;
        r5.getClass();
        Intrinsics.h("gads:webview_optimize_profile:enabled", "key");
        if (((Boolean) r5.a("gads:webview_optimize_profile:enabled", Boolean.TRUE, ys.f19305b)).booleanValue() == false) goto L6;
        pc4 r6 = this.f12227a;
        f34.a(r6.f12261e, null, new dc4(r6, null), 3);
    L6:
        return Unit.f86163a;
    }
}
