package androidx.webkit;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes2.dex */
public interface WebViewOutcomeReceiver<T, E extends Throwable> {
    default void onError(E r3) {
    }

    void onResult(T r3);
}
