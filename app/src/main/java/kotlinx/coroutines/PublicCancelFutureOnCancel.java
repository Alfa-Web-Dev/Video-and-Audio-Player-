package kotlinx.coroutines;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/PublicCancelFutureOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "", "cause", "", "c", "(Ljava/lang/Throwable;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Ljava/util/concurrent/Future;", "a", "Ljava/util/concurrent/Future;", "future", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class PublicCancelFutureOnCancel implements CancelHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f91194a;

    @Override // kotlinx.coroutines.CancelHandler
    public void c(Throwable r3) {
        if (r3 == null) goto L5;
        this.f91194a.cancel(false);
        return;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f91194a + ']';
    }
}
