package androidx.browser.trusted;

import androidx.concurrent.futures.ResolvableFuture;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
class FutureUtils {
    private FutureUtils() {
    }

    static <T> ListenableFuture<T> immediateFailedFuture(Throwable r3) {
        ResolvableFuture r4 = ResolvableFuture.create();
        r4.setException(r3);
        return r4;
    }
}
