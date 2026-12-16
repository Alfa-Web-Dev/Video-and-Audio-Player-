package ads_mobile_sdk;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class n41 extends CancellationException implements td4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeoutCancellationException f10626a;

    public n41(TimeoutCancellationException r3) {
        Intrinsics.h(r3, "timeoutException");
        super(r3.getMessage());
        this.f10626a = r3;
    }

    @Override // ads_mobile_sdk.td4
    public final Throwable a() {
        return this.f10626a;
    }
}
