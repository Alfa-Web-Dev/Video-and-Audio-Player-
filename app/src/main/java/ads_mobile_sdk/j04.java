package ads_mobile_sdk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iu f7492a;

    public j04(iu r3) {
        this.f7492a = r3;
    }

    public final /* synthetic */ yu a() {
        z11 r3 = this.f7492a.b();
        Intrinsics.g(r3, "build(...)");
        return (yu) r3;
    }

    public final /* synthetic */ oq0 b() {
        List r3 = this.f7492a.i();
        Intrinsics.g(r3, "getThirdPartySdkList(...)");
        return new oq0(r3);
    }

    public final /* synthetic */ void a(oq0 r3, xu r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "value");
        this.f7492a.h(r4);
    }
}
