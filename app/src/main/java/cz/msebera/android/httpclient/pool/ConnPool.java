package cz.msebera.android.httpclient.pool;

import cz.msebera.android.httpclient.concurrent.FutureCallback;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnPool<T, E> {
    Future<E> lease(T r3, Object r4, FutureCallback<E> r5);

    void release(E r3, boolean r4);
}
