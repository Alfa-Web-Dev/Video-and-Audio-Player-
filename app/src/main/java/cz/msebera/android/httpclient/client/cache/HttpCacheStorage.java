package cz.msebera.android.httpclient.client.cache;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpCacheStorage {
    HttpCacheEntry getEntry(String r3) throws IOException;

    void putEntry(String r3, HttpCacheEntry r4) throws IOException;

    void removeEntry(String r3) throws IOException;

    void updateEntry(String r3, HttpCacheUpdateCallback r4) throws IOException, HttpCacheUpdateException;
}
