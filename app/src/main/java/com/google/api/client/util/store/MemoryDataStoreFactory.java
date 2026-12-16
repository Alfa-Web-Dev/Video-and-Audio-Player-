package com.google.api.client.util.store;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class MemoryDataStoreFactory extends AbstractDataStoreFactory {

    static class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final MemoryDataStoreFactory f35629a = null;

        static {
            f35629a = new MemoryDataStoreFactory();
        }
    }

    static class MemoryDataStore<V extends Serializable> extends AbstractMemoryDataStore<V> {
    }

    public MemoryDataStoreFactory() {
    }
}
