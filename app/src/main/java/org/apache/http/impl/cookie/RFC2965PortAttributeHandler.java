package org.apache.http.impl.cookie;

import java.util.StringTokenizer;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.cookie.SetCookie2;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RFC2965PortAttributeHandler implements CookieAttributeHandler {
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

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L19;
        if (r4 == null) goto L17;
        int r5 = r4.getPort();
        if ((r3 instanceof ClientCookie) == true) goto L7;
        return true;
    L7:
        if (((ClientCookie) r3).containsAttribute("port") == true) goto L9;
        return true;
    L9:
        if (r3.getPorts() != null) goto L12;
        return false;
    L12:
        if (portMatch(r5, r3.getPorts()) == true) goto L21;
        return false;
    L21:
        return true;
    L17:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L19:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L12;
        if ((r3 instanceof SetCookie2) == false) goto L13;
        SetCookie2 r5 = (SetCookie2) r3;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.trim().length() <= 0) goto L15;
        r5.setPorts(parsePortAttribute(r4));
        return;
    L15:
        return;
    L13:
        return;
    L12:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L17;
        if (r4 == null) goto L15;
        int r5 = r4.getPort();
        if ((r3 instanceof ClientCookie) == true) goto L7;
        return;
    L7:
        if (((ClientCookie) r3).containsAttribute("port") == true) goto L9;
        return;
    L9:
        if (portMatch(r5, r3.getPorts()) == false) goto L12;
        return;
    L12:
        throw new CookieRestrictionViolationException("Port attribute violates RFC 2965: Request port not found in cookie's port list.");
    L15:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L17:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
