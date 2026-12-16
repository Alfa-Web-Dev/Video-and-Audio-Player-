package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.message.TokenParser;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class AuthScope {
    public static final AuthScope ANY = null;
    public static final String ANY_HOST = null;
    public static final int ANY_PORT = -1;
    public static final String ANY_REALM = null;
    public static final String ANY_SCHEME = null;
    private final String host;
    private final HttpHost origin;
    private final int port;
    private final String realm;
    private final String scheme;

    static {
        ANY = new AuthScope(null, -1, null, null);
    }

    public AuthScope(String r3, int r4, String r5, String r6) {
        if (r3 != null) goto L5;
        String r7 = ANY_HOST;
    L6:
        this.host = r7;
        if (r4 >= 0) goto L9;
        r4 = -1;
    L9:
        this.port = r4;
        if (r5 != null) goto L12;
        r5 = ANY_REALM;
    L12:
        this.realm = r5;
        if (r6 != null) goto L15;
        String r8 = ANY_SCHEME;
    L16:
        this.scheme = r8;
        this.origin = null;
        return;
    L15:
        r8 = r6.toUpperCase(Locale.ROOT);
        goto L16
    L5:
        r7 = r3.toLowerCase(Locale.ROOT);
        goto L6
    }

    public boolean equals(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof AuthScope) == false) goto L11;
        AuthScope r6 = (AuthScope) r5;
        if (LangUtils.equals(this.host, r6.host) == true) goto L15;
    L21:
        return false;
    L15:
        if (this.port != r6.port) goto L21;
        if (LangUtils.equals(this.realm, r6.realm) == false) goto L21;
        if (LangUtils.equals(this.scheme, r6.scheme) == false) goto L21;
        return true;
    L11:
        return super.equals(r5);
    }

    public String getHost() {
        return this.host;
    }

    public HttpHost getOrigin() {
        return this.origin;
    }

    public int getPort() {
        return this.port;
    }

    public String getRealm() {
        return this.realm;
    }

    public String getScheme() {
        return this.scheme;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.host), this.port), this.realm), this.scheme);
    }

    public int match(AuthScope r5) {
        if (LangUtils.equals(this.scheme, r5.scheme) == false) goto L5;
        int r3 = 1;
    L12:
        if (LangUtils.equals(this.realm, r5.realm) == false) goto L14;
        r3 = r3 + 2;
    L19:
        int r4 = this.port;
        int r6 = r5.port;
        if (r4 != r6) goto L22;
        r3 = r3 + 4;
    L26:
        if (LangUtils.equals(this.host, r5.host) == true) goto L28;
        String r7 = this.host;
        String r8 = ANY_HOST;
        if (r7 != r8) goto L32;
    L34:
        return r3;
    L32:
        if (r5.host == r8) goto L34;
        return -1;
    L28:
        return r3 + 8;
    L22:
        if (r4 == (-1)) goto L26;
        if (r6 == (-1)) goto L26;
        return -1;
    L14:
        String r9 = this.realm;
        String r10 = ANY_REALM;
        if (r9 == r10) goto L19;
        if (r5.realm == r10) goto L19;
        return -1;
    L5:
        String r11 = this.scheme;
        String r12 = ANY_SCHEME;
        if (r11 != r12) goto L8;
    L10:
        r3 = 0;
        goto L12
    L8:
        if (r5.scheme == r12) goto L10;
        return -1;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        String r4 = this.scheme;
        if (r4 == null) goto L6;
        r3.append(r4.toUpperCase(Locale.ROOT));
        r3.append(TokenParser.SP);
    L6:
        if (this.realm == null) goto L8;
        r3.append('\'');
        r3.append(this.realm);
        r3.append('\'');
    L10:
        if (this.host == null) goto L15;
        r3.append('@');
        r3.append(this.host);
        if (this.port < 0) goto L15;
        r3.append(':');
        r3.append(this.port);
    L15:
        return r3.toString();
    L8:
        r3.append("<any realm>");
        goto L10
    }

    public AuthScope(HttpHost r3, String r4, String r5) {
        Args.notNull(r3, "Host");
        String r6 = r3.getHostName();
        Locale r7 = Locale.ROOT;
        this.host = r6.toLowerCase(r7);
        if (r3.getPort() >= 0) goto L5;
        int r8 = -1;
    L6:
        this.port = r8;
        if (r4 != null) goto L9;
        r4 = ANY_REALM;
    L9:
        this.realm = r4;
        if (r5 != null) goto L12;
        String r9 = ANY_SCHEME;
    L13:
        this.scheme = r9;
        this.origin = r3;
        return;
    L12:
        r9 = r5.toUpperCase(r7);
        goto L13
    L5:
        r8 = r3.getPort();
        goto L6
    }

    public AuthScope(HttpHost r3) {
        this(r3, ANY_REALM, ANY_SCHEME);
    }

    public AuthScope(String r3, int r4, String r5) {
        this(r3, r4, r5, ANY_SCHEME);
    }

    public AuthScope(String r3, int r4) {
        this(r3, r4, ANY_REALM, ANY_SCHEME);
    }

    public AuthScope(AuthScope r3) {
        Args.notNull(r3, "Scope");
        this.host = r3.getHost();
        this.port = r3.getPort();
        this.realm = r3.getRealm();
        this.scheme = r3.getScheme();
        this.origin = r3.getOrigin();
    }
}
