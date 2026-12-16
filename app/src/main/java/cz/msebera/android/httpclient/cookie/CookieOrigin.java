package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public final class CookieOrigin {
    private final String host;
    private final String path;
    private final int port;
    private final boolean secure;

    public CookieOrigin(String r3, int r4, String r5, boolean r6) {
        Args.notBlank(r3, "Host");
        Args.notNegative(r4, "Port");
        Args.notNull(r5, "Path");
        this.host = r3.toLowerCase(Locale.ROOT);
        this.port = r4;
        if (TextUtils.isBlank(r5) == true) goto L5;
        this.path = r5;
    L6:
        this.secure = r6;
        return;
    L5:
        this.path = "/";
        goto L6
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
