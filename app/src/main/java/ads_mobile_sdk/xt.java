package ads_mobile_sdk;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ut f18549a;

    public xt(ut r3) {
        this.f18549a = r3;
    }

    public final /* synthetic */ vt a() {
        z11 r3 = this.f18549a.b();
        Intrinsics.g(r3, "build(...)");
        return (vt) r3;
    }

    public final void b(String r3) {
        Intrinsics.h(r3, "value");
        this.f18549a.m(r3);
    }

    public final /* synthetic */ void a(qq0 r3, LinkedHashMap r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "map");
        this.f18549a.j(r4);
    }

    public final void b(boolean r3) {
        this.f18549a.n(r3);
    }

    public final void a(String r3) {
        Intrinsics.h(r3, "value");
        this.f18549a.h(r3);
    }

    public final /* synthetic */ qq0 b() {
        Map r3 = this.f18549a.o();
        Intrinsics.g(r3, "getServerParametersMap(...)");
        return new qq0(r3);
    }

    public final void a(boolean r3) {
        this.f18549a.l(r3);
    }
}
