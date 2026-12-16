package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntry;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntrySerializationException;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntrySerializer;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class DefaultHttpCacheEntrySerializer implements HttpCacheEntrySerializer {
    public DefaultHttpCacheEntrySerializer() {
    }

    @Override // cz.msebera.android.httpclient.client.cache.HttpCacheEntrySerializer
    public HttpCacheEntry readFrom(InputStream r5) throws IOException {
        ObjectInputStream r3 = new ObjectInputStream(r5);
        HttpCacheEntry r6 = (HttpCacheEntry) r3.readObject();     // Catch: Throwable -> L6 ClassNotFoundException -> L8
        r3.close();
        return r6;
    L8:
        e = move-exception;
        throw new HttpCacheEntrySerializationException("Class not found: " + e.getMessage(), e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        r3.close();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.cache.HttpCacheEntrySerializer
    public void writeTo(HttpCacheEntry r3, OutputStream r4) throws IOException {
        ObjectOutputStream r5 = new ObjectOutputStream(r4);
        r5.writeObject(r3);     // Catch: Throwable -> L6
        r5.close();
        return;
    L6:
        th = move-exception;
        r5.close();
        throw th;
    }
}
