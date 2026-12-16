package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class bm3 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1407a;

    public bm3(boolean r3) {
        this.f1407a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        hm3 r4 = (hm3) r3;
        Intrinsics.h(r4, "$this$update");
        boolean r5 = this.f1407a;
        r4.f6366a.j(r5);
        return Unit.f86163a;
    }
}
