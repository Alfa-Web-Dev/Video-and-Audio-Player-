package ads_mobile_sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class xy1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dz1 f18617a;

    public xy1(dz1 r3) {
        this.f18617a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        View r4 = (View) r3;
        Intrinsics.h(r4, "adView");
        dz1 r5 = this.f18617a;
        r5.getClass();
        Intrinsics.h(r4, "<set-?>");
        r5.f3315b = r4;
        return Unit.f86163a;
    }
}
