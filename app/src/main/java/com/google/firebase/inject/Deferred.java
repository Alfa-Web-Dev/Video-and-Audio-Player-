package com.google.firebase.inject;

/* JADX INFO: loaded from: classes4.dex */
public interface Deferred<T> {

    public interface DeferredHandler<T> {
        void a(Provider r3);
    }

    void a(DeferredHandler r3);
}
