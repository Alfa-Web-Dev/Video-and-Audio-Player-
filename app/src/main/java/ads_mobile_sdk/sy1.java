package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class sy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final py1 f14949a;

    public sy1(py1 r3) {
        this.f14949a = r3;
    }

    public final /* synthetic */ qy1 a() {
        z11 r3 = this.f14949a.b();
        Intrinsics.g(r3, "build(...)");
        return (qy1) r3;
    }

    public final /* synthetic */ void b(oq0 r3, ArrayList r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "values");
        this.f14949a.j(r4);
    }

    public final /* synthetic */ qq0 c() {
        Map r3 = this.f14949a.m();
        Intrinsics.g(r3, "getDataMap(...)");
        return new qq0(r3);
    }

    public final oq0 d() {
        List r3 = this.f14949a.n();
        Intrinsics.g(r3, "getWaterfallAdaptersList(...)");
        return new oq0(r3);
    }

    public final /* synthetic */ void a(oq0 r3, ArrayList r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "values");
        this.f14949a.h(r4);
    }

    public final oq0 b() {
        List r3 = this.f14949a.l();
        Intrinsics.g(r3, "getAdaptersList(...)");
        return new oq0(r3);
    }

    public final /* synthetic */ void a(qq0 r3, LinkedHashMap r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "map");
        this.f14949a.i(r4);
    }
}
