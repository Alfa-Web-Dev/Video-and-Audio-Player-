package cz.msebera.android.httpclient.client.cache;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class HttpCacheEntrySerializationException extends IOException {
    private static final long serialVersionUID = 9219188365878433519L;

    public HttpCacheEntrySerializationException(String r3) {
    }

    public HttpCacheEntrySerializationException(String r3, Throwable r4) {
        super(r3);
        initCause(r4);
    }
}
