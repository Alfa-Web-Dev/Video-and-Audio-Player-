package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class lv0 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j83 f9764a;

    public lv0(j83 r3) {
        this.f9764a = r3;
    }

    @Override // ads_mobile_sdk.ev1
    public final Object a(Object r4, pu1 r5) {
        Object r6 = ((cb4) r4).a(new kv0(this.f9764a, null), r5);
        if (r6 != IntrinsicsKt.g()) goto L6;
        return r6;
    L6:
        return Unit.f86163a;
    }
}
