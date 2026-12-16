package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicPathHandler implements CommonCookieAttributeHandler {
    public BasicPathHandler() {
    }

    static boolean pathMatch(String r4, String r5) {
        if (r5 != null) goto L6;
        r5 = "/";
    L6:
        if (r5.length() <= 1) goto L11;
        if (r5.endsWith("/") == false) goto L11;
        r5 = r5.substring(0, r5.length() - 1);
    L11:
        if (r4.startsWith(r5) == true) goto L13;
    L21:
        return false;
    L13:
        if (r5.equals("/") == false) goto L16;
        return true;
    L16:
        if (r4.length() != r5.length()) goto L19;
        return true;
    L19:
        if (r4.charAt(r5.length()) != '/') goto L21;
        return true;
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "path";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        return pathMatch(r4.getPath(), r3.getPath());
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (TextUtils.isBlank(r4) == false) goto L6;
        r4 = "/";
    L6:
        r3.setPath(r4);
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
    }
}
