package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wz1 f20309a;

    public zz1(wz1 r3) {
        this.f20309a = r3;
    }

    public final /* synthetic */ xz1 a() {
        z11 r3 = this.f20309a.b();
        Intrinsics.g(r3, "build(...)");
        return (xz1) r3;
    }

    public final /* synthetic */ oq0 b() {
        List r3 = this.f20309a.i();
        Intrinsics.g(r3, "getAdNetworkInfoList(...)");
        return new oq0(r3);
    }

    public final /* synthetic */ void a(oq0 r3, ArrayList r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "values");
        this.f20309a.h(r4);
    }
}
