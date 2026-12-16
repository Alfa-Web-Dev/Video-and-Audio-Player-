package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qc implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f12965a;

    public qc(Set r3) {
        Intrinsics.h(r3, "requestTypes");
        this.f12965a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2503k;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        Set r4 = this.f12965a;
        ArrayList r5 = new ArrayList(CollectionsKt.y(r4, 10));
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L7;
        r5.add(((ma3) r6.next()).f10174a);
        goto L4
    L7:
        return new u21(new pc(r5));
    }
}
