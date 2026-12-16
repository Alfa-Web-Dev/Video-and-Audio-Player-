package org.reactivestreams;

/* JADX INFO: loaded from: classes4.dex */
public interface Subscriber<T> {
    void b(Subscription r3);

    void onComplete();

    void onError(Throwable r3);

    void onNext(Object r3);
}
