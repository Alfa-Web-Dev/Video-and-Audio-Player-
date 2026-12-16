package ads_mobile_sdk;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a21 extends CancellationException implements td4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f94a;

    public a21(CancellationException r3) {
        Intrinsics.h(r3, "cancellationException");
        super(r3.getMessage());
        this.f94a = r3;
    }

    @Override // ads_mobile_sdk.td4
    public final Throwable a() {
        return this.f94a;
    }
}
