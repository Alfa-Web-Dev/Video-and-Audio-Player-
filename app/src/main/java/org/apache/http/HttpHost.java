package org.apache.http;

import java.io.Serializable;
import java.util.Locale;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpHost implements Cloneable, Serializable {
    public static final String DEFAULT_SCHEME_NAME = "http";
    private static final long serialVersionUID = -7529410654042457626L;
    protected final String hostname;
    protected final String lcHostname;
    protected final int port;
    protected final String schemeName;

    public HttpHost(String r3, int r4, String r5) {
        if (r3 == null) goto L11;
        this.hostname = r3;
        Locale r6 = Locale.ENGLISH;
        this.lcHostname = r3.toLowerCase(r6);
        if (r5 == null) goto L7;
        this.schemeName = r5.toLowerCase(r6);
    L8:
        this.port = r4;
        return;
    L7:
        this.schemeName = "http";
        goto L8
    L11:
        throw new IllegalArgumentException("Host name may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpHost) == false) goto L14;
        HttpHost r6 = (HttpHost) r5;
        if (this.lcHostname.equals(r6.lcHostname) == false) goto L14;
        if (this.port != r6.port) goto L14;
        if (this.schemeName.equals(r6.schemeName) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public String getHostName() {
        return this.hostname;
    }

    public int getPort() {
        return this.port;
    }

    public String getSchemeName() {
        return this.schemeName;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.lcHostname), this.port), this.schemeName);
    }

    public String toHostString() {
        if (this.port == (-1)) goto L7;
        CharArrayBuffer r3 = new CharArrayBuffer(this.hostname.length() + 6);
        r3.append(this.hostname);
        r3.append(":");
        r3.append(Integer.toString(this.port));
        return r3.toString();
    L7:
        return this.hostname;
    }

    public String toString() {
        return toURI();
    }

    public String toURI() {
        CharArrayBuffer r3 = new CharArrayBuffer(32);
        r3.append(this.schemeName);
        r3.append("://");
        r3.append(this.hostname);
        if (this.port == (-1)) goto L6;
        r3.append(':');
        r3.append(Integer.toString(this.port));
    L6:
        return r3.toString();
    }

    public HttpHost(String r3, int r4) {
        this(r3, r4, null);
    }

    public HttpHost(String r3) {
        this(r3, -1, null);
    }

    public HttpHost(HttpHost r3) {
        this(r3.hostname, r3.port, r3.schemeName);
    }
}
