package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc f1082a;

    public bd(yc r3) {
        this.f1082a = r3;
    }

    public final /* synthetic */ zc a() {
        z11 r3 = this.f1082a.b();
        Intrinsics.g(r3, "build(...)");
        return (zc) r3;
    }

    public final /* synthetic */ oq0 b() {
        List r3 = this.f1082a.i();
        Intrinsics.g(r3, "getAdUnitPatternsList(...)");
        return new oq0(r3);
    }

    public final /* synthetic */ void a(oq0 r3, ArrayList r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "values");
        this.f1082a.h(r4);
    }
}
