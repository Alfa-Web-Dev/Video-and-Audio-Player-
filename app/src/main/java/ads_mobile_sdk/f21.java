package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f21 extends Exception implements td4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f4211a;

    public f21(Throwable r3) {
        Intrinsics.h(r3, "wrappedException");
        super(r3);
        this.f4211a = r3;
    }

    @Override // ads_mobile_sdk.td4
    public final Throwable a() {
        return this.f4211a;
    }
}
