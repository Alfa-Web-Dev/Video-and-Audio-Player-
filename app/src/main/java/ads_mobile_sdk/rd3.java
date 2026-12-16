package ads_mobile_sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class rd3 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xd3 f13645a;

    public rd3(xd3 r3) {
        this.f13645a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        View r4 = (View) r3;
        Intrinsics.h(r4, "adView");
        xd3 r5 = this.f13645a;
        r5.getClass();
        Intrinsics.h(r4, "<set-?>");
        r5.f18263c = r4;
        return Unit.f86163a;
    }
}
