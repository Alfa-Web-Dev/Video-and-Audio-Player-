package cz.msebera.android.httpclient.client.cache;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpCacheEntrySerializer {
    HttpCacheEntry readFrom(InputStream r3) throws IOException;

    void writeTo(HttpCacheEntry r3, OutputStream r4) throws IOException;
}
