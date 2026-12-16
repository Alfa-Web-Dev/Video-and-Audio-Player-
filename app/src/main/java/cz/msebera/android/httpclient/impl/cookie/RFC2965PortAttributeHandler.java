package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.ClientCookie;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.CookieRestrictionViolationException;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.cookie.SetCookie2;
import cz.msebera.android.httpclient.util.Args;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RFC2965PortAttributeHandler implements CommonCookieAttributeHandler {
    public RFC2965PortAttributeHandler() {
    }

    private static int[] parsePortAttribute(String r3) throws MalformedCookieException {
        StringTokenizer r4 = new StringTokenizer(r3, ",");
        int[] r5 = new int[r4.countTokens()];
        int r6 = 0;
    L14:
    L11:
        e = move-exception;
        throw new MalformedCookieException("Invalid Port attribute: " + e.getMessage());
    L4:
        if (r4.hasMoreTokens() == false) goto L10;
        int r7 = Integer.parseInt(r4.nextToken().trim());     // Catch: NumberFormatException -> L11
        r5[r6] = r7;     // Catch: NumberFormatException -> L11
        if (r7 < 0) goto L9;
        r6 = r6 + 1;     // Catch: NumberFormatException -> L11
        goto L14
    L9:
        throw new MalformedCookieException("Invalid Port attribute.");     // Catch: NumberFormatException -> L11
    L10:
        return r5;
    }

    private static boolean portMatch(int r4, int[] r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (r4 == r5[r6]) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "port";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        int r5 = r4.getPort();
        if ((r3 instanceof ClientCookie) == true) goto L5;
        return true;
    L5:
        if (((ClientCookie) r3).containsAttribute("port") == true) goto L7;
        return true;
    L7:
        if (r3.getPorts() != null) goto L10;
        return false;
    L10:
        if (portMatch(r5, r3.getPorts()) == true) goto L15;
        return false;
    L15:
        return true;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if ((r3 instanceof SetCookie2) == false) goto L10;
        SetCookie2 r5 = (SetCookie2) r3;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.trim().isEmpty() == true) goto L12;
        r5.setPorts(parsePortAttribute(r4));
        return;
    L12:
        return;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        int r5 = r4.getPort();
        if ((r3 instanceof ClientCookie) == true) goto L5;
        return;
    L5:
        if (((ClientCookie) r3).containsAttribute("port") == true) goto L7;
        return;
    L7:
        if (portMatch(r5, r3.getPorts()) == false) goto L10;
        return;
    L10:
        throw new CookieRestrictionViolationException("Port attribute violates RFC 2965: Request port not found in cookie's port list.");
    }
}
