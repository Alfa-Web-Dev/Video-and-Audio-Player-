package cz.msebera.android.httpclient.client.cache;

/* JADX INFO: loaded from: classes6.dex */
public class HttpCacheUpdateException extends Exception {
    private static final long serialVersionUID = 823573584868632876L;

    public HttpCacheUpdateException(String r3) {
        super(r3);
    }

    public HttpCacheUpdateException(String r3, Throwable r4) {
        super(r3);
        initCause(r4);
    }
}
