package com.google.api.client.util.store;

import com.google.api.client.util.IOUtils;
import com.google.api.client.util.Preconditions;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes4.dex */
class AbstractMemoryDataStore<V extends Serializable> extends AbstractDataStore<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f35625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap f35626b;

    @Override // com.google.api.client.util.store.DataStore
    public final DataStore a(String r3, Serializable r4) {
        Preconditions.d(r3);
        Preconditions.d(r4);
        this.f35625a.lock();
        this.f35626b.put(r3, IOUtils.g(r4));     // Catch: Throwable -> L6
        b();     // Catch: Throwable -> L6
        this.f35625a.unlock();
        return this;
    L6:
        th = move-exception;
        this.f35625a.unlock();
        throw th;
    }

    void b() {
    }

    @Override // com.google.api.client.util.store.DataStore
    public final Serializable get(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        this.f35625a.lock();
        Serializable r4 = IOUtils.e((byte[]) this.f35626b.get(r3));     // Catch: Throwable -> L9
        this.f35625a.unlock();
        return r4;
    L9:
        th = move-exception;
        this.f35625a.unlock();
        throw th;
    }

    @Override // com.google.api.client.util.store.DataStore
    public final Set keySet() {
        this.f35625a.lock();
        Set r3 = Collections.unmodifiableSet(this.f35626b.keySet());     // Catch: Throwable -> L6
        this.f35625a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f35625a.unlock();
        throw th;
    }

    public String toString() {
        return DataStoreUtils.a(this);
    }
}
