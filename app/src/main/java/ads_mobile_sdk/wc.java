package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tc f17537a;

    public wc(tc r3) {
        this.f17537a = r3;
    }

    public final /* synthetic */ uc a() {
        z11 r3 = this.f17537a.b();
        Intrinsics.g(r3, "build(...)");
        return (uc) r3;
    }

    public final /* synthetic */ void b(oq0 r3, ArrayList r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "values");
        this.f17537a.j(r4);
    }

    public final oq0 c() {
        List r3 = this.f17537a.m();
        Intrinsics.g(r3, "getIncludingRegexesList(...)");
        return new oq0(r3);
    }

    public final /* synthetic */ void a(oq0 r3, ArrayList r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "values");
        this.f17537a.i(r4);
    }

    public final oq0 b() {
        List r3 = this.f17537a.l();
        Intrinsics.g(r3, "getExcludingRegexesList(...)");
        return new oq0(r3);
    }

    public final void a(String r3) {
        Intrinsics.h(r3, "value");
        this.f17537a.h(r3);
    }
}
