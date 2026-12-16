package ads_mobile_sdk;

import android.app.Activity;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f3328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f3329b;

    public e0(Activity r3, Bundle r4) {
        this.f3328a = r3;
        this.f3329b = r4;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        q r4 = (q) r3;
        Intrinsics.h(r4, "it");
        r4.onActivitySaveInstanceState(this.f3328a, this.f3329b);
        return Unit.f86163a;
    }
}
