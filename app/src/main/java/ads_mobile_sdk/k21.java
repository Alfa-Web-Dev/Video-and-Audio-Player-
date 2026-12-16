package ads_mobile_sdk;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k21 extends PhantomReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zq2 f8279a;

    public k21(zq2 r3, Object r4, ReferenceQueue r5) {
        Intrinsics.h(r3, "task");
        Intrinsics.h(r4, "a");
        Intrinsics.h(r5, "queue");
        super(r4, r5);
        this.f8279a = r3;
    }
}
