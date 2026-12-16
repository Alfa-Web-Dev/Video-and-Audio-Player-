package ads_mobile_sdk;

import com.google.common.base.Splitter;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: classes.dex */
public final class g21 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c24 f5282a;

    public g21(c24 r3) {
        Intrinsics.h(r3, "traceLogger");
        super(CoroutineExceptionHandler.qp);
        this.f5282a = r3;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext r3, Throwable r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "exception");
        Splitter r5 = j21.f7516a;
        j21.d("Uncaught exception on context " + r3 + ": " + r4);
        r4.printStackTrace();
        ((i24) this.f5282a).b(r4);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Splitter r6 = j21.f7516a;
        j21.d("Failed to report untrapped exception: " + th);
    }
}
