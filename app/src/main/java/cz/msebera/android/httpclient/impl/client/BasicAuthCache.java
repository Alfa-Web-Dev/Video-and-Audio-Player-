package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.auth.AuthScheme;
import cz.msebera.android.httpclient.client.AuthCache;
import cz.msebera.android.httpclient.conn.SchemePortResolver;
import cz.msebera.android.httpclient.conn.UnsupportedSchemeException;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.impl.conn.DefaultSchemePortResolver;
import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class BasicAuthCache implements AuthCache {
    public HttpClientAndroidLog log;
    private final Map<HttpHost, byte[]> map;
    private final SchemePortResolver schemePortResolver;

    public BasicAuthCache(SchemePortResolver r3) {
        this.log = new HttpClientAndroidLog(getClass());
        this.map = new ConcurrentHashMap();
        if (r3 != null) goto L6;
        r3 = DefaultSchemePortResolver.INSTANCE;
    L6:
        this.schemePortResolver = r3;
    }

    @Override // cz.msebera.android.httpclient.client.AuthCache
    public void clear() {
        this.map.clear();
    }

    @Override // cz.msebera.android.httpclient.client.AuthCache
    public AuthScheme get(HttpHost r4) {
        Args.notNull(r4, "HTTP host");
        byte[] r5 = this.map.get(getKey(r4));
        if (r5 != null) goto L18;
    L17:
        return null;
    L18:
        ObjectInputStream r6 = new ObjectInputStream(new ByteArrayInputStream(r5));     // Catch: ClassNotFoundException -> L6 IOException -> L8
        AuthScheme r3 = (AuthScheme) r6.readObject();     // Catch: ClassNotFoundException -> L6 IOException -> L8
        r6.close();     // Catch: ClassNotFoundException -> L6 IOException -> L8
        return r3;
    L8:
        e = move-exception;
        if (this.log.isWarnEnabled() == false) goto L17;
        this.log.warn("Unexpected I/O error while de-serializing auth scheme", e);
    L6:
        e = move-exception;
        if (this.log.isWarnEnabled() == false) goto L13;
        this.log.warn("Unexpected error while de-serializing auth scheme", e);
    L13:
        return null;
    }

    protected HttpHost getKey(HttpHost r4) {
        if (r4.getPort() <= 0) goto L9;
    L7:
        return r4;
    L9:
        int r3 = this.schemePortResolver.resolve(r4);     // Catch: UnsupportedSchemeException -> L8
        return new HttpHost(r4.getHostName(), r3, r4.getSchemeName());
    }

    @Override // cz.msebera.android.httpclient.client.AuthCache
    public void put(HttpHost r3, AuthScheme r4) {
        Args.notNull(r3, "HTTP host");
        if (r4 != null) goto L6;
        return;
    L6:
        if ((r4 instanceof Serializable) == false) goto L14;
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: IOException -> L9
        ObjectOutputStream r6 = new ObjectOutputStream(r5);     // Catch: IOException -> L9
        r6.writeObject(r4);     // Catch: IOException -> L9
        r6.close();     // Catch: IOException -> L9
        this.map.put(getKey(r3), r5.toByteArray());     // Catch: IOException -> L9
        return;
    L9:
        e = move-exception;
        if (this.log.isWarnEnabled() == false) goto L19;
        this.log.warn("Unexpected I/O error while serializing auth scheme", e);
        return;
    L19:
        return;
    L14:
        if (this.log.isDebugEnabled() == false) goto L21;
        this.log.debug("Auth scheme " + r4.getClass() + " is not serializable");
        return;
    }

    @Override // cz.msebera.android.httpclient.client.AuthCache
    public void remove(HttpHost r3) {
        Args.notNull(r3, "HTTP host");
        this.map.remove(getKey(r3));
    }

    public String toString() {
        return this.map.toString();
    }

    public BasicAuthCache() {
        this(null);
    }
}
