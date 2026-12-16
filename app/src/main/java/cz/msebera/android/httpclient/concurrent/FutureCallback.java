package cz.msebera.android.httpclient.concurrent;

/* JADX INFO: loaded from: classes6.dex */
public interface FutureCallback<T> {
    void cancelled();

    void completed(T r3);

    void failed(Exception r3);
}
