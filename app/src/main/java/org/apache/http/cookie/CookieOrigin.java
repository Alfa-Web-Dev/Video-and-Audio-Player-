package org.apache.http.cookie;

import java.util.Locale;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public final class CookieOrigin {
    private final String host;
    private final String path;
    private final int port;
    private final boolean secure;

    public CookieOrigin(String r3, int r4, String r5, boolean r6) {
        if (r3 == null) goto L21;
        if (r3.trim().length() == 0) goto L19;
        if (r4 < 0) goto L17;
        if (r5 == null) goto L15;
        this.host = r3.toLowerCase(Locale.ENGLISH);
        this.port = r4;
        if (r5.trim().length() == 0) goto L11;
        this.path = r5;
    L12:
        this.secure = r6;
        return;
    L11:
        this.path = "/";
        goto L12
    L15:
        throw new IllegalArgumentException("Path of origin may not be null.");
    L17:
        throw new IllegalArgumentException("Invalid port: " + r4);
    L19:
        throw new IllegalArgumentException("Host of origin may not be blank");
    L21:
        throw new IllegalArgumentException("Host of origin may not be null");
    }

    public String getHost() {
        return this.host;
    }

    public String getPath() {
        return this.path;
    }

    public int getPort() {
        return this.port;
    }

    public boolean isSecure() {
        return this.secure;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append('[');
        if (this.secure == false) goto L5;
        r3.append("(secure)");
    L5:
        r3.append(this.host);
        r3.append(':');
        r3.append(Integer.toString(this.port));
        r3.append(this.path);
        r3.append(']');
        return r3.toString();
    }
}
