package org.apache.http.client.protocol;

import java.io.IOException;
import java.util.Iterator;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class ResponseProcessCookies implements HttpResponseInterceptor {
    private final Log log;

    public ResponseProcessCookies() {
        this.log = LogFactory.getLog(getClass());
    }

    private void processCookies(HeaderIterator r9, CookieSpec r10, CookieOrigin r11, CookieStore r12) {
    L4:
        if (r9.hasNext() == false) goto L23;
        Header r3 = r9.nextHeader();
        Iterator<Cookie> r4 = r10.parse(r3, r11).iterator();     // Catch: MalformedCookieException -> L19
    L8:
        if (r4.hasNext() == false) goto L4;
        Cookie r5 = r4.next();     // Catch: MalformedCookieException -> L19
        r10.validate(r5, r11);     // Catch: MalformedCookieException -> L14
        r12.addCookie(r5);     // Catch: MalformedCookieException -> L14
        if (this.log.isDebugEnabled() == false) goto L8;
        this.log.debug("Cookie accepted: \"" + r5 + "\". ");     // Catch: MalformedCookieException -> L14
    L14:
        e = move-exception;
        if (this.log.isWarnEnabled() == false) goto L8;
        this.log.warn("Cookie rejected: \"" + r5 + "\". " + e.getMessage());     // Catch: MalformedCookieException -> L19
    L19:
        e = move-exception;
        if (this.log.isWarnEnabled() == false) goto L4;
        this.log.warn("Invalid cookie header: \"" + r3 + "\". " + e.getMessage());
        goto L4
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r4, HttpContext r5) throws HttpException, IOException {
        if (r4 == null) goto L23;
        if (r5 == null) goto L21;
        CookieSpec r3 = (CookieSpec) r5.getAttribute("http.cookie-spec");
        if (r3 != null) goto L8;
        this.log.debug("Cookie spec not specified in HTTP context");
        return;
    L8:
        CookieStore r6 = (CookieStore) r5.getAttribute("http.cookie-store");
        if (r6 != null) goto L12;
        this.log.debug("Cookie store not specified in HTTP context");
        return;
    L12:
        CookieOrigin r7 = (CookieOrigin) r5.getAttribute("http.cookie-origin");
        if (r7 != null) goto L16;
        this.log.debug("Cookie origin not specified in HTTP context");
        return;
    L16:
        processCookies(r4.headerIterator("Set-Cookie"), r3, r7, r6);
        if (r3.getVersion() <= 0) goto L24;
        processCookies(r4.headerIterator("Set-Cookie2"), r3, r7, r6);
        return;
    L24:
        return;
    L21:
        throw new IllegalArgumentException("HTTP context may not be null");
    L23:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
