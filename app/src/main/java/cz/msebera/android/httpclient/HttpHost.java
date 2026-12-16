package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public final class HttpHost implements Cloneable, Serializable {
    public static final String DEFAULT_SCHEME_NAME = "http";
    private static final long serialVersionUID = -7529410654042457626L;
    protected final InetAddress address;
    protected final String hostname;
    protected final String lcHostname;
    protected final int port;
    protected final String schemeName;

    public HttpHost(String r3, int r4, String r5) {
        this.hostname = (String) Args.containsNoBlanks(r3, "Host name");
        Locale r6 = Locale.ROOT;
        this.lcHostname = r3.toLowerCase(r6);
        if (r5 == null) goto L5;
        this.schemeName = r5.toLowerCase(r6);
    L6:
        this.port = r4;
        this.address = null;
        return;
    L5:
        this.schemeName = "http";
        goto L6
    }

    public static HttpHost create(String r4) {
        Args.containsNoBlanks(r4, "HTTP Host");
        int r3 = r4.indexOf("://");
        if (r3 <= 0) goto L5;
        String r5 = r4.substring(0, r3);
        r4 = r4.substring(r3 + 3);
    L6:
        int r6 = r4.lastIndexOf(":");
        if (r6 > 0) goto L16;
        int r7 = -1;
    L15:
        return new HttpHost(r4, r7, r5);
    L16:
        r7 = Integer.parseInt(r4.substring(r6 + 1));     // Catch: NumberFormatException -> L11
        r4 = r4.substring(0, r6);
    L12:
        throw new IllegalArgumentException("Invalid HTTP host: " + r4);
    L5:
        r5 = null;
        goto L6
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpHost) == false) goto L20;
        HttpHost r6 = (HttpHost) r5;
        if (this.lcHostname.equals(r6.lcHostname) == false) goto L20;
        if (this.port != r6.port) goto L20;
        if (this.schemeName.equals(r6.schemeName) == false) goto L20;
        InetAddress r3 = this.address;
        InetAddress r7 = r6.address;
        if (r3 != null) goto L18;
        if (r7 != null) goto L20;
    L19:
        return true;
    L18:
        if (r3.equals(r7) == true) goto L19;
    L20:
        return false;
    }

    public InetAddress getAddress() {
        return this.address;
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
        int r3 = LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.lcHostname), this.port), this.schemeName);
        InetAddress r4 = this.address;
        if (r4 != null) goto L5;
        return r3;
    L5:
        return LangUtils.hashCode(r3, r4);
    }

    public String toHostString() {
        if (this.port == (-1)) goto L7;
        StringBuilder r3 = new StringBuilder(this.hostname.length() + 6);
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
        StringBuilder r3 = new StringBuilder();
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

    public HttpHost(InetAddress r3, int r4, String r5) {
        this((InetAddress) Args.notNull(r3, "Inet address"), r3.getHostName(), r4, r5);
    }

    public HttpHost(InetAddress r3, String r4, int r5, String r6) {
        this.address = (InetAddress) Args.notNull(r3, "Inet address");
        String r7 = (String) Args.notNull(r4, "Hostname");
        this.hostname = r7;
        Locale r8 = Locale.ROOT;
        this.lcHostname = r7.toLowerCase(r8);
        if (r6 == null) goto L5;
        this.schemeName = r6.toLowerCase(r8);
    L6:
        this.port = r5;
        return;
    L5:
        this.schemeName = "http";
        goto L6
    }

    public HttpHost(InetAddress r3, int r4) {
        this(r3, r4, null);
    }

    public HttpHost(InetAddress r3) {
        this(r3, -1, null);
    }

    public HttpHost(HttpHost r3) {
        Args.notNull(r3, "HTTP host");
        this.hostname = r3.hostname;
        this.lcHostname = r3.lcHostname;
        this.schemeName = r3.schemeName;
        this.port = r3.port;
        this.address = r3.address;
    }
}
