package ads_mobile_sdk;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f5223a;

    public g0(Activity r3) {
        this.f5223a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        q r4 = (q) r3;
        Intrinsics.h(r4, "it");
        r4.onActivityStopped(this.f5223a);
        return Unit.f86163a;
    }
}
