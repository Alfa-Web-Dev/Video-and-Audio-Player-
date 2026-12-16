package com.google.api.client.util.store;

import com.google.api.client.util.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class FileDataStoreFactory extends AbstractDataStoreFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f35627d = null;

    static class FileDataStore<V extends Serializable> extends AbstractMemoryDataStore<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final File f35628c;

        @Override // com.google.api.client.util.store.AbstractMemoryDataStore
        void b() {
            IOUtils.f(this.f35626b, new FileOutputStream(this.f35628c));
        }
    }

    static {
        f35627d = Logger.getLogger(FileDataStoreFactory.class.getName());
    }
}
